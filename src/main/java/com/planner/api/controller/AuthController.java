// Filename: AuthController.java
package com.planner.api.controller;

import com.planner.api.dto.AuthRequest;
import com.planner.api.dto.LoginResponse; // सुनिश्चित करें कि यह DTO मौजूद है
import com.planner.api.model.User;
import com.planner.api.security.JwtUtil;
import com.planner.api.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:3000") // CORS को यहाँ भी अनुमति दें
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private UserService userService;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody User user) {
        return ResponseEntity.ok(userService.createUser(user));
    }

    // --- यह महत्वपूर्ण बदलाव है ---
    @PostMapping("/login")
    public ResponseEntity<?> createAuthenticationToken(@RequestBody AuthRequest authRequest) throws Exception {
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(authRequest.getEmail(), authRequest.getPassword())
            );
        } catch (Exception e) {
            // बेहतर एरर हैंडलिंग के लिए
            return ResponseEntity.status(401).body("Error: Incorrect email or password");
        }

        final UserDetails userDetails = userService.loadUserByUsername(authRequest.getEmail());
        final String jwt = jwtUtil.generateToken(userDetails);
        
        // UserDetails को User में बदलें ताकि हम नाम और भूमिका प्राप्त कर सकें
        User user = (User) userDetails;

        // अब एक LoginResponse ऑब्जेक्ट बनाएं जिसमें jwt, नाम और भूमिका हो
        return ResponseEntity.ok(new LoginResponse(jwt, user.getName(), user.getRole().name()));
    }
}