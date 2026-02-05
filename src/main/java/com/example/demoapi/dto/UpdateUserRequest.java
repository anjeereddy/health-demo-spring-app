package com.example.demoapi.dto;
public record UpdateUserRequest(
        String firstName,
        String lastName,
        String phoneNo,
        String gender,
        Integer age,
        String country,
        String address,
        String pincode,
        Long roleId
) {
}
