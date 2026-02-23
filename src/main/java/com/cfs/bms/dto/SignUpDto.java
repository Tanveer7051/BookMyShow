package com.cfs.bms.dto;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SignUpDto {

    private String name;

    private String email;

    private String password;

    private String phoneNumber;

    private String activationCode;

    private boolean isActive;

    private String otp;

//    public SignUpDto(User user) {
//        this.name = user.getName();
//        this.email = user.getEmail();
//        this.phoneNumber = user.getPhoneNumber();
//    }
}
