package com.mustafa.user_profile_demo;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
@CrossOrigin(origins = "http://localhost:5173")
public class UserController {

    private final UserService userService;
    private final UserRepository userRepository;

    public UserController(
            UserRepository userRepository,
            UserService userService
    ) {
        this.userRepository = userRepository;
        this.userService = userService;
    }

    @GetMapping("/profile")
    public List<User> getUsers() {
        return userRepository.findAll();
    }

    @GetMapping("/profile/{id}")
    public User getUser(@PathVariable Long id) {
        return userRepository.findById(id)
                .orElse(null);
    }

    @GetMapping("/delete/{id}")
    public String deleteUser(@PathVariable Long id) {
        userRepository.deleteById(id);

        return "Kullanici silindi";
    }

    @GetMapping("/update/{id}")
    public String updateUser(@PathVariable Long id) {
        User user = userRepository.findById(id)
                .orElse(null);

        if (user == null) {
            return "Kullanici bulunamadi";
        }

        user.setUsername("micheal");
        user.setEmail("michealmyers@gmail.com");

        userRepository.save(user);

        return "Kullanici guncellendi";
    }

    @GetMapping("/create/{username}/{email}/{password}")
    public String createUser(
            @PathVariable String username,
            @PathVariable String email,
            @PathVariable String password
    ) {
        userService.createUser(username, email, password);

        return "Kullanici kaydedildi";
    }

    @PostMapping("/create")
    public String createUser(
            @RequestBody UserRequest request
    ) {
        userService.createUser(
                request.getUsername(),
                request.getEmail(),
                request.getPassword()
        );

        return "Kullanici kaydedildi";
    }
}

