package edu.javaapp.member;

import java.time.LocalDateTime;

public record Member(Long id, String name, String email, String phone, LocalDateTime createdAt) {
}
