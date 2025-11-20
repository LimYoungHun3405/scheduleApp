package com.example.schedule.service;

import com.example.schedule.dto.ScheduleRequestDto;
import com.example.schedule.dto.ScheduleResponseDto;
import com.example.schedule.entity.Schedule;
import com.example.schedule.entity.User;
import com.example.schedule.repository.ScheduleRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

@Service
public class ScheduleService {

    private final ScheduleRepository scheduleRepository;
    private final UserService userService;

    public ScheduleService(ScheduleRepository scheduleRepository, UserService userService) {
        this.scheduleRepository = scheduleRepository;
        this.userService = userService;
    }

    @Transactional
    public ScheduleResponseDto create(Long userId, ScheduleRequestDto dto) {
        User user = userService.findById(userId);
        Schedule schedule = new Schedule(dto.getTitle(), dto.getContent(), user);
        scheduleRepository.save(schedule);
        return new ScheduleResponseDto(schedule.getId(), schedule.getTitle(), schedule.getContent(), user.getId(), user.getUsername(), schedule.getCreatedAt());
    }

    public ScheduleResponseDto getOne(Long id) {
        Schedule s = scheduleRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Schedule not found"));
        return new ScheduleResponseDto(s.getId(), s.getTitle(), s.getContent(), s.getUser().getId(), s.getUser().getUsername(), s.getCreatedAt());
    }

    @Transactional
    public ScheduleResponseDto update(Long id, Long userId, ScheduleRequestDto dto) {
        Schedule s = scheduleRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Schedule not found"));
        if (!s.getUser().getId().equals(userId)) throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Not authorized");
        s.update(dto.getTitle(), dto.getContent());
        return new ScheduleResponseDto(s.getId(), s.getTitle(), s.getContent(), s.getUser().getId(), s.getUser().getUsername(), s.getCreatedAt());
    }

    @Transactional
    public void delete(Long id, Long userId) {
        Schedule s = scheduleRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Schedule not found"));
        if (!s.getUser().getId().equals(userId)) throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Not authorized");
        scheduleRepository.delete(s);
    }
}
