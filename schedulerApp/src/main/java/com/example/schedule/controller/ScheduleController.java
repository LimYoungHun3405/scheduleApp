package com.example.schedule.controller;

import com.example.schedule.dto.ScheduleRequestDto;
import com.example.schedule.dto.ScheduleResponseDto;
import com.example.schedule.service.ScheduleService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/schedules")
public class ScheduleController {

    private final ScheduleService scheduleService;

    public ScheduleController(ScheduleService scheduleService) {
        this.scheduleService = scheduleService;
    }

    private Long getSessionUserId(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session == null) return null;
        Object o = session.getAttribute("userId");
        return o == null ? null : (Long) o;
    }

    @PostMapping
    public ResponseEntity<ScheduleResponseDto> create(@Validated @RequestBody ScheduleRequestDto dto, HttpServletRequest request) {
        Long userId = getSessionUserId(request);
        return ResponseEntity.ok(scheduleService.create(userId, dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ScheduleResponseDto> getOne(@PathVariable Long id) {
        return ResponseEntity.ok(scheduleService.getOne(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ScheduleResponseDto> update(@PathVariable Long id, @Validated @RequestBody ScheduleRequestDto dto, HttpServletRequest request) {
        Long userId = getSessionUserId(request);
        return ResponseEntity.ok(scheduleService.update(id, userId, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id, HttpServletRequest request) {
        Long userId = getSessionUserId(request);
        scheduleService.delete(id, userId);
        return ResponseEntity.ok("삭제되었습니다");
    }
}
