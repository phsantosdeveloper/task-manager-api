package com.example.taskmanager.services;

import com.example.taskmanager.dtos.TaskMinDTO;
import com.example.taskmanager.dtos.TaskRequestDTO;
import com.example.taskmanager.dtos.TaskResponseDTO;
import com.example.taskmanager.entities.Task;
import com.example.taskmanager.entities.User;
import com.example.taskmanager.entities.enums.TaskStatus;
import com.example.taskmanager.exceptions.DuplicateTaskException;
import com.example.taskmanager.exceptions.ForbiddenException;
import com.example.taskmanager.exceptions.InvalidStatusException;
import com.example.taskmanager.exceptions.ResourceNotFoundException;
import com.example.taskmanager.repositories.TaskRepository;
import com.example.taskmanager.repositories.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TaskService {

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;
    private final AuthService authService;
    private final UserService userService;

    public TaskService(TaskRepository taskRepository, UserRepository userRepository, AuthService authService, UserService userService) {
        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
        this.authService = authService;
        this.userService = userService;
    }

    @Transactional(readOnly = true)
    public Page<TaskMinDTO> findAll(String name, Pageable pageable) {

        if(name != null) {
            Page<Task> tasks = taskRepository.findByNameContainingIgnoreCase(name, pageable);
            return tasks.map(TaskMinDTO::new);
        }

        Page<Task> tasks = taskRepository.findAll(pageable);
        return tasks.map(TaskMinDTO::new);
    }

    @Transactional(readOnly = true)
    public TaskResponseDTO findById(Long id) {
        Task task = searchTask(id);
        authService.validateSelfOrAdmin(task.getResponsible().getId());
        return new TaskResponseDTO(task);
    }

    @Transactional(readOnly = true)
    public Page<TaskResponseDTO> findByMyTasks(Pageable pageable) {
        User me = userService.authenticated();
        Page<Task> tasks = taskRepository.findByResponsibleId(me.getId(), pageable);
        return tasks.map(TaskResponseDTO::new);
    }

    @Transactional
    public TaskResponseDTO insert(TaskRequestDTO request) {
        User responsible = searchUser(request.responsibleId());
        User creator = userService.authenticated();

        validateDuplication(request.name(), request.description());

        Task task = new Task(null, request.name(), request.description(),
                TaskStatus.CREATED, responsible, creator, request.estimatedHours(), null, null);

        task = taskRepository.save(task);
        return new TaskResponseDTO(task);
    }

    @Transactional
    public TaskResponseDTO update(Long id, TaskRequestDTO request) {
        Task currentTask = searchTask(id);

        if(currentTask.getStatus() == TaskStatus.COMPLETED) {
            throw new InvalidStatusException("It is not possible to update a task that has already been completed");
        }

        validateDuplication(request.name(), request.description(), id);

        copyDtoToEntity(currentTask, request);
        currentTask = taskRepository.saveAndFlush(currentTask);
        return new TaskResponseDTO(currentTask);
    }

    @Transactional
    public TaskResponseDTO startProgress(Long id) {
        Task task = searchTask(id);
        authService.validateSelfOrAdmin(task.getResponsible().getId());

        User me = userService.authenticated();

        if(task.getStatus() == TaskStatus.COMPLETED) {
            throw new InvalidStatusException("It is not possible to start a task that has already been completed");
        }
        if(task.getStatus() == TaskStatus.IN_PROGRESS) {
            throw new InvalidStatusException("The task is already in progress");
        }
        if(task.getStatus() == TaskStatus.BLOCKED && !me.hasRole("ROLE_ADMIN")) {
            throw new ForbiddenException("Only an admin can unblock a task");
        }

        task.setStatus(TaskStatus.IN_PROGRESS);
        task = taskRepository.saveAndFlush(task);
        return new TaskResponseDTO(task);
    }

    @Transactional
    public TaskResponseDTO block(Long id) {
        Task task = searchTask(id);

        if(task.getStatus() == TaskStatus.COMPLETED) {
            throw new InvalidStatusException("It is not possible to block a task that has already been completed");
        }
        if(task.getStatus() == TaskStatus.BLOCKED) {
            throw new InvalidStatusException("The task is already blocked");
        }

        task.setStatus(TaskStatus.BLOCKED);
        task = taskRepository.saveAndFlush(task);
        return new TaskResponseDTO(task);
    }

    @Transactional
    public TaskResponseDTO conclude(Long id) {
        Task task = searchTask(id);
        authService.validateSelfOrAdmin(task.getResponsible().getId());

        if(task.getStatus() == TaskStatus.COMPLETED) {
            throw new InvalidStatusException("The task is already completed");
        }
        if(task.getStatus() != TaskStatus.IN_PROGRESS) {
            throw new InvalidStatusException("It is only possible to complete a task that is in progress");
        }

        task.setStatus(TaskStatus.COMPLETED);
        task = taskRepository.saveAndFlush(task);
        return new TaskResponseDTO(task);
    }

    @Transactional
    public void delete(Long id) {
        Task task = searchTask(id);

        if(task.getStatus() != TaskStatus.CREATED) {
            throw new InvalidStatusException("It is only possible to delete a task that has been created");
        }

        taskRepository.delete(task);
    }

    private void copyDtoToEntity(Task currentTask, TaskRequestDTO request) {
        currentTask.setName(request.name());
        currentTask.setDescription(request.description());
        currentTask.setResponsible(searchUser(request.responsibleId()));
        currentTask.setEstimatedHours(request.estimatedHours());
    }

    private Task searchTask(Long id) {
        return taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found, id: " + id));
    }

    private User searchUser(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found, id: " + id));
    }

    private void validateDuplication(String name, String description) {
        if(taskRepository.existsByNameOrDescription(name, description)) {
            throw new DuplicateTaskException("A task with this name or description already exists");
        }
    }

    private void validateDuplication(String name, String description, Long ignoredId) {
        if(taskRepository.existsDuplicateExcludingId(name, description, ignoredId)) {
            throw new DuplicateTaskException("A task with this name or description already exists");
        }
    }

}
