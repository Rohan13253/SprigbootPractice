package com.HabitTracker.HabitTrack.controller;

import com.HabitTracker.HabitTrack.dto.CreateHabitRequest;
import com.HabitTracker.HabitTrack.entity.Habit;
import com.HabitTracker.HabitTrack.service.HabitService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController                 // tells Spring this class handles JSON REST endpoints
@RequestMapping("/api/habits") // sets the base URL prefix for every endpoint inside this class
@RequiredArgsConstructor
public class HabitController {

    private final HabitService habitService;

    @PostMapping
    public ResponseEntity<Habit> createHabit (@RequestBody CreateHabitRequest request)
    {
        Habit savedHabit = habitService.createHabit(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedHabit);
    }

    @GetMapping
    public ResponseEntity<List<Habit>> getAllHabits() {
        List<Habit> habits = habitService.getAllHabits();
        return ResponseEntity.ok(habits);
    }

    @PutMapping("/{id}/complete")
    public ResponseEntity<Habit> completeHabit (@PathVariable Long id)
    {
        Habit completeHabit = habitService.completeHabit(id);
        return ResponseEntity.ok(completeHabit);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteHabit (@PathVariable Long id)
    {
        this.habitService.deleteHabit(id);
        return ResponseEntity.noContent().build();
    }
}
