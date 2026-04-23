import model.StaffUser;
import model.StudentUser;
import model.Event;
import service.EventService;
import util.InputUtil;
import util.ValidationUtil;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

	// scanner for reading all input
	static Scanner sc = new Scanner(System.in);
	static EventService eventService = new EventService();

	public static void main(String[] args) {

		System.out.println("==========================================");
		System.out.println("  Campus Event Management System");
		System.out.println("==========================================");

		boolean running = true;

		while (running == true) {
			System.out.println("\nWho are you?");
			System.out.println("1. Staff");
			System.out.println("2. Student");
			System.out.println("0. Exit");
			System.out.print("Enter choice: ");

			String choice = sc.nextLine().trim();

			if (choice.equals("1")) {
				staffLogin();
			} else if (choice.equals("2")) {
				studentLogin();
			} else if (choice.equals("0")) {
				running = false;
				System.out.println("Goodbye!");
			} else {
				System.out.println("Invalid option. Try again.");
			}
		}
	}

	// staff login and menu
	static void staffLogin() {
		String staffId = InputUtil.readText(sc, "Enter your Staff ID: ");
		String staffName = InputUtil.readText(sc, "Enter your Name: ");

		StaffUser staff = new StaffUser(staffId, staffName);
		staff.showStaffWelcome();

		boolean back = false;
		while (back == false) {
			System.out.println("\n--- Staff Menu ---");
			System.out.println("1. Create Event");
			System.out.println("2. Update Event");
			System.out.println("3. Cancel Event");
			System.out.println("4. View All Events");
			System.out.println("5. Sort Events by Name");
			System.out.println("6. Sort Events by Date");
			System.out.println("7. Search Events");
			System.out.println("8. View Participants for Event");
			System.out.println("0. Logout");
			System.out.print("Enter choice: ");

			String option = sc.nextLine().trim();

			if (option.equals("1")) {
				createEvent();
			} else if (option.equals("2")) {
				updateEvent();
			} else if (option.equals("3")) {
				cancelEvent();
			} else if (option.equals("4")) {
				viewAllEvents(eventService.getAllEvents());
			} else if (option.equals("5")) {
				viewAllEvents(eventService.sortByName());
			} else if (option.equals("6")) {
				viewAllEvents(eventService.sortByDate());
			} else if (option.equals("7")) {
				searchEvents();
			} else if (option.equals("8")) {
				viewParticipants();
			} else if (option.equals("0")) {
				back = true;
			} else {
				System.out.println("Invalid option.");
			}
		}
	}

	// student login and menu
	static void studentLogin() {
		String studentId = InputUtil.readText(sc, "Enter your Student ID: ");
		String studentName = InputUtil.readText(sc, "Enter your Name: ");

		StudentUser student = new StudentUser(studentId, studentName);
		student.showStudentWelcome();

		boolean back = false;
		while (back == false) {
			System.out.println("\n--- Student Menu ---");
			System.out.println("1. View All Events");
			System.out.println("2. Register for Event");
			System.out.println("3. Cancel My Registration");
			System.out.println("4. Check My Status");
			System.out.println("5. Search Events");
			System.out.println("0. Logout");
			System.out.print("Enter choice: ");

			String option = sc.nextLine().trim();

			if (option.equals("1")) {
				viewAllEvents(eventService.getAllEvents());
			} else if (option.equals("2")) {
				registerForEvent(studentId);
			} else if (option.equals("3")) {
				cancelMyRegistration(studentId);
			} else if (option.equals("4")) {
				checkMyStatus(studentId);
			} else if (option.equals("5")) {
				searchEvents();
			} else if (option.equals("0")) {
				back = true;
			} else {
				System.out.println("Invalid option.");
			}
		}
	}

	// create a new event
	static void createEvent() {
		System.out.println("\n-- Create New Event --");

		// read event id as string first then convert
		String idInput = InputUtil.readText(sc, "Event ID (number): ");
		int eventId = ValidationUtil.tryParseInt(idInput);
		if (eventId <= 0) {
			System.out.println("Error: Event ID must be a positive number.");
			return;
		}

		String eventName = InputUtil.readText(sc, "Event Name: ");
		String eventDate = InputUtil.readText(sc, "Event Date (dd/mm/yyyy): ");
		String eventTime = InputUtil.readText(sc, "Event Time (HH:mm): ");
		String eventLocation = InputUtil.readText(sc, "Location: ");

		String maxInput = InputUtil.readText(sc, "Max Participants: ");
		int maxParticipants = ValidationUtil.tryParseInt(maxInput);
		if (maxParticipants <= 0) {
			System.out.println("Error: Max participants must be a positive number.");
			return;
		}

		String result = eventService.createEvent(eventId, eventName, eventDate, eventTime, eventLocation, maxParticipants);
		System.out.println(result);
	}

	// update an existing event
	static void updateEvent() {
		System.out.println("\n-- Update Event --");
		int eventId = InputUtil.readInt(sc, "Enter Event ID to update: ");

		String newName = InputUtil.readText(sc, "New Event Name: ");
		String newDate = InputUtil.readText(sc, "New Date (dd/mm/yyyy): ");
		String newTime = InputUtil.readText(sc, "New Time (HH:mm): ");
		String newLocation = InputUtil.readText(sc, "New Location: ");

		String result = eventService.updateEvent(eventId, newName, newDate, newTime, newLocation);
		System.out.println(result);
	}

	// cancel an event
	static void cancelEvent() {
		System.out.println("\n-- Cancel Event --");
		int eventId = InputUtil.readInt(sc, "Enter Event ID to cancel: ");
		String result = eventService.cancelEvent(eventId);
		System.out.println(result);
	}

	// display a list of events
	static void viewAllEvents(ArrayList<Event> list) {
		if (list.size() == 0) {
			System.out.println("No events to show.");
			return;
		}
		System.out.println("\n-- Events --");
		for (int i = 0; i < list.size(); i++) {
			list.get(i).printEvent();
		}
	}

	// search events by name or date
	static void searchEvents() {
		System.out.println("\nSearch by:");
		System.out.println("1. Name");
		System.out.println("2. Date");
		System.out.print("Choose: ");
		String searchChoice = sc.nextLine().trim();

		if (searchChoice.equals("1")) {
			String keyword = InputUtil.readText(sc, "Enter keyword: ");
			ArrayList<Event> results = eventService.searchByName(keyword);
			viewAllEvents(results);
		} else if (searchChoice.equals("2")) {
			String date = InputUtil.readText(sc, "Enter date (dd/mm/yyyy): ");
			ArrayList<Event> results = eventService.searchByDate(date);
			viewAllEvents(results);
		} else {
			System.out.println("Invalid choice.");
		}
	}

	// view participants for an event
	static void viewParticipants() {
		int eventId = InputUtil.readInt(sc, "Enter Event ID: ");
		eventService.printParticipantReport(eventId);
	}

	// register student for event
	static void registerForEvent(String studentId) {
		int eventId = InputUtil.readInt(sc, "Enter Event ID to register for: ");
		String result = eventService.registerStudent(eventId, studentId);
		System.out.println(result);
	}

	// cancel student registration
	static void cancelMyRegistration(String studentId) {
		int eventId = InputUtil.readInt(sc, "Enter Event ID to cancel registration: ");
		String result = eventService.cancelRegistration(eventId, studentId);
		System.out.println(result);
	}

	// check student status for an event
	static void checkMyStatus(String studentId) {
		int eventId = InputUtil.readInt(sc, "Enter Event ID: ");
		String status = eventService.getStudentStatus(eventId, studentId);
		System.out.println("Your status: " + status);
	}
}
