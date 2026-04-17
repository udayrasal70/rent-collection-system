package com.rentbackend.rent_collection_backend.dto;

import lombok.Data;

@Data
public class LoginRequest {

    private String email;
    private String password;
}
