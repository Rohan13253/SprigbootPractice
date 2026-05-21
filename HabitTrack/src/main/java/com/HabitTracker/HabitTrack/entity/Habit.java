package com.HabitTracker.HabitTrack.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
import org.springframework.context.annotation.Primary;

/*The Habit entity class represents a single row inside your
PostgreSQL database table. Every time someone adds a new habit,
it will have its own auto-generated ID, a title, a streak count,
and a boolean flag showing whether it's completed today.
 */

@Entity // so Spring knows it's a database table
@Data // Lombok's magic annotation for getters and setters
public class Habit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    String title;
    int streakCount;
    boolean completedToday;
}
