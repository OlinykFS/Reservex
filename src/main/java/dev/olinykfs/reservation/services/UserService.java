package dev.olinykfs.reservation.services;

import dev.olinykfs.reservation.dto.auth.UserRegisterDTO;
import dev.olinykfs.reservation.dto.user.UserUpdateDTO;
import dev.olinykfs.reservation.entity.User;
import dev.olinykfs.reservation.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    public User findUserByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    public User saveUser(UserRegisterDTO userRegisterDTO) {
        User user = new User();
        user.setEmail(userRegisterDTO.email());
        user.setPassword(userRegisterDTO.password());
        user.setFirstName(userRegisterDTO.firstName());
        user.setLastName(userRegisterDTO.lastName());
        user.setPhoneNumber(userRegisterDTO.phoneNumber());
        return userRepository.save(user);
    }

    public String deleteUser(String email) {
        userRepository.deleteByEmail(email);
        return "User has been deleted";
    }

    public User updateUser(UserUpdateDTO userUpdateDTO) {

    }


}
