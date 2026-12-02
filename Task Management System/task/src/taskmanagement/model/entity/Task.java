package taskmanagement.model.entity;

import jakarta.persistence.*;
import org.springframework.data.annotation.CreatedDate;

import java.time.Instant;

@Entity
public class Task  {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private long id;
    String title;
    String description;
    @Enumerated
    Status status;
    @ManyToOne
    @JoinColumn(nullable=false)
    Account author;
    @CreatedDate
    Instant createdAt;

    public Task(){}

    public Task(String title,
                String description,
                Status status,
                Account author
    ){
        this.title = title;
        this.description = description;
        this.status = status;
        this.author = author;
    }


    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public Account getAuthor() {
        return author;
    }

    public void setAuthor(Account author) {
        this.author = author;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }
}
