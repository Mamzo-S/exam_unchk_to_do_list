package sn.unchk.examUNCK.Service;
import org.springframework.stereotype.Service;
import sn.unchk.examUNCK.Repository.TaskRepository;

import sn.unchk.examUNCK.dto.TaskDTO;
import sn.unchk.examUNCK.Model.Task;
import sn.unchk.examUNCK.Model.TaskStatus;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TaskServiceImpl implements TaskService{

    private final TaskRepository taskRepository;

    public TaskServiceImpl(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @Override
    public List<TaskDTO> getAllTasks() {
        return taskRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public void createTask(TaskDTO taskDTO) {
        Task task = new Task();
        task.setTitle(taskDTO.getTitle());
        task.setDescription(taskDTO.getDescription());
        task.setStatus(TaskStatus.EN_COURS); // Statut par défaut
        taskRepository.save(task);
    }

    @Override
    public void deleteTask(Long id) {
        taskRepository.deleteById(id);
    }

    @Override
    public void markAsCompleted(Long id) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Tâche invalide : " + id));
        task.setStatus(TaskStatus.TERMINE);
        taskRepository.save(task);
    }

    @Override
    public TaskDTO getTaskById(Long id) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Tâche invalide : " + id));
        return convertToDTO(task);
    }

    @Override
    public void updateTask(TaskDTO taskDTO) {
        Task task = taskRepository.findById(taskDTO.getId())
                .orElseThrow(() -> new IllegalArgumentException("Tâche invalide : " + taskDTO.getId()));
        task.setTitle(taskDTO.getTitle());
        task.setDescription(taskDTO.getDescription());
        taskRepository.save(task);
    }

    // Fonctions de mapping
    private TaskDTO convertToDTO(Task task) {
        TaskDTO dto = new TaskDTO();
        dto.setId(task.getId());
        dto.setTitle(task.getTitle());
        dto.setDescription(task.getDescription());
        dto.setStatus(task.getStatus().name());
        return dto;
    }
}
