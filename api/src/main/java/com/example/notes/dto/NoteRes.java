package com.example.notes.dto;

import java.time.LocalDateTime;

public record NoteRes(
    Long id,
    String title,
    String content,
    LocalDateTime createdAt,
    LocalDateTime updatedAt
) {}
