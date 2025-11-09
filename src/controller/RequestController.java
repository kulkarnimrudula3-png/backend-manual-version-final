package controller;

import org.springframework.web.bind.annotation.*;

import model.Equipment;
import model.Request;
import model.User;
import repository.EquipmentRepo;
import service.AuthService;
import service.RequestService;
import io.swagger.v3.oas.annotations.tags.*;
import io.swagger.v3.oas.annotations.Operation;
import java.util.*;

@Tag(name= "Rent Management", description= "Rent Management Related APIs")
@CrossOrigin(origins="http://localhost:3000")
@RestController
@RequestMapping("/api/requests")
public class RequestController {
    private final AuthService authService;
    private final RequestService reqService;
    private final EquipmentRepo eqRepo;
    public RequestController(AuthService as, RequestService rs, EquipmentRepo er) {
        this.authService = as; this.reqService = rs; this.eqRepo = er;
    }
 
//    Create new request to borrow equipments
    @PostMapping public Request create(@RequestHeader("token") String token, @RequestBody Map<String, Long> data) {
        User u = authService.getUserByToken(token);
        Equipment eq = eqRepo.findById(data.get("equipmentId")).orElseThrow();
        return reqService.create(u, eq);
    }
   
//Get logged in user requests
    @GetMapping("/loggedInUser") public List<Request> userRequests(@RequestHeader("token") String token) {
        User u = authService.getUserByToken(token);
        return reqService.getByUser(u.id);
    }

//Approve request (only if token is admin)
    @PostMapping("/{id}/approve") public Request approve(@RequestHeader("token") String token, @PathVariable Long id) {
        User u = authService.getUserByToken(token);
        if (!u.role.equals("ADMIN")) throw new RuntimeException("Only admin can approve request");
        return reqService.approve(id);
    }

//Return request approved by admin
    @PostMapping("/{id}/return") public Request returned(@RequestHeader("token") String token, @PathVariable Long id) {
        User u = authService.getUserByToken(token);
        if (!u.role.equals("ADMIN")) throw new RuntimeException("Admin only!");
        return reqService.markReturned(id);
    }
}
                