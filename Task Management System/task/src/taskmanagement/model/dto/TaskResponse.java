package taskmanagement.model.dto;

import jakarta.persistence.CascadeType;
import jakarta.persistence.OneToOne;
import taskmanagement.model.entity.Status;
import taskmanagement.model.entity.Task;

public record TaskResponse(
        String id,
        String title,
        String description,
        Status status,
        String author
) {

    public static TaskResponse of (Task task){
        return new TaskResponse(
                String.valueOf(task.getId()),
                task.getTitle(),
                task.getDescription(),
                task.getStatus(),
                task.getAuthor().getEmail()
        );
    }
}
