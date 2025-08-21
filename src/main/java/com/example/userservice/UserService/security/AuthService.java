package com.example.userservice.UserService.security;

import com.example.userservice.UserService.models.UserAuthEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private AuthenticationManager authenticationManager;

//    @Autowired
//    private JWTService jwtService;

    @Autowired
    private JwtTokenHelper jwtTokenHelper;
    public String verify(UserAuthEntity userAuth) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(userAuth.getUsername(),userAuth.getPassword())
        );

        if (authentication.isAuthenticated()) {
            System.out.println("User is authenticated");
            return jwtTokenHelper.generateToken(userAuth);
        } else {
            throw new RuntimeException("Invalid credentials");
        }
    }
}

