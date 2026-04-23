package service;

import model.Event;
import util.TextCodecUtil;

import java.io.File;
import java.io.FileWriter;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;

// this class saves and loads events from a text file
public class PersistenceService {

	// the file where we save everything
	private String fileName = "data/events-data.txt";

	// save all events to the file
	public void saveAll(ArrayList<Event> eventList) {
		try {
			// make sure the data folder exists
			File folder = new File("data");
			if (!folder.exists()) {
				folder.mkdir();
			}

			FileWriter writer = new FileWriter(fileName);

			for (int i = 0; i < eventList.size(); i++) {
				Event e = eventList.get(i);

				// build the registered students string separated by comma
				String registeredPart = "";
				for (int j = 0; j < e.getRegisteredStudents().size(); j++) {
					if (j == 0) {
						registeredPart = e.getRegisteredStudents().get(j);
					} else {
						registeredPart = registeredPart + "," + e.getRegisteredStudents().get(j);
					}
				}

				// build the waitlist string
				String waitlistPart = "";
				for (int j = 0; j < e.getWaitlistStudents().size(); j++) {
					if (j == 0) {
						waitlistPart = e.getWaitlistStudents().get(j);
					} else {
						waitlistPart = waitlistPart + "," + e.getWaitlistStudents().get(j);
					}
				}

				String line = e.getEventId() + "|"
						+ TextCodecUtil.encode(e.getEventName()) + "|"
						+ e.getEventDate() + "|"
						+ e.getEventTime() + "|"
						+ TextCodecUtil.encode(e.getEventLocation()) + "|"
						+ e.getMaxParticipants() + "|"
						+ registeredPart + "|"
						+ waitlistPart;

				writer.write(line + "\n");
			}

			writer.close();

		} catch (Exception ex) {
			System.out.println("Error saving data: " + ex.getMessage());
		}
	}

	// load all events from the file
	public ArrayList<Event> loadAll() {
		ArrayList<Event> eventList = new ArrayList<Event>();

		try {
			File file = new File(fileName);
			if (!file.exists()) {
				// no file yet thats fine
				return eventList;
			}

			BufferedReader reader = new BufferedReader(new FileReader(file));
			String line = reader.readLine();

			while (line != null) {
				if (!line.trim().equals("")) {
					Event e = parseLine(line);
					if (e != null) {
						eventList.add(e);
					}
				}
				line = reader.readLine();
			}

			reader.close();

		} catch (Exception ex) {
			System.out.println("Error loading data: " + ex.getMessage());
		}

		return eventList;
	}

	// parse one line from the file into an Event object
	private Event parseLine(String line) {
		try {
			String[] parts = line.split("\\|", -1);

			int eventId = Integer.parseInt(parts[0]);
			String eventName = TextCodecUtil.decode(parts[1]);
			String eventDate = parts[2];
			String eventTime = parts[3];
			String eventLocation = TextCodecUtil.decode(parts[4]);
			int maxParticipants = Integer.parseInt(parts[5]);

			Event e = new Event(eventId, eventName, eventDate, eventTime, eventLocation, maxParticipants);

			// load registered students
			if (!parts[6].equals("")) {
				String[] students = parts[6].split(",");
				for (int i = 0; i < students.length; i++) {
					e.getRegisteredStudents().add(students[i]);
				}
			}

			// load waitlist students
			if (!parts[7].equals("")) {
				String[] waitlisted = parts[7].split(",");
				for (int i = 0; i < waitlisted.length; i++) {
					e.getWaitlistStudents().add(waitlisted[i]);
				}
			}

			return e;

		} catch (Exception ex) {
			System.out.println("Skipping bad line in file: " + line);
			return null;
		}
	}
}
