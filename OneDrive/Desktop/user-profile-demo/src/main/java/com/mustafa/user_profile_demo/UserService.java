package com.mustafa.user_profile_demo;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User createUser(String username, String email, String password) {

        User user = new User();

        user.setUsername(username);
        user.setEmail(email);

        String hashedPassword = encoder.encode(password);
        user.setPassword(hashedPassword);
        return userRepository.save(user);
    }


}
