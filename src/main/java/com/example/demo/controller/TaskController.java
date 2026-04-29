package com.example.demo.controller;

import com.example.demo.task.DynamicSchedulerManager;
import com.example.demo.task.entity.ScheduleEntity;
import com.example.demo.task.repository.ScheduleRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/schedule-tasks")
public class TaskController {


    private final DynamicSchedulerManager schedulerManager;

    private final ScheduleRepository taskRepository;


    public TaskController(DynamicSchedulerManager schedulerManager, ScheduleRepository taskRepository) {
        this.schedulerManager = schedulerManager;
        this.taskRepository = taskRepository;
    }


    @PostMapping
    public ResponseEntity<ScheduleEntity> createTask(@RequestBody ScheduleEntity scheduleEntity) {
        ScheduleEntity savedEntity = taskRepository.save(scheduleEntity);

        if (savedEntity.isActive()) {
            schedulerManager.scheduleTask(savedEntity);
        }

        return ResponseEntity.ok(savedEntity);
    }


    @PutMapping("/{id}")
    public ResponseEntity<ScheduleEntity> updateTask(@PathVariable Long id, @RequestBody ScheduleEntity task) {
        task.setId(id);
        ScheduleEntity updatedEntity = taskRepository.save(task);

        schedulerManager.refreshTask(id);

        return ResponseEntity.ok(updatedEntity);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id) {
        ScheduleEntity task = taskRepository.findById(id).orElse(null);
        if (task != null) {
            schedulerManager.cancelTask(task.getTaskName());
            taskRepository.deleteById(id);
        }

        return ResponseEntity.noContent().build();
    }


    @PostMapping("/refresh")
    public ResponseEntity<Void> refreshAllTask() {
        schedulerManager.refreshAllTasks();
        return ResponseEntity.ok().build();
    }

    @GetMapping
    public ResponseEntity<List<ScheduleEntity>> getAllTasks() {
        return ResponseEntity.ok(taskRepository.findAll());
    }

}
