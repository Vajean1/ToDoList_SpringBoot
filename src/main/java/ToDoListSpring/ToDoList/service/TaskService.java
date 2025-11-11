package ToDoListSpring.ToDoList.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ToDoListSpring.ToDoList.model.Task;
import ToDoListSpring.ToDoList.repository.TaskRepository;

@Service // Mark as a spring bean
public class TaskService {

    private final TaskRepository taskRepository;

    @Autowired // This is the DI (Dependence incjection) direct on constructor (best pratic).
    // Spring will inject automatic the TaskRepository Object withou inicialize it
    // with new Object().
    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    // Find all method with findAll JPA
    public List<Task> listAll() {
        return this.taskRepository.findAll();
    }

    public Task createTask(Task task) {
        return this.taskRepository.save(task);
    }

    public Task findByIDTask(Long Id) {
        // This orElseThrow is to throw a exception if not find a Task with that ID, but
        // it is used because findById() dont return a Task object, return a
        // Optional<Task>.
        return this.taskRepository.findById(Id)
                .orElseThrow(() -> new RuntimeException("Task " + Id + " not found"));
    }

    public Task updateTask(Long Id, Task taskDetails) {

        Task taskToUpdate = this.taskRepository.findById(Id).orElseThrow(() -> new RuntimeException("Task not found"));

        taskToUpdate.setTitle(taskDetails.getTitle());
        taskToUpdate.setDescription(taskDetails.getDescription());
        taskToUpdate.setDone(taskDetails.isDone());

        // JPA updates auto
        return this.taskRepository.save(taskToUpdate);

    }

    public void deleteTask(Long Id) {

        Task taskToDelete = this.findByIDTask(Id);
        taskRepository.delete(taskToDelete);
    }
}
