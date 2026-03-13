package sn.unchk.examUNCK.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import sn.unchk.examUNCK.Model.Task;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
}
