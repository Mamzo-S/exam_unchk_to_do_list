package sn.unchk.examUNCK.Service;

import sn.unchk.examUNCK.dto.TaskDTO;

import java.util.List;

public interface TaskService {
    List<TaskDTO> getAllTasks();
    void createTask(TaskDTO taskDTO);
    void deleteTask(Long id);
    void markAsCompleted(Long id);
    TaskDTO getTaskById(Long id);
    void updateTask(TaskDTO taskDTO);
}
