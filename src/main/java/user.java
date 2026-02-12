public class user extends person{
    private String userName;
    private String password;

    public user(int id, String firstName, String lastName, String userName, String password) {
        super(id, firstName, lastName, 0);
        this.userName = userName;
        this.password = password;
    }

    public String getUserName() {
        return userName;
    }
    public String getPassword() {
        return password;
    }
}
