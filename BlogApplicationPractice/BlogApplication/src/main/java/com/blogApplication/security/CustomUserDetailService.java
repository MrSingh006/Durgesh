package com.blogApplication.security;

import com.blogApplication.entities.Users;
import com.blogApplication.exceptions.ResourceNotFoundException;
import com.blogApplication.repositories.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class CustomUserDetailService implements UserDetailsService {

    private UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        // loading user from database by userName(in our case email is userName)
        Users user = this.userRepository.findByEmail(username)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User", "username", username));

        // Now we want to return "UserDetails", but we have "user" object to convert it
        // into userDetails object make User class implement UserDetails interface
        return user;
    }
}
