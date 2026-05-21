package com.HabitTracker.HabitTrack.service;

import com.HabitTracker.HabitTrack.dto.CreateHabitRequest;
import com.HabitTracker.HabitTrack.entity.Habit;

import java.util.List;

public interface HabitService {

    Habit createHabit(CreateHabitRequest request);
    List<Habit> getAllHabits();
    Habit completeHabit(Long id);
    void deleteHabit(Long id);
}
