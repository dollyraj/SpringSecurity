package com.example.userservice.UserService.controllers;

import com.example.userservice.UserService.models.UserAuthEntity;
import com.example.userservice.UserService.security.AuthService;
import com.example.userservice.UserService.services.UserAuthEntityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class UserAuthController {

    @Autowired
    private UserAuthEntityService userAuthEntityService;

    @Autowired
    private AuthService authService;


    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody UserAuthEntity userAuth){
        //save user
        userAuthEntityService.createUser(userAuth);
        return ResponseEntity.ok("User registered successfully!");
    }

    @PostMapping("/login")
    public ResponseEntity<String> logIn(@RequestBody UserAuthEntity userAuth){
        String status=authService.verify(userAuth);
        return ResponseEntity.ok(status);
    }

    @GetMapping("/users/{userid}")
    public ResponseEntity getUSerById(@PathVariable Long userid){
        return ResponseEntity.ok(userAuthEntityService.getUserById(userid));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/users")
    public ResponseEntity getAllUsers(){
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null) return ResponseEntity.ok("No Authentication");

       // return "User: " + auth.getName() + ", Authorities: " + auth.getAuthorities();
        return ResponseEntity.ok(userAuthEntityService.getAllUsers());
    }

    @GetMapping("/debug-auth")
    public String debugAuth() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null) return "No Authentication";

        return "User: " + auth.getName() + ", Authorities: " + auth.getAuthorities();
    }


}
