package model;

// student extends user - student can register for events
public class StudentUser extends User {

	public StudentUser(String userId, String userName) {
		// passing "Student" as the role
		super(userId, userName, "Student");
	}

	// student specific method
	public void showStudentWelcome() {
		System.out.println("Welcome Student: " + getUserName());
	}
}
