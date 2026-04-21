package com.TicketBooking.MovieTicketBooking.controller;

import com.TicketBooking.MovieTicketBooking.entity.User;
import com.TicketBooking.MovieTicketBooking.exception.EmailAlreadyExistsException;
import com.TicketBooking.MovieTicketBooking.service.UserService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/api/users") // Every URL in this controller will start with /api/users
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // ==========================================
    // CREATE (Register)
    // URL: POST http://localhost:8080/api/users/register
    // ==========================================
    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody User user) {
        try {
            User savedUser = userService.registerUser(user);
            return new ResponseEntity<>(savedUser, HttpStatus.CREATED); // 201 Created
        } catch (EmailAlreadyExistsException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST); // 400 Error
        }
    }

    // ==========================================
    // READ (Get All Users)
    // URL: GET http://localhost:8080/api/users
    // ==========================================
    @GetMapping
    public ResponseEntity<List<User>> getAllUsers() {
        List<User> users = userService.getAllUsers();
        return new ResponseEntity<>(users, HttpStatus.OK); // 200 OK
    }

    // ==========================================
    // READ (Get Single User)
    // URL: GET http://localhost:8080/api/users/1
    // ==========================================
    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Long id) {
        try {
            User user = userService.getUserById(id);
            return new ResponseEntity<>(user, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>((HttpHeaders) null, HttpStatus.NOT_FOUND); // 404 Not Found
        }
    }

    // ==========================================
    // UPDATE (Modify a User)
    // URL: PUT http://localhost:8080/api/users/1
    // ==========================================
    @PutMapping("/{id}")
    public ResponseEntity<User> updateUser(@PathVariable Long id, @RequestBody User userDetails) {
        try {
            User updatedUser = userService.updateUser(id, userDetails);
            return new ResponseEntity<>(updatedUser, HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>((HttpHeaders) null, HttpStatus.NOT_FOUND);
        }
    }

    // ==========================================
    // DELETE (Remove a User)
    // URL: DELETE http://localhost:8080/api/users/1
    // ==========================================
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable Long id) {
        try {
            userService.deleteUser(id);
            return new ResponseEntity<>("User successfully deleted.", HttpStatus.OK);
        } catch (RuntimeException e) {
            return new ResponseEntity<>("User not found.", HttpStatus.NOT_FOUND);
        }
    }
}
