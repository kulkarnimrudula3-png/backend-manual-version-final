package service;

import org.springframework.stereotype.Service;

import model.Equipment;
import model.Request;
import model.User;
import repository.EquipmentRepo;
import repository.RequestRepo;

import java.util.*;

@Service
public class RequestService {
    private final RequestRepo reqRepo;
    private final EquipmentRepo eqRepo;
    public RequestService(RequestRepo reqRepo, EquipmentRepo eqRepo) { this.reqRepo = reqRepo; this.eqRepo = eqRepo; }
    public Request create(User user, Equipment eq) {
        if (eq.availableQty <= 0) throw new RuntimeException("No items available!");
        eq.availableQty -= 1; eqRepo.save(eq);
        Request r = new Request(); r.user = user; r.equipment = eq; r.status = "REQUESTED";
        return reqRepo.save(r);
    }
    public List<Request> getAll() { return reqRepo.findAll(); }
    public List<Request> getByUser(Long id) { return reqRepo.findByUserId(id); }
    public Request approve(Long id) { Request r = reqRepo.findById(id).orElseThrow(); r.status = "APPROVED"; return reqRepo.save(r); }
    public Request markReturned(Long id) {
        Request r = reqRepo.findById(id).orElseThrow();
        Equipment eq = r.equipment; eq.availableQty += 1; eqRepo.save(eq);
        r.status = "RETURNED"; return reqRepo.save(r);
    }
}
