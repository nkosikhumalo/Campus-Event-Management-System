package model;

// staff extends user - staff can create and cancel events
public class StaffUser extends User {

	public StaffUser(String userId, String userName) {
		// passing "Staff" as the role to the parent class
		super(userId, userName, "Staff");
	}

	// staff specific method
	public void showStaffWelcome() {
		System.out.println("Welcome Staff member: " + getUserName());
	}
}
