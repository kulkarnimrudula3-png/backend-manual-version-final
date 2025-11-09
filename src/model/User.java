package model;
import jakarta.persistence.*;

@Entity
@Table(name= "\"user\"")
public class User {
    @Id @GeneratedValue(strategy = GenerationType.AUTO)
    public Long id;
    public String name;
    public String email;
    public String password;
    public String role; // STUDENT, STAFF, ADMIN
}
