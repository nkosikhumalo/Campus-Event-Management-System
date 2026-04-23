package model;

import java.util.ArrayList;

// this class stores all the info about one event
public class Event {

	private int eventId;
	private String eventName;
	private String eventDate;   // using string for date like the guide says dd/mm/yyyy
	private String eventTime;   // using string for time too HH:mm
	private String eventLocation;
	private int maxParticipants;

	// arraylist to store registered students
	private ArrayList<String> registeredStudents;

	// another arraylist acting like a queue for waitlist
	private ArrayList<String> waitlistStudents;

	public Event(int eventId, String eventName, String eventDate, String eventTime, String eventLocation, int maxParticipants) {
		this.eventId = eventId;
		this.eventName = eventName;
		this.eventDate = eventDate;
		this.eventTime = eventTime;
		this.eventLocation = eventLocation;
		this.maxParticipants = maxParticipants;
		this.registeredStudents = new ArrayList<String>();
		this.waitlistStudents = new ArrayList<String>();
	}

	// register a student to this event
	public String registerStudent(String studentId) {
		// first check if student is already registered
		boolean alreadyIn = false;
		for (int i = 0; i < registeredStudents.size(); i++) {
			if (registeredStudents.get(i).equals(studentId)) {
				alreadyIn = true;
			}
		}
		// also check waitlist
		for (int i = 0; i < waitlistStudents.size(); i++) {
			if (waitlistStudents.get(i).equals(studentId)) {
				alreadyIn = true;
			}
		}

		if (alreadyIn == true) {
			return "You are already registered or on the waitlist for this event.";
		}

		// check if there is space
		if (registeredStudents.size() < maxParticipants) {
			registeredStudents.add(studentId);
			return "Registration successful!";
		} else {
			// no space so add to waitlist
			waitlistStudents.add(studentId);
			return "Event is full. You have been added to the waitlist.";
		}
	}

	// remove student from registered list
	public boolean removeFromRegistered(String studentId) {
		for (int i = 0; i < registeredStudents.size(); i++) {
			if (registeredStudents.get(i).equals(studentId)) {
				registeredStudents.remove(i);
				return true;
			}
		}
		return false;
	}

	// remove student from waitlist
	public boolean removeFromWaitlist(String studentId) {
		for (int i = 0; i < waitlistStudents.size(); i++) {
			if (waitlistStudents.get(i).equals(studentId)) {
				waitlistStudents.remove(i);
				return true;
			}
		}
		return false;
	}

	// take first person off waitlist and add them to registered
	public String promoteFromWaitlist() {
		if (waitlistStudents.size() > 0) {
			String firstStudent = waitlistStudents.get(0);
			waitlistStudents.remove(0);
			registeredStudents.add(firstStudent);
			return firstStudent;
		}
		return null;
	}

	// check what status a student has for this event
	public String getStudentStatus(String studentId) {
		for (int i = 0; i < registeredStudents.size(); i++) {
			if (registeredStudents.get(i).equals(studentId)) {
				return "Registered";
			}
		}
		for (int i = 0; i < waitlistStudents.size(); i++) {
			if (waitlistStudents.get(i).equals(studentId)) {
				return "Waitlisted";
			}
		}
		return "Not Registered";
	}

	// getters and setters below

	public int getEventId() {
		return eventId;
	}

	public String getEventName() {
		return eventName;
	}

	public void setEventName(String eventName) {
		this.eventName = eventName;
	}

	public String getEventDate() {
		return eventDate;
	}

	public void setEventDate(String eventDate) {
		this.eventDate = eventDate;
	}

	public String getEventTime() {
		return eventTime;
	}

	public void setEventTime(String eventTime) {
		this.eventTime = eventTime;
	}

	public String getEventLocation() {
		return eventLocation;
	}

	public void setEventLocation(String eventLocation) {
		this.eventLocation = eventLocation;
	}

	public int getMaxParticipants() {
		return maxParticipants;
	}

	public void setMaxParticipants(int maxParticipants) {
		this.maxParticipants = maxParticipants;
	}

	public ArrayList<String> getRegisteredStudents() {
		return registeredStudents;
	}

	public ArrayList<String> getWaitlistStudents() {
		return waitlistStudents;
	}

	// print event details nicely
	public void printEvent() {
		System.out.println("-----------------------------");
		System.out.println("Event ID   : " + eventId);
		System.out.println("Event Name : " + eventName);
		System.out.println("Date       : " + eventDate);
		System.out.println("Time       : " + eventTime);
		System.out.println("Location   : " + eventLocation);
		System.out.println("Max People : " + maxParticipants);
		System.out.println("Registered : " + registeredStudents.size());
		System.out.println("Waitlist   : " + waitlistStudents.size());
		System.out.println("-----------------------------");
	}
}
