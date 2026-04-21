package com.TicketBooking.MovieTicketBooking.exception;

public class EmailAlreadyExistsException extends RuntimeException {
    public EmailAlreadyExistsException(String message) {
        super(message); // This passes our custom message to the main Java error handler
    }

}
