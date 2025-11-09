package controller;

import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.*;
import io.swagger.v3.oas.annotations.Operation;
import model.Equipment;
import model.User;
import service.AuthService;
import service.EquipmentService;

import java.util.List;
@Tag(name= "Equipement Management", description= "Equipement Management Related APIs")
@CrossOrigin(origins="http://localhost:3000")
@RestController
@RequestMapping("/api/equipment")
public class EquipmentController {
    private final EquipmentService eqService;
    private final AuthService auth;
    public EquipmentController(EquipmentService es, AuthService as) 
    { this.eqService = es; this.auth = as; }
    
//List of all equipments
    @GetMapping public List<Equipment> getAll() { 
    	return eqService.getAll(); 
    }

//Admin add new equipments
    @PostMapping public Equipment add(@RequestHeader("X-Token") String token, @RequestBody Equipment eq) {
        User u = auth.getUserByToken(token);
        if (u == null || !u.role.equals("ADMIN")) throw new RuntimeException("Only admin can add!");
        return eqService.add(eq);
    }
  //Admin delete equipment
    @DeleteMapping("/{id}") public String delete(@RequestHeader("X-Token") String token, @PathVariable Long id) {
        User u = auth.getUserByToken(token);
        if (u == null || !u.role.equals("ADMIN")) throw new RuntimeException("Only admin can delete!");
        eqService.delete(id); return "Deleted";
    }
}
