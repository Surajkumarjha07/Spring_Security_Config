package com.springsecurity.app.DTOs;

import lombok.Getter;
import lombok.Setter;

public class AuthRequest {

    @Getter
    @Setter
    public static class loginRequest {
        private String email;
        private String password;
    }
}
