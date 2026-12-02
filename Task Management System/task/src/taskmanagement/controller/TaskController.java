package taskmanagement.controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import taskmanagement.model.dto.TaskRequest;
import taskmanagement.model.dto.TaskResponse;
import taskmanagement.service.TaskService;

import java.util.List;

@RestController
public class TaskController {

    public final TaskService taskService;

    public TaskController(TaskService taskService){
        this.taskService = taskService;
    }


    @GetMapping("/api/tasks")
    @ResponseBody
    public ResponseEntity<List<TaskResponse>> getTasks( @RequestParam(required = false) @Email String author){
        List<TaskResponse> tasks = taskService.readTasks(author);
        return ResponseEntity.ok(tasks);
    }

    @PostMapping("/api/tasks")
    @ResponseBody
    public ResponseEntity<TaskResponse> postTask(@AuthenticationPrincipal UserDetails userDetails, @Valid @RequestBody TaskRequest taskRequest){

        TaskResponse task = this.taskService.createTask(taskRequest.title(), taskRequest.description(), userDetails.getUsername());

        return ResponseEntity.ok(task);
    }
}
