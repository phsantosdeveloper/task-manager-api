package com.example.taskmanager.controllers;

import com.example.taskmanager.dtos.TaskMinDTO;
import com.example.taskmanager.dtos.TaskRequestDTO;
import com.example.taskmanager.dtos.TaskResponseDTO;
import com.example.taskmanager.services.TaskService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping(value = "/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<Page<TaskMinDTO>> findAll(@RequestParam(name = "name", required = false) String name,
                                                    Pageable pageable) {
        Page<TaskMinDTO> dtos = taskService.findAll(name, pageable);
        return ResponseEntity.ok().body(dtos);
    }

    @GetMapping(value = "/{id}")
    @PreAuthorize("hasAnyRole('ROLE_ADMIN', 'ROLE_USER')")
    public ResponseEntity<TaskResponseDTO> findById(@PathVariable Long id) {
        TaskResponseDTO dto = taskService.findById(id);
        return ResponseEntity.ok().body(dto);
    }

    @GetMapping(value = "/mytasks")
    @PreAuthorize("hasRole('ROLE_USER')")
    public ResponseEntity<Page<TaskResponseDTO>> findByMyTasks(Pageable pageable) {
        Page<TaskResponseDTO> dtos = taskService.findByMyTasks(pageable);
        return ResponseEntity.ok().body(dtos);
    }

    @PostMapping
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<TaskResponseDTO> insert(@Valid @RequestBody TaskRequestDTO request) {
        TaskResponseDTO dto = taskService.insert(request);
        URI uri = ServletUriComponentsBuilder.fromPath("/{id}").buildAndExpand(dto.id()).toUri();
        return ResponseEntity.created(uri).body(dto);
    }

    @PutMapping(value = "/{id}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<TaskResponseDTO> update(@PathVariable Long id, @Valid @RequestBody TaskRequestDTO request) {
        TaskResponseDTO dto = taskService.update(id, request);
        return ResponseEntity.ok().body(dto);
    }

    @PatchMapping(value = "/{id}/start")
    @PreAuthorize("hasAnyRole('ROLE_ADMIN', 'ROLE_USER')")
    public ResponseEntity<TaskResponseDTO> startProgress(@PathVariable Long id) {
        TaskResponseDTO dto = taskService.startProgress(id);
        return ResponseEntity.ok().body(dto);
    }

    @PatchMapping(value = "/{id}/block")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<TaskResponseDTO> block(@PathVariable Long id) {
        TaskResponseDTO dto = taskService.block(id);
        return ResponseEntity.ok().body(dto);
    }

    @PatchMapping(value = "/{id}/conclude")
    @PreAuthorize("hasAnyRole('ROLE_ADMIN', 'ROLE_USER')")
    public ResponseEntity<TaskResponseDTO> conclude(@PathVariable Long id) {
        TaskResponseDTO dto = taskService.conclude(id);
        return ResponseEntity.ok().body(dto);
    }

    @DeleteMapping(value = "/{id}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        taskService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
