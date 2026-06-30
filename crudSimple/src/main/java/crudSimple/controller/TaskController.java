package crudSimple.controller;

import crudSimple.domain.Task;
import crudSimple.domain.TaskRequestDTO;
import crudSimple.service.TaskService;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/task")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @PostMapping
    public ResponseEntity create(@RequestBody @Validated TaskRequestDTO data){
        this.taskService.createTask(data);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping
    public ResponseEntity<Page<Task>> getAll(@RequestParam(defaultValue = "0") int page,
                                             @RequestParam(defaultValue = "10")int size){
        return ResponseEntity.ok(this.taskService.getAllTasks(page, size));
    }

    @PutMapping("/{id}")
    public ResponseEntity update(@PathVariable UUID id, @RequestBody @Validated TaskRequestDTO data){
        this.taskService.updateTask(id, data);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity delete(@PathVariable UUID id){
        this.taskService.deleteTask(id);
        return ResponseEntity.ok().build();
    }
}
