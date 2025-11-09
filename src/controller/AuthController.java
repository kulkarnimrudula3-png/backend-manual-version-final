package controller;


import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.*;
import io.swagger.v3.oas.annotations.Operation;
import model.User;
import service.AuthService;

import java.util.Map;
@Tag(name= "User Management", description= "User Management Related APIs")
@CrossOrigin(origins="http://localhost:3000")
@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthService service;
    public AuthController(AuthService s) { this.service = s; }
    @PostMapping("/register") public User register(@RequestBody User u) { return service.register(u); }
    @PostMapping("/login")
    public Map<String,String> login(@RequestBody Map<String,String> data) {
        String token = service.login(data.get("email"), data.get("password"));
        String role  =  service.getRole(data.get("email"));
        if (token == null) return Map.of("error", "Invalid login");
        return Map.of("token", token,"role", role );
    }
}
