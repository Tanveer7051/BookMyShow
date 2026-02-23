package com.cfs.bms.service;


import com.cfs.bms.dto.SignUpDto;
import com.cfs.bms.model.User;
import com.cfs.bms.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProfileService {


    private final UserService userService;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthService authService;
    private final ModelMapper modelMapper;

    public SignUpDto getProfile() {
        User user = authService.getCurrentUser();
        User profile = userRepository.findByEmail(user.getEmail()).orElseThrow(() -> new IllegalArgumentException("User not found"));
        return modelMapper.map(profile, SignUpDto.class);
    }

    public void updateProfile(SignUpDto signUpDto) {
        User userId = authService.getCurrentUser();
        userRepository.findByEmail(userId.getEmail()).ifPresent(user -> {
            user.setName(signUpDto.getName());
            user.setEmail(signUpDto.getEmail());
            user.setPhoneNumber(signUpDto.getPhoneNumber());
            userRepository.save(user);
        });
    }

    public void forgetPassword(String newPassword) {
        User userFp = authService.getCurrentUser();
        userRepository.findByEmail(userFp.getEmail()).ifPresent(user -> {
            user.setPassword(passwordEncoder.encode(newPassword));
            userRepository.save(user);
        });
    }

}
