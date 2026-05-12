package festival.model;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "Employee", schema = "dbo")
public class Employee extends BaseEntity<Integer> {
    @Column(name = "username")
    private String username;

    @Column(name = "pass")
    private String password;

    public Employee(){
        super(null);
    }

    public Employee(String username, String password){
        super(null);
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
