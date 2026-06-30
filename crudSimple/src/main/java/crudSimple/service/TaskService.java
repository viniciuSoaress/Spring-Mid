package crudSimple.service;

import crudSimple.domain.Task;
import crudSimple.domain.TaskRequestDTO;
import crudSimple.repository.TaskRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService( TaskRepository taskRepository){
        this.taskRepository = taskRepository;
    }

    private Task getTaskById(UUID id){
        Task task = this.taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not folder!"));
        return task;
    }

    @Transactional
    public Task createTask(TaskRequestDTO data){
        Task task = new Task();
        task.setContent(data.content());
        task.setIs_completed(data.is_completed());

        return this.taskRepository.save(task);
    }

    public Page<Task> getAllTasks(int page, int size){
        Pageable pageable = PageRequest.of(page, size);
        Page<Task> tasks = this.taskRepository.findAll(pageable);

        return tasks;
    }

    @Transactional
    public void updateTask(UUID id, TaskRequestDTO data){
        Task task = this.getTaskById(id);

        task.setIs_completed(data.is_completed());
        task.setContent(data.content());
        this.taskRepository.save(task);
    }

    @Transactional
    public void deleteTask(UUID id){
        Task task = this.getTaskById(id);
        this.taskRepository.delete(task);
    }
}
