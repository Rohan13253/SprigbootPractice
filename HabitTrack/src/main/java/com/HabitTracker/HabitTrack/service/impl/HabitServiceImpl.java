package com.HabitTracker.HabitTrack.service.impl;

import com.HabitTracker.HabitTrack.dto.CreateHabitRequest;
import com.HabitTracker.HabitTrack.entity.Habit;
import com.HabitTracker.HabitTrack.repository.HabitRepository;
import com.HabitTracker.HabitTrack.service.HabitService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@Service
public class HabitServiceImpl  implements HabitService {

    private final HabitRepository habitRepository;

    @Override
    public Habit createHabit(CreateHabitRequest request) {
        Habit habit = new Habit();
        habit.setTitle(request.getTitle());
        habit.setCompletedToday(false);
        habit.setStreakCount(0);
        habitRepository.save(habit);
        return habit;
    }

    @Override
    public List<Habit> getAllHabits() {
        return this.habitRepository.findAll();
    }

    @Override
    public Habit completeHabit(Long id) {
        Habit habit = habitRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Habit not found with id: " + id));
        habit.setStreakCount(habit.getStreakCount()+1);
        habit.setCompletedToday(true);
        return habitRepository.save(habit);
    }

    @Override
    public void deleteHabit(Long id) {
        this.habitRepository.deleteById(id);
    }
}
