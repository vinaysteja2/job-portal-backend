package com.vinaysteja.jobportal.dto;

public record TodoDto(Long userId, Long id, String title, boolean completed) {
}