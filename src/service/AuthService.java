package service;
import org.springframework.stereotype.Service;

import model.User;
import repository.UserRepo;

import java.util.*;

@Service
public class AuthService {
    private final UserRepo userRepo;
    private final Map<String, Long> tokens = new HashMap<>();
    private final Map<String, String> roles = new HashMap<>();
    public AuthService(UserRepo repo) { this.userRepo = repo; }
    public User register(User u) { return userRepo.save(u); }
    public String login(String email, String password) {
        Optional<User> user = userRepo.findByEmail(email);
        if (user.isPresent() && user.get().password.equals(password)) {
            String token = UUID.randomUUID().toString();
            tokens.put(token, user.get().id);
            return token;
        }
        return null;
    }
    public String getRole(String email) {
        Optional<User> user = userRepo.findByEmail(email);
        if (user.isPresent()) {
        	String role = user.get().role;
            roles.put(role, user.get().role);
            return role;
        }
        return null;
    }
    public User getUserByToken(String token) {
        Long id = tokens.get(token);
        if (id == null) return null;
        return userRepo.findById(id).orElse(null);
    }
}
