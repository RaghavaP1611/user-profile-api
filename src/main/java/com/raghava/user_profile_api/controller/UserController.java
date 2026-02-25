package com.raghava.user_profile_api.controller;

import com.raghava.user_profile_api.dto.CreateUserRequest;
import com.raghava.user_profile_api.model.User;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@RestController
@RequestMapping("/users")
public class UserController {

   // In memory storage (acts like dummy database)
    private final Map<String, User> users = new ConcurrentHashMap<>();

    @PostMapping
    public ResponseEntity<User> createUser(@Valid @RequestBody CreateUserRequest req) {

        // generate unique id
        String id = UUID.randomUUID().toString();

        // create user object
        User user = new User(id, req.getName(), req.getEmail());

        // store in memory
        users.put(id, user);

        // return 201
        return ResponseEntity.created(URI.create("/users/" + id)).body(user);
    }
    
}
