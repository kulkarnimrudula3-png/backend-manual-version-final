package repository;
import org.springframework.data.jpa.repository.JpaRepository;

import model.Equipment;

public interface EquipmentRepo extends JpaRepository<Equipment, Long> { }
