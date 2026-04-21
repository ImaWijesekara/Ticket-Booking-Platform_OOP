package com.TicketBooking.MovieTicketBooking.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // Automatically generates 1, 2, 3...

    @Column(nullable = false)
    private String fullName;

    @Column(nullable = false, unique = true) // The database will enforce unique emails!
    private String email;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    private String role; // e.g., "CUSTOMER" or "ADMIN"

}
