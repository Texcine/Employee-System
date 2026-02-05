public class Employee {

    protected String name;
    protected String email;
    protected String password;
    protected boolean isAdmin = false;

    public Employee(String name, String email, String password) {
        this.name = name;
        this.email = email;
        this.password = password;
    }

    public String Login() {
        return name + " logged in." + (getIsAdmin() ? " (Admin)" : "\n");
    }

    public String Logoff() {
        return name + " logged off.";
    }

    public String ChangePassword(String newPassword) {
        this.password = newPassword;
        return "Password changed for " + name + ".";
    }

    public String ChangeData(String newName, String newEmail) {
        this.name = newName;
        this.email = newEmail;
        return "Data changed" + name + ".";
    }

    public String getName(){return name;}
    public String getEmail(){return email;}
    public String getPassword(){return password;}
    public boolean getIsAdmin(){return isAdmin;}

}
