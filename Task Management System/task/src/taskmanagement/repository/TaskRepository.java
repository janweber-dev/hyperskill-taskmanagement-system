package taskmanagement.repository;

import org.springframework.data.repository.ListCrudRepository;
import taskmanagement.model.entity.Task;

import java.util.List;

public interface TaskRepository extends ListCrudRepository<Task,Long> {

    List<Task> findTaskByAuthorEmailOrderByIdDesc(String email);

    List<Task> findAllByOrderByIdDesc();
}
