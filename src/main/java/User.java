import jakarta.persistence.*;
import org.hibernate.type.descriptor.java.UUIDJavaType;

@Entity
@Table(name="users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    public User() {}


    public User(String name) {
        this.name = name;
}


    @OneToOne (cascade = CascadeType.ALL)
    @JoinColumn(name="profile_id", referencedColumnName = "id" )

    private Profile profile;


    public void setId(Long id) {
        this.id = id;

    }
    public Long getId() {
        return id;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getName() {
        return name;
    }
    public void setProfile(Profile profile) {
        this.profile = profile;
    }
    public Profile getProfile() {
        return profile;
    }

}
