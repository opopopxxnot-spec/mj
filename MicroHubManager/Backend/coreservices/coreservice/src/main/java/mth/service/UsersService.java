package mth.service;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import mth.models.Users;
import mth.repository.UsersRespository;

@Service
public class UsersService {
    @Autowired
    UsersRespository UR;

    @Autowired
    JwtService JWT;

    @Autowired
    PasswordEncoder passwordEncoder;

    public Object signup(Users U) {
        Map<String, Object> response = new HashMap<>();
        try {
            Long id = UR.checkByEmail(U.getEmail());
            if (id != null) {
                response.put("code", 501);
                response.put("message", "Email ID already registered");
            } else {
                // Encode the password before saving
                U.setPassword(passwordEncoder.encode(U.getPassword()));
                U.setRole(1); // Setting default role to the new user
                U.setStatus(1); // Make the status of the user as active

                UR.save(U); // Insert into the database table (users)

                response.put("code", 200);
                response.put("message", "User account has been created successfully.");
                response.put("email", U.getEmail());
            }
        } catch (Exception e) {
            response.put("code", 500);
            response.put("message", "Error: " + e.getMessage());
        }
        return response;
    }

    public Object signin(Map<String, Object> data) {
        Map<String, Object> response = new HashMap<>();
        try {
            String email = data.get("email").toString();
            String password = data.get("password").toString();
            
            Users user = UR.findByEmail(email);
            
            if (user != null && passwordEncoder.matches(password, user.getPassword())) {
                response.put("code", 200);
                response.put("message", "Login successful");
                response.put("jwt", JWT.generateJWT(user.getEmail(), user.getRole()));
                response.put("user", user.getFullname());
            } else {
                response.put("code", 401);
                response.put("message", "Invalid email or password");
            }
        } catch (Exception e) {
            response.put("code", 500);
            response.put("message", "Error: " + e.getMessage());
        }
        return response;
    }
}
