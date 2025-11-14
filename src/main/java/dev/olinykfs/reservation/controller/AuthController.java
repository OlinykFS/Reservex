package dev.olinykfs.reservation.controller;

import dev.olinykfs.reservation.dto.auth.UserLoginDTO;
import dev.olinykfs.reservation.dto.auth.UserRegisterDTO;
import dev.olinykfs.reservation.services.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public String registerUser(@RequestBody UserRegisterDTO userRegisterDTO) {
        return authService.registerNewUser(userRegisterDTO);
    }
    @PostMapping("/login")
    public String login(@RequestBody UserLoginDTO userLoginDTO) {
        return authService.login(userLoginDTO);
    }
}
