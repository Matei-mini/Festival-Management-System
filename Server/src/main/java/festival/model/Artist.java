package festival.model;

public class Artist extends BaseEntity<Integer>{
    private String name;

    public Artist( String name){
        super(0);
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
