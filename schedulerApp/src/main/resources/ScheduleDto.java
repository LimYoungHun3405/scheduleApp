package com.example.schedule.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;

@Getter
public class ScheduleRequestDto {
    @NotBlank
    private String title;

    private String content;
}

@Getter
class ScheduleResponseDto {
    private Long id;
    private String title;
    private String content;
    private Long userId;
    private String username;
    private java.time.LocalDateTime createdAt;

    public ScheduleResponseDto(Long id, String title, String content, Long userId, String username, java.time.LocalDateTime createdAt) {
        this.id = id;
        this.title = title;
        this.content = content;
        this.userId = userId;
        this.username = username;
        this.createdAt = createdAt;
    }
}
