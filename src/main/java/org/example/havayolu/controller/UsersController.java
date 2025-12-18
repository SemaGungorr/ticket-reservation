package org.example.havayolu.controller;

import org.example.havayolu.dto.UserDto;
import org.example.havayolu.entity.Users;
import org.example.havayolu.entity.enums.Roles;
import org.example.havayolu.service.UsersService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("users")
public class UsersController {
    private final UsersService usersService;

    public UsersController(UsersService usersService) {
        this.usersService = usersService;
    }

    @PostMapping
    public ResponseEntity<Users> createUsers(@RequestBody UserDto UserDto){
        return new ResponseEntity<>(usersService.createUser(UserDto), HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<Users> login(@RequestParam String tc,@RequestParam String password){
        return new ResponseEntity<>(usersService.loginUser(tc,password),HttpStatus.OK);
    }
    
    @PutMapping("/updateRole/{userId}")
    public ResponseEntity<Void> updateUserRole(@PathVariable int userId) {
        usersService.updateUserRole(userId);
        return ResponseEntity.noContent().build();
    }
}