package service;

import org.springframework.stereotype.Service;

import model.Equipment;
import repository.EquipmentRepo;

import java.util.*;

@Service
public class EquipmentService {
    private final EquipmentRepo repo;
    public EquipmentService(EquipmentRepo r) { this.repo = r; }
    public List<Equipment> getAll() { return repo.findAll(); }
    public Equipment add(Equipment e) { e.availableQty = e.totalQty; return repo.save(e); }
    public void delete(Long id) { repo.deleteById(id); }
}
