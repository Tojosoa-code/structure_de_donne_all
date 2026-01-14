package TODO;

import java.time.LocalDateTime;

public class ToDo {
    private String title;
    private String description;
    private LocalDateTime createdAt;
    private LocalDateTime mustBeFinishedAt;
    private LocalDateTime finishedAt;

    // Constructeur
    public ToDo(String title, String description, LocalDateTime mustBeFinishedAt) {
        this.title = title;
        this.description = description;
        this.createdAt = LocalDateTime.now();
        this.mustBeFinishedAt = mustBeFinishedAt;
        this.finishedAt = null; // pas encore terminée
    }

    // Getters
    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getMustBeFinishedAt() {
        return mustBeFinishedAt;
    }

    public LocalDateTime getFinishedAt() {
        return finishedAt;
    }

    // Setters
    public void setTitle(String title) {
        this.title = title;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setMustBeFinishedAt(LocalDateTime mustBeFinishedAt) {
        this.mustBeFinishedAt = mustBeFinishedAt;
    }

    public void setFinishedAt(LocalDateTime finishedAt) {
        this.finishedAt = finishedAt;
    }

    // Méthode pour marquer la tâche comme terminée
    public void markAsFinished() {
        this.finishedAt = LocalDateTime.now();
    }

    // Vérifier si la tâche est terminée
    public boolean isFinished() {
        return this.finishedAt != null;
    }

    @Override
    public String toString() {
        return "ToDo{" +
                "title='" + title + '\'' +
                ", description='" + description + '\'' +
                ", createdAt=" + createdAt +
                ", mustBeFinishedAt=" + mustBeFinishedAt +
                ", finishedAt=" + finishedAt +
                '}';
    }
}