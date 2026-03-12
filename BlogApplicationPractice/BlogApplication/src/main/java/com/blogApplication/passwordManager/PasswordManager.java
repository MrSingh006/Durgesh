package com.blogApplication.passwordManager;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;


public class PasswordManager {

    public static void main(String[] args) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

        String encoded = encoder.encode("345435dgdf");
        System.out.println("Encoded: " + encoded);

        System.out.println("Matches: " + encoder.matches("345435dgdf", encoded));
    }

    // paurav@Gmail.com = 1234dfgh = $2a$10$/yCfHEuCg.QgWe7znN4HU.YP5fZc6fRqHTvTDhpQhDaUsOQzX5h2a
    // puru@Gmail.com = 2343dsfd = $2a$10$TmFEO49zXoIrrrR1YnvvF.W6HkQsyqDQZCjQlb6AvDyVHCKyG2dT2
    // p@Gmail.com = 345435dgdf = $2a$10$i1RWb5YXlLdy5QwIX0eNauT6wPfhRzBY7hS9EU3dJncAh0vL8kFz.
    // asd@cvbvc = 5656asdasd = $2a$10$017Bp2BOYIyPqIPLqtWFRuSUOWHWFhJiiUq69UgmJICyT1ja8UWYO
}
