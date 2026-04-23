package service;

import model.Event;
import util.ValidationUtil;

import java.util.ArrayList;

// this service class handles all the event logic
public class EventService {

	// main list of all events
	private ArrayList<Event> eventList;
	private PersistenceService persistenceService;

	public EventService() {
		persistenceService = new PersistenceService();
		// load saved events when app starts
		eventList = persistenceService.loadAll();
	}

	// create a new event and add it to the list
	public String createEvent(int eventId, String eventName, String eventDate, String eventTime, String eventLocation, int maxParticipants) {

		// check if id already exists
		for (int i = 0; i < eventList.size(); i++) {
			if (eventList.get(i).getEventId() == eventId) {
				return "Error: Event ID " + eventId + " already exists.";
			}
		}

		// validate the inputs
		if (ValidationUtil.isEmpty(eventName)) {
			return "Error: Event name cannot be empty.";
		}
		if (ValidationUtil.isEmpty(eventLocation)) {
			return "Error: Location cannot be empty.";
		}
		if (!ValidationUtil.isValidDate(eventDate)) {
			return "Error: Date must be in dd/mm/yyyy format.";
		}
		if (!ValidationUtil.isValidTime(eventTime)) {
			return "Error: Time must be in HH:mm format.";
		}
		if (maxParticipants <= 0) {
			return "Error: Max participants must be more than 0.";
		}

		Event newEvent = new Event(eventId, eventName, eventDate, eventTime, eventLocation, maxParticipants);
		eventList.add(newEvent);
		persistenceService.saveAll(eventList);
		return "Event created successfully!";
	}

	// update an existing event details
	public String updateEvent(int eventId, String newName, String newDate, String newTime, String newLocation) {
		Event found = findEventById(eventId);
		if (found == null) {
			return "Error: Event not found.";
		}

		if (ValidationUtil.isEmpty(newName)) {
			return "Error: Event name cannot be empty.";
		}
		if (!ValidationUtil.isValidDate(newDate)) {
			return "Error: Date must be in dd/mm/yyyy format.";
		}
		if (!ValidationUtil.isValidTime(newTime)) {
			return "Error: Time must be in HH:mm format.";
		}
		if (ValidationUtil.isEmpty(newLocation)) {
			return "Error: Location cannot be empty.";
		}

		found.setEventName(newName);
		found.setEventDate(newDate);
		found.setEventTime(newTime);
		found.setEventLocation(newLocation);

		persistenceService.saveAll(eventList);
		return "Event updated successfully!";
	}

	// cancel/delete an event
	public String cancelEvent(int eventId) {
		Event found = findEventById(eventId);
		if (found == null) {
			return "Error: Event not found.";
		}

		eventList.remove(found);
		persistenceService.saveAll(eventList);
		return "Event cancelled successfully.";
	}

	// get all events
	public ArrayList<Event> getAllEvents() {
		return eventList;
	}

	// sort events by name using bubble sort
	public ArrayList<Event> sortByName() {
		// copy the list first so we dont mess up the original order
		ArrayList<Event> sorted = new ArrayList<Event>();
		for (int i = 0; i < eventList.size(); i++) {
			sorted.add(eventList.get(i));
		}

		// bubble sort by event name
		for (int i = 0; i < sorted.size(); i++) {
			for (int j = 0; j < sorted.size() - 1; j++) {
				String name1 = sorted.get(j).getEventName().toLowerCase();
				String name2 = sorted.get(j + 1).getEventName().toLowerCase();
				if (name1.compareTo(name2) > 0) {
					// swap
					Event temp = sorted.get(j);
					sorted.set(j, sorted.get(j + 1));
					sorted.set(j + 1, temp);
				}
			}
		}
		return sorted;
	}

	// sort events by date using bubble sort
	public ArrayList<Event> sortByDate() {
		ArrayList<Event> sorted = new ArrayList<Event>();
		for (int i = 0; i < eventList.size(); i++) {
			sorted.add(eventList.get(i));
		}

		// bubble sort by date string - works because format is dd/mm/yyyy
		// i convert to yyyy/mm/dd so string comparison works correctly
		for (int i = 0; i < sorted.size(); i++) {
			for (int j = 0; j < sorted.size() - 1; j++) {
				String date1 = convertDateForSort(sorted.get(j).getEventDate());
				String date2 = convertDateForSort(sorted.get(j + 1).getEventDate());
				if (date1.compareTo(date2) > 0) {
					Event temp = sorted.get(j);
					sorted.set(j, sorted.get(j + 1));
					sorted.set(j + 1, temp);
				}
			}
		}
		return sorted;
	}

