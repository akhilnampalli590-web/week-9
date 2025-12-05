package com.example.week9.controller;

import com.example.week9.dto.AuthRequest;
import com.example.week9.dto.AuthResponse;
import com.example.week9.entity.Role;
import com.example.week9.entity.User;
import com.example.week9.repository.RoleRepository;
import com.example.week9.repository.UserRepository;
import com.example.week9.security.JwtUtils;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.HashSet;
import java.util.Set;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtils jwtUtils;

    public AuthController(UserRepository userRepository, RoleRepository roleRepository,
                          PasswordEncoder passwordEncoder, JwtUtils jwtUtils) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtils = jwtUtils;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody AuthRequest req){
        if(userRepository.existsByUsername(req.getUsername())){
            return ResponseEntity.badRequest().body("Username already exists");
        }
        User u = new User(req.getUsername(), passwordEncoder.encode(req.getPassword()));
        // assign USER role by default
        Role r = roleRepository.findByName("ROLE_USER").orElseGet(() -> roleRepository.save(new Role("ROLE_USER")));
        Set<Role> roles = new HashSet<>();
        roles.add(r);
        u.setRoles(roles);
        userRepository.save(u);
        String token = jwtUtils.generateToken(u.getUsername());
        return ResponseEntity.ok(new AuthResponse(token));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthRequest req){
        User u = userRepository.findByUsername(req.getUsername()).orElse(null);
        if(u == null) return ResponseEntity.status(401).body("Invalid credentials");
        if(!passwordEncoder.matches(req.getPassword(), u.getPassword())) return ResponseEntity.status(401).body("Invalid credentials");
        String token = jwtUtils.generateToken(u.getUsername());
        return ResponseEntity.ok(new AuthResponse(token));
    }
}
