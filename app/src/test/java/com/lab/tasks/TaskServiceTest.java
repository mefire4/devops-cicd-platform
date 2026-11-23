package com.lab.tasks;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TaskServiceTest {

    @Test
    void createAssignsId() {
        TaskService service = new TaskService();
        Task created = service.create(new Task(null, "Apprendre Kubernetes", false));
        assertNotNull(created.getId());
        assertEquals(1, service.findAll().size());
    }

    @Test
    void deleteUnknownIdReturnsFalse() {
        assertFalse(new TaskService().delete(99L));
    }
}
