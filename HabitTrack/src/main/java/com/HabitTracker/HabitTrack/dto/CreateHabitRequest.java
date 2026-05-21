package com.HabitTracker.HabitTrack.dto;

import lombok.Data;

@Data
public class CreateHabitRequest {
    private String title;

    /*
    * When a user sends an HTTP request to create a new habit (like "Read 10 pages"),
    * they shouldn't be sending an id or a streakCount. The DTO acts as a buffer.
    * It ensures the outside world can only send the specific data we ask for (the title),
    * keeping our core database entity safe.*/
}
