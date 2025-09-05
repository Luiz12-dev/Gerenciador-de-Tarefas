package br.com.atividade.atividadesspring.controller;

import br.com.atividade.atividadesspring.DTOS.TaskDto;
import br.com.atividade.atividadesspring.DTOS.TaskResponseDto;
import br.com.atividade.atividadesspring.services.TaskServices;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/tasks")
public class TaskController {
    private final TaskServices taskServices;

    public TaskController(TaskServices taskServices) {
        this.taskServices = taskServices;
    }

    @PostMapping
    public ResponseEntity<TaskResponseDto> createTask(@RequestBody TaskDto taskDto) {
       TaskResponseDto newTask= taskServices.CreateTaskDto(taskDto);

        return new ResponseEntity<>(newTask,HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<TaskResponseDto>> getAllTasks() {
        List<TaskResponseDto> tasks = taskServices.getAllTasks();
        return new ResponseEntity<>(tasks,HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TaskResponseDto> getTaskById(@PathVariable UUID id) {
        TaskResponseDto task = taskServices.getTaskById(id);
        return new ResponseEntity<>(task,HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TaskResponseDto> updateTask(@PathVariable UUID id, @RequestBody TaskDto taskDto) {
        TaskResponseDto updateTask = taskServices.updateTaskById(id, taskDto);
        return new ResponseEntity<>(updateTask,HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTaskById(@PathVariable UUID id) {
       taskServices.deletarTask(id);
       return ResponseEntity.noContent().build();
    }
}
