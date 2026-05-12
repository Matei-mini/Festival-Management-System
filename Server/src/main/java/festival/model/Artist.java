package festival.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "Artist",schema = "dbo")
public class Artist extends BaseEntity<Integer>{
    @Column(name = "name")
    private String name;

    public Artist(){
        super(null);
    }

    public Artist( String name){
        super(null);
        this.name = name;
    }

    public Artist(Integer id, String name){
        super(id);
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

}
