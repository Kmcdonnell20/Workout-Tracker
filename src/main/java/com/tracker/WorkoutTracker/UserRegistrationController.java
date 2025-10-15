package com.tracker.WorkoutTracker;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("api/v1/users")
public class UserRegistrationController {

    @GetMapping
    public List<User_registration> getUsers() {
        return List.of(
                new User_registration(
                        1, "Adam@gmail.com", "KalebRocks"
                ),
                new User_registration(
                        1, "Oscar@gmail.com", "KalebRocks2"
                )
        );
    }
}