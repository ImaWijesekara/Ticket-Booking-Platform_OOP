package com.TicketBooking.MovieTicketBooking.service;

import com.TicketBooking.MovieTicketBooking.entity.User;
import com.TicketBooking.MovieTicketBooking.exception.EmailAlreadyExistsException;
import com.TicketBooking.MovieTicketBooking.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;

    // We inject the repository so our service can use it to talk to MySQL
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // --- The Registration Logic ---
    public User registerUser(User newUser) {

        // Rule 1: Check if the email already exists
        if (userRepository.existsByEmail(newUser.getEmail())) {
            throw new EmailAlreadyExistsException("A user with the email " + newUser.getEmail() + " is already registered.");
        }

        // Future Rule 2: Here is where we will eventually hash/encrypt the password!
        // (We will add this later when we do Security)

        // Rule 3: If everything is good, save to the database!
        return userRepository.save(newUser);
    }

    // READ: Get a list of all users (Useful for your Admin Dashboard)
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // READ: Get a single user by their ID
    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with ID: " + id));
    }

    // UPDATE: Update an existing user's details
    public User updateUser(Long id, User userDetails) {
        // First, find the user. If they don't exist, this will throw the error above.
        User existingUser = getUserById(id);

        // Update the fields
        existingUser.setFullName(userDetails.getFullName());
        existingUser.setRole(userDetails.getRole());

        // Save the updated user back to the database
        return userRepository.save(existingUser);
    }

    // DELETE: Remove a user from the system
    public void deleteUser(Long id) {
        User existingUser = getUserById(id); // Check if they exist first
        userRepository.delete(existingUser);
    }

}
