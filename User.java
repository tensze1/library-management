public class User {
    private String firstName;
    private String lastName;
    private int userId;

    public User(String firstName, String lastName, int userId) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.userId = userId;
    }

    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public int getUserId() { return userId; }

    @Override
    public String toString() {
        return "User: " + firstName + " " + lastName + " (ID: " + userId + ")";
    }
}
