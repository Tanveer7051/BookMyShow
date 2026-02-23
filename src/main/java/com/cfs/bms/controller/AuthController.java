package com.cfs.bms.controller;

import com.cfs.bms.dto.AuthDto;
import com.cfs.bms.dto.SignUpDto;
import com.cfs.bms.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<SignUpDto> register(@RequestBody SignUpDto signUpDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(authService.registerUser(signUpDto));
    }

    @PostMapping("/login")
    public ResponseEntity<Map<String,String>> login(@RequestBody AuthDto authDto) {
        try {
            if (!authService.isActivated(authDto.getEmail())) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("message :", "User not activated. Please check your email for the activation link."));
            }
            Map<String, String> response = authService.login(authDto);
            return ResponseEntity.ok(response);
        }catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of("message", "Error occurred while processing request: " + e.getMessage()));
        }
    }

    @GetMapping("/activate")
    public ResponseEntity<String> verifyAcc(@RequestParam String token) {
        if (authService.activateUser(token)){
        return ResponseEntity.status(HttpStatus.ACCEPTED).body("Profile activated is successfully: do enjoy with our services ✔️✅✅");}
        else return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Token is invalid or expired.");
    }

    @GetMapping("/logout")
    public ResponseEntity<AuthDto> logout() {
        return ResponseEntity.ok(authService.logout());
    }

//    @RequestMapping("/refresh-token")
//    public String refreshToken(String refreshToken) {
//        return authService.refreshToken(refreshToken);
//    }

    // test api
    @GetMapping("/test")
    public String check() {
        return "test is successful!";
    }

}