	// helper to flip dd/mm/yyyy to yyyy/mm/dd for sorting
	private String convertDateForSort(String date) {
		try {
			String[] parts = date.split("/");
			return parts[2] + "/" + parts[1] + "/" + parts[0];
		} catch (Exception e) {
			return date;
		}
	}

	// search events by name (partial match)
	public ArrayList<Event> searchByName(String keyword) {
		ArrayList<Event> results = new ArrayList<Event>();
		for (int i = 0; i < eventList.size(); i++) {
			String name = eventList.get(i).getEventName().toLowerCase();
			if (name.contains(keyword.toLowerCase())) {
				results.add(eventList.get(i));
			}
		}
		return results;
	}

	// search events by date
	public ArrayList<Event> searchByDate(String date) {
		ArrayList<Event> results = new ArrayList<Event>();
		for (int i = 0; i < eventList.size(); i++) {
			if (eventList.get(i).getEventDate().equals(date)) {
				results.add(eventList.get(i));
			}
		}
		return results;
	}

	// register a student for an event
	public String registerStudent(int eventId, String studentId) {
		Event found = findEventById(eventId);
		if (found == null) {
			return "Error: Event not found.";
		}
		String result = found.registerStudent(studentId);
		persistenceService.saveAll(eventList);
		return result;
	}

	// cancel a student registration
	public String cancelRegistration(int eventId, String studentId) {
		Event found = findEventById(eventId);
		if (found == null) {
			return "Error: Event not found.";
		}

		// try remove from waitlist first
		boolean removedFromWaitlist = found.removeFromWaitlist(studentId);
		if (removedFromWaitlist == true) {
			persistenceService.saveAll(eventList);
			return "Removed from waitlist successfully.";
		}

		// try remove from registered
		boolean removedFromRegistered = found.removeFromRegistered(studentId);
		if (removedFromRegistered == true) {
			// use a thread to promote the next waitlisted student in the background
			// this simulates background processing like the assignment says
			Thread promotionThread = new Thread(new Runnable() {
				public void run() {
					try {
						Thread.sleep(500); // small delay to simulate background work
					} catch (InterruptedException ie) {
						ie.printStackTrace();
					}
					String promoted = found.promoteFromWaitlist();
					if (promoted != null) {
						System.out.println("\n[System] Student " + promoted + " has been moved from waitlist to registered.");
					}
					persistenceService.saveAll(eventList);
				}
			});
			promotionThread.start();

			return "Registration cancelled. If there is a waitlist, the next student will be promoted automatically.";
		}

		return "Error: You are not registered or waitlisted for this event.";
	}

	// get status of a student for an event
	public String getStudentStatus(int eventId, String studentId) {
		Event found = findEventById(eventId);
		if (found == null) {
			return "Error: Event not found.";
		}
		return found.getStudentStatus(studentId);
	}

	// print all participants for an event
	public void printParticipantReport(int eventId) {
		Event found = findEventById(eventId);
		if (found == null) {
			System.out.println("Event not found.");
			return;
		}
		System.out.println("=== Participant Report for: " + found.getEventName() + " ===");
		System.out.println("Registered Students:");
		if (found.getRegisteredStudents().size() == 0) {
			System.out.println("  (none)");
		} else {
			for (int i = 0; i < found.getRegisteredStudents().size(); i++) {
				System.out.println("  " + (i + 1) + ". " + found.getRegisteredStudents().get(i));
			}
		}
		System.out.println("Waitlist:");
		if (found.getWaitlistStudents().size() == 0) {
			System.out.println("  (none)");
		} else {
			for (int i = 0; i < found.getWaitlistStudents().size(); i++) {
				System.out.println("  " + (i + 1) + ". " + found.getWaitlistStudents().get(i));
			}
		}
	}

	// helper method to find event by id
	// returns null if not found
	private Event findEventById(int eventId) {
		for (int i = 0; i < eventList.size(); i++) {
			if (eventList.get(i).getEventId() == eventId) {
				return eventList.get(i);
			}
		}
		return null;
	}
}
