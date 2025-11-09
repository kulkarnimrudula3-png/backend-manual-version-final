package model;
import jakarta.persistence.*;

@Entity
public class Equipment {
    @Id @GeneratedValue(strategy = GenerationType.AUTO)
    public Long id;
    public String name;
    public String category;
    public int totalQty;
    public int availableQty;
}
