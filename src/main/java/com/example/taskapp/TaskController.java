package com.example.taskapp;

import org.springframework.web.bind.annotation.*;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final Map<Long, Task> tasks = new ConcurrentHashMap<>();
    private final AtomicLong counter = new AtomicLong();

    @GetMapping
    public List<Task> all() {
        return new ArrayList<>(tasks.values());
    }

    @PostMapping
    public Task add(@RequestBody Task t) {
        t.setId(counter.incrementAndGet());
        tasks.put(t.getId(), t);
        return t;
    }

    @PutMapping("/{id}")
    public Task update(@PathVariable Long id, @RequestBody Task t) {
        t.setId(id);
        tasks.put(id, t);
        return t;
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        tasks.remove(id);
    }
}