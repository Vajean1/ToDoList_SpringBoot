package ToDoListSpring.ToDoList.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import ToDoListSpring.ToDoList.model.Task;

//Here is where the JPA make magic!
@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
    // With this the JPA create heself methods like save, findById(), findAll(),
    // deleteById
}
