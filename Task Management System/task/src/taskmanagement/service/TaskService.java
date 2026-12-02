package taskmanagement.service;

import org.springframework.stereotype.Service;
import taskmanagement.model.dto.TaskResponse;
import taskmanagement.model.entity.Account;
import taskmanagement.model.entity.Status;
import taskmanagement.model.entity.Task;
import taskmanagement.repository.AccountRepository;
import taskmanagement.repository.TaskRepository;

import java.util.ArrayList;
import java.util.List;

@Service
public class TaskService {

    public final TaskRepository taskRepository;
    private final AccountRepository accountRepository;


    public TaskService(TaskRepository taskRepository, AccountRepository accountRepository){
    this.taskRepository = taskRepository;
    this.accountRepository = accountRepository;
}

    public List<TaskResponse> readTasks(String email){
        List<Task> tasks;

        if(email != null && !email.isBlank()){
             tasks = taskRepository.findTaskByAuthorEmailOrderByIdDesc(email);
        }else{
            tasks = taskRepository.findAllByOrderByIdDesc();
        }

        return tasks.stream()
                .map(TaskResponse::of)
                .toList();
    }

    public TaskResponse createTask(String title, String description, String email){

        Account account = this.accountRepository.findByEmail(email).orElseThrow();

        Task task = new Task(title, description, Status.CREATED, account);

        Task savedTask =  taskRepository.save(task);

        return TaskResponse.of(savedTask);
    }
}
