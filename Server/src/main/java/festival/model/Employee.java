package festival.model;

public class Employee extends BaseEntity<Integer> {
    private String username;
    private String password;

    public Employee(String username, String password){
        super(0);
        this.username = username;
        this.password = password;
    }

    public Employee(Integer id, String username, String password){
        super(id);
        this.username = username;
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
