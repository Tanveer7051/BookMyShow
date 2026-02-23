package com.cfs.bms.controller;


import com.cfs.bms.dto.SeatDto;
import com.cfs.bms.dto.SignUpDto;
import com.cfs.bms.service.ProfileService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/profile")
public class ProfileController {
    // Your implementation for the ProfileController class
    private final ProfileService profileService;

    @GetMapping
    public ResponseEntity<SignUpDto> getProfile() {
        return ResponseEntity.ok(profileService.getProfile());
    }


    @PutMapping
    public ResponseEntity<Void> updateProfile(@RequestBody SignUpDto signUpDto) {
        profileService.updateProfile(signUpDto);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping
    public ResponseEntity<Void> forgetPassword(@RequestBody SignUpDto signUpDto) {
        profileService.forgetPassword(signUpDto.getPassword());
        return ResponseEntity.noContent().build();
    }
}
