package br.com.atividade.atividadesspring.services;

import br.com.atividade.atividadesspring.DTOS.TaskDto;
import br.com.atividade.atividadesspring.DTOS.TaskResponseDto;
import br.com.atividade.atividadesspring.models.Task;
import br.com.atividade.atividadesspring.repository.TaskRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class TaskServices {

    private final TaskRepository taskRepository;

    public TaskServices(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public TaskResponseDto CreateTaskDto (TaskDto taskDto) {
        Task newTask = new Task();

        newTask.setDescricao(taskDto.getDescricao());
        newTask.setComplete(false);

        Task savedTask = taskRepository.save(newTask);

        TaskResponseDto taskResponseDto = new TaskResponseDto();

        taskResponseDto.setId(savedTask.getId());
        taskResponseDto.setDescricao(savedTask.getDescricao());
        taskResponseDto.setComplete(savedTask.isComplete());
        return taskResponseDto;
    }

    public TaskResponseDto getTaskById (UUID id) {
        return taskRepository.findById(id).map(task ->
        {TaskResponseDto responseTask = new TaskResponseDto();

        responseTask.setId(task.getId());
        responseTask.setDescricao(task.getDescricao());
        responseTask.setComplete(task.isComplete());

        return responseTask;

        }).orElseThrow(() -> new EntityNotFoundException(id.toString()));
    }

    public List<TaskResponseDto> getAllTasks() {
       List<Task> tasks = taskRepository.findAll();

       return tasks.stream().map(task -> {
           TaskResponseDto responseTask = new TaskResponseDto();
           responseTask.setId(task.getId());
           responseTask.setDescricao(task.getDescricao());
           responseTask.setComplete(task.isComplete());

           return responseTask;
       }).collect(Collectors.toList());


    }

    public void deletarTask (UUID id) {
        taskRepository.deleteById(id);
    }

    public TaskResponseDto updateTaskById(UUID id, TaskDto taskDto) {
        Task task = taskRepository.findById(id).orElseThrow(() -> new EntityNotFoundException(id.toString()));

        task.setDescricao(taskDto.getDescricao());

        taskRepository.save(task);

        TaskResponseDto responseTask = new TaskResponseDto();
        responseTask.setId(task.getId());
        responseTask.setDescricao(task.getDescricao());
        responseTask.setComplete(task.isComplete());

        return responseTask;
    }


}
