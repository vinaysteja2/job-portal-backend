package com.vinaysteja.jobportal.dto;

public record LoginResponseDto(String message, UserDto user, String jwtToken) {
}