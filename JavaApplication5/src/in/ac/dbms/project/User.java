
package in.ac.dbms.project;

public class User {
    private String Username;
    private String Email;
    private String Phno;
    private String Address;

    public User(String Username, String Email, String Phno, String Address) {
        this.Username = Username;
        this.Email = Email;
        this.Phno = Phno;
        this.Address = Address;
    }

    // Getters
    public String getName() { return Username; }
    public String getEmail() { return Email; }
    public String getPhno() { return Phno; }
    public String getAddress() { return Address; }

    @Override
    public String toString() {
        return "User Details:\nUsername: " + Username + "\nEmail: " + Email +
               "\nPhone: " + Phno + "\nAddress: " + Address;
    }

}
