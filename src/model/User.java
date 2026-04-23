package model;

// base class for all users in the system
public abstract class User {

	// i made these protected so the subclasses can use them
	protected String userId;
	protected String userName;
	protected String userRole;

	public User(String userId, String userName, String userRole) {
		this.userId = userId;
		this.userName = userName;
		this.userRole = userRole;
	}

	// getters
	public String getUserId() {
		return userId;
	}

	public String getUserName() {
		return userName;
	}

	public String getUserRole() {
		return userRole;
	}

	// i will use this later maybe
	public void displayInfo() {
		System.out.println("ID: " + userId + ", Name: " + userName + ", Role: " + userRole);
	}
}
