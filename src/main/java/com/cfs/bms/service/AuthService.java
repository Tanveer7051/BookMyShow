package com.cfs.bms.service;

import com.cfs.bms.dto.AuthDto;
import com.cfs.bms.dto.SignUpDto;
import com.cfs.bms.model.User;
import com.cfs.bms.repository.UserRepository;
import com.cfs.bms.util.Jwt;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final ModelMapper modelMapper;
    private final EmailService emailService;
    private final AuthenticationManager manager;
    private final Jwt jwt;
    private final PasswordEncoder passwordEncoder;

    public User getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        return userRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new UsernameNotFoundException("User not found with this email"));
    }



    public SignUpDto registerUser(SignUpDto user) {
//        before save in db i want to check if the username already exists in the db
        if(userRepository.existsByEmail(user.getEmail())){
            throw new RuntimeException("Email already exists");
        }
        User newUser = modelMapper.map(user,User.class);
        newUser.setActivationCode(UUID.randomUUID().toString());
        newUser.setPassword(passwordEncoder.encode(user.getPassword()));
        userRepository.save(newUser);

        String activationUrl = "http://localhost:8080/v1.0/auth/activate?token=" + newUser.getActivationCode();
        String Subject = "Please Activate your account";
        String body = "Click on the link below to activate your account:\n" + activationUrl;
        emailService.sendEmail(newUser.getEmail(), Subject, body);
        return modelMapper.map(newUser, SignUpDto.class);
    }


    public boolean activateUser(String code) {
       return userRepository.findByActivationCode(code)
               .map(x-> {
                   x.setIsActive(true);
                   userRepository.save(x);
                   return true;
               })
               .orElseThrow(() -> new RuntimeException("Invalid activation code"));
    }
    // other methods
    public boolean isActivated(String email) {
        return userRepository.findByEmail(email)
                .map(User::getIsActive)
                .orElse(false);
    }

    // login and logout methods
    public Map<String, String> login(AuthDto authDto) {
        try{
            System.out.println("Login start");
            manager.authenticate(new UsernamePasswordAuthenticationToken(authDto.getEmail(), authDto.getPassword() ));
            System.out.println("Login -->start");
            String token = jwt.generateToken(authDto.getEmail());
            System.out.println("Login -------->start");
            authDto.setPassword(passwordEncoder.encode(authDto.getPassword()));
            System.out.println("Login ------------------------->start");
            return Map.of("token", token,
                    "email", authDto.getEmail());
        }catch (Exception e){
            throw new RuntimeException("Invalid username/password");
        }
    }

    public AuthDto logout() {
        SecurityContextHolder.clearContext();
        return new AuthDto();
    }
}
