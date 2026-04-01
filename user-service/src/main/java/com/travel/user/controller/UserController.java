package com.travel.user.controller;

import com.travel.user.dto.AuthRequest;
import com.travel.user.dto.UserDTO;
import com.travel.user.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
@Slf4j
public class UserController {

    private final UserService userService;

    @PostMapping("/validate")
    public ResponseEntity<Boolean> validateUser(@RequestBody AuthRequest request) {

        log.info("Validate User API: /api/v1/users/validate");
        boolean isValid = userService.validateUser(request.username(), request.password());
        return ResponseEntity.ok(isValid);
    }

    @PostMapping
    public ResponseEntity<UserDTO> createUser(
            @RequestBody @Valid UserDTO userDTO) {

        log.info("Create User API: /api/v1/users");
        return ResponseEntity.ok(userService.createUser(userDTO));
    }

    @GetMapping(value = "/{userId}")
    public ResponseEntity<UserDTO> fetchUser(
            @PathVariable("userId") Long userId) {

        log.info("Fetch User API: /api/v1/users/{}",userId);
        return ResponseEntity.ok(userService.fetchUser(userId));
    }
}
