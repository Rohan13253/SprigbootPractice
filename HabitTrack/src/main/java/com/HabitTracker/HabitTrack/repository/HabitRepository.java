package com.HabitTracker.HabitTrack.repository;

/*
* Now that Spring Boot knows what a habit looks like,
* you need to create the layer that handles the
* database operations (saving, deleting, finding, updating).
* This is called the Repository Layer.*/

import com.HabitTracker.HabitTrack.entity.Habit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// Habit is name of the entity and long is the datatype of the primary key of entity
@Repository
public interface HabitRepository extends JpaRepository<Habit,Long> {
/*
* You don't need to write any implementation code or SQL queries inside this interface.
* By extending JpaRepository,
* Spring Data JPA automatically writes all the database logic for you behind the scenes.
*
* Once this interface is created, you will instantly be able to run commands like:
    habitRepository.save(newHabit); (Inserts a new habit or updates an existing one)
    habitRepository.findAll(); (Fetches every habit from PostgreSQL)
    habitRepository.findById(id); (Finds a specific habit)
    habitRepository.deleteById(id); (Removes a habit from the database)
* */


}
