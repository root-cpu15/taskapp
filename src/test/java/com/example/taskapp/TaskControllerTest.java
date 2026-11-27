package com.example.taskapp;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TaskControllerTest {

    @Test
    void addTaskAssignsId() {
        TaskController c = new TaskController();
        Task t = new Task();
        t.setTitle("Faire le rapport");
        Task saved = c.add(t);
        assertNotNull(saved.getId());
        assertEquals(1, c.all().size());
    }

    @Test
    void updateTaskChangesStatus() {
        TaskController c = new TaskController();
        Task saved = c.add(new Task());
        saved.setDone(true);
        c.update(saved.getId(), saved);
        assertTrue(c.all().get(0).isDone());
    }

    @Test
    void deleteTaskRemovesIt() {
        TaskController c = new TaskController();
        Task saved = c.add(new Task());
        c.delete(saved.getId());
        assertTrue(c.all().isEmpty());
    }
}