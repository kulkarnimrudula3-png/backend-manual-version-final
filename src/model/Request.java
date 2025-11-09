package model;
import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Request {
    @Id @GeneratedValue(strategy = GenerationType.AUTO)
    public Long id;
    @ManyToOne public User user;
    @ManyToOne public Equipment equipment;
    public LocalDate fromDate;
    public LocalDate toDate;
    public String status; // REQUESTED, APPROVED, REJECTED, RETURNED
}
