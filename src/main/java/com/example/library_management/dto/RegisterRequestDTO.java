package com.example.library_management.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class RegisterRequestDTO {

    private String username;
    protected String email;
    private String password;

}
