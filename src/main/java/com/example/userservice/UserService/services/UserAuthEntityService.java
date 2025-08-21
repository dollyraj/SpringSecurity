package com.example.userservice.UserService.services;

import com.example.userservice.UserService.models.UserAuthEntity;
import com.example.userservice.UserService.repositories.UserAuthEntityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserAuthEntityService implements UserDetailsService {

    @Autowired
    private UserAuthEntityRepository userAuthEntityRepository;
    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    public UserDetails createUser(UserAuthEntity userAuth){
        //Hash the password before saving
        userAuth.setPassword(passwordEncoder.encode(userAuth.getPassword()));
        //userAuth.setRole(userAuth.getRole());
        return userAuthEntityRepository.save(userAuth);
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        if(userAuthEntityRepository.findByUsername(username).isEmpty()){
            throw new UsernameNotFoundException("User not found");
        }

        return userAuthEntityRepository.findByUsername(username).get();
    }


    public ResponseEntity getUserById(Long userId) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        Object principal = authentication.getPrincipal();
        if (principal instanceof UserAuthEntity) {
            UserAuthEntity currentUser = (UserAuthEntity) principal;
            if (!currentUser.getId().equals(userId)) {
                return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Access denied: You can only access your own data");
            }
            // Proceed to return user info
            return ResponseEntity.ok(currentUser);
            //  return userAuthEntityRepository.findById(userId).get();
        }

        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("User not authenticated");
    }




    public List<UserAuthEntity> getAllUsers() {
        return userAuthEntityRepository.findAll();

    }



}
