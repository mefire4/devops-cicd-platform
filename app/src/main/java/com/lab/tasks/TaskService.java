package com.lab.tasks;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class TaskService {
    private final Map<Long, Task> tasks = new ConcurrentHashMap<>();
    private final AtomicLong sequence = new AtomicLong(0);

    public List<Task> findAll() {
        return new ArrayList<>(tasks.values());
    }

    public Optional<Task> findById(Long id) {
        return Optional.ofNullable(tasks.get(id));
    }

    public Task create(Task task) {
        task.setId(sequence.incrementAndGet());
        tasks.put(task.getId(), task);
        return task;
    }

    public Optional<Task> update(Long id, Task update) {
        Task existing = tasks.get(id);
        if (existing == null) {
            return Optional.empty();
        }
        existing.setTitle(update.getTitle());
        existing.setDone(update.isDone());
        return Optional.of(existing);
    }

    public boolean delete(Long id) {
        return tasks.remove(id) != null;
    }
}
