package org.example.securityapp.controller;

import lombok.RequiredArgsConstructor;
import org.example.securityapp.core.Resp;
import org.example.securityapp.domain.user.UserService;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RequestMapping("/user")
@RestController
public class UserController {

    private final UserService userService;

    @GetMapping
    public Resp<?> user() {
        return new Resp<>();
    }

}