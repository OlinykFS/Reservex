package dev.olinykfs.reservation.services;

import dev.olinykfs.reservation.dto.auth.UserLoginDTO;
import dev.olinykfs.reservation.dto.auth.UserRegisterDTO;
import dev.olinykfs.reservation.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;

    public String registerNewUser(UserRegisterDTO userRegisterDTO) {

        return "jwt";
    }

    public String login(UserLoginDTO userLoginDTO) {

        return "jwt";
    }
}
