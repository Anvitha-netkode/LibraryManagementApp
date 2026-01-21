package com.library.library_management.controller;

import com.library.library_management.model.AuthRequest;
import com.library.library_management.model.AuthResponse;
import com.library.library_management.model.User;
import com.library.library_management.repository.UserRepository;
//import com.library.library_management.util.JwtUtil;
import com.library.library_management.util.JwtUtil;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtil jwtUtil;

    // === REGISTER ===
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody AuthRequest request) {
    	//changed to email instead of name
        if (userRepository.findByUserEmail(request.getUserEmail()).isPresent()) {
            return ResponseEntity.badRequest().body("User email already exists");
        }

        User user = new User();
        user.setUsername(request.getUserName());
        user.setUserEmail(request.getUserEmail());
        user.setPassword(passwordEncoder.encode(request.getUserPassword()));
        user.setRole(request.getRole()); // "STUDENT" or "LIBRARIAN"

        userRepository.save(user);
        return ResponseEntity.ok("User registered successfully");
    }

    // === LOGIN ===
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthRequest request) {
        try {
            authenticationManager.authenticate(
            		//want email instead of name then how?
                new UsernamePasswordAuthenticationToken(request.getUserName(), request.getUserPassword())
            );
        } catch (AuthenticationException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid credentials");
        }

        // Retrieve the user to get the role
        User user = userRepository.findByUserName(request.getUserName()).orElse(null);
        if (user == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("User not found");
        }

        // Add role to JWT claims
        Map<String, Object> claims = new HashMap<>();
        claims.put("role", user.getRole());
        
        // Create Spring Security User object with role authority
        org.springframework.security.core.userdetails.User springUser =
                new org.springframework.security.core.userdetails.User(
//                        user.getUsername(),
                        user.getUserEmail(),
                        user.getPassword(),
                        List.of(new SimpleGrantedAuthority("ROLE_" + user.getRole()))
                );

        // Generate JWT with claims and return response
        String token = jwtUtil.generateToken(claims, springUser);
        return ResponseEntity.ok(new AuthResponse(token, user.getRole()));
    }
}

//Map<String, Object> claims = new HashMap<>();
//claims.put("role", user.getRole().name()); // "STUDENT" or "LIBRARIAN"
//return jwtService.generateToken(claims, userDetails);
//
















//package com.library.library_management.controller;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
//import org.springframework.security.authentication.AuthenticationManager;
//import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
//import org.springframework.security.core.Authentication;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.security.core.userdetails.UserDetailsService;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//import com.library.library_management.model.AuthRequest;
//import com.library.library_management.model.AuthResponse;
//import com.library.library_management.util.JwtUtil;
//
//@RestController
//@RequestMapping("/api/auth")
//public class AuthController {
//
//    @Autowired
//    private UserRepository userRepository;
//
//    @Autowired
//    private PasswordEncoder passwordEncoder;
//
//    @Autowired
//    private AuthenticationManager authenticationManager;
//
//    @Autowired
//    private JwtUtil jwtUtil;
//
//    // === REGISTER ===
//    @PostMapping("/register")
//    public ResponseEntity<?> register(@RequestBody AuthRequest request) {
//        if (userRepository.findByUsername(request.getUsername()).isPresent()) {
//            return ResponseEntity.badRequest().body("Username already exists");
//        }
//
//        User user = new User();
//        user.setUsername(request.getUsername());
//        user.setPassword(passwordEncoder.encode(request.getPassword()));
//        user.setRole(request.getRole()); // e.g. "STUDENT" or "LIBRARIAN"
//
//        userRepository.save(user);
//        return ResponseEntity.ok("User registered successfully");
//    }
//
//    // === LOGIN ===
//    @PostMapping("/login")
//    public ResponseEntity<?> login(@RequestBody AuthRequest request) {
//        try {
//            authenticationManager.authenticate(
//                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
//            );
//        } catch (AuthenticationException e) {
//            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid credentials");
//        }
//
//        User user = userRepository.findByUsername(request.getUsername()).get();
//        String token = jwtUtil.generateToken(user.getUsername());
//
//        return ResponseEntity.ok(new AuthResponse(token, user.getRole()));
//    }
//}


//
//@RestController
//@RequestMapping("/api/auth")
//public class AuthController {
//
//  @Autowired
//  private AuthenticationManager authManager;
//
//  @Autowired
//  private JwtUtil jwtUtil;
//
//  @Autowired
//  private UserDetailsService userDetailsService;
//
//  @PostMapping("/register")
//  public ResponseEntity<?> register(@RequestBody AuthRequest request) {
//      if (userRepository.findByUsername(request.getUsername()).isPresent()) {
//          return ResponseEntity.badRequest().body("Username already exists");
//      }
//      User user = new User();
//      user.setUsername(request.getUsername());
//      user.setPassword(passwordEncoder.encode(request.getPassword()));
//      user.setRole(request.getRole()); // e.g. "STUDENT" or "LIBRARIAN"
//
//      userRepository.save(user);
//      return ResponseEntity.ok("User registered successfully");
//  }
//  
//  @PostMapping("/login")
//  public ResponseEntity<?> login(@RequestBody AuthRequest authRequest) {
//      Authentication authentication = authManager.authenticate(
//              new UsernamePasswordAuthenticationToken(authRequest.getUsername(), authRequest.getPassword()));
//      
//      final UserDetails userDetails = userDetailsService.loadUserByUsername(authRequest.getUsername());
//      final String jwt = jwtUtil.generateToken(userDetails);
//
//      return ResponseEntity.ok(new AuthResponse(jwt));
//  }
//}

