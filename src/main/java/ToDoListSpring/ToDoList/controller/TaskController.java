package ToDoListSpring.ToDoList.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import ToDoListSpring.ToDoList.model.Task;
import ToDoListSpring.ToDoList.service.TaskService;

@RestController // Turn this class into a REST controller to build endpoints
@RequestMapping("api/tasks")
public class TaskController {

    private final TaskService taskService;

    @Autowired
    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @GetMapping // Reponse on endpoint /api/tasks
    public List<Task> listAllTasks() {
        return this.taskService.listAll();
    }

    @GetMapping("/{Id}") // Reponse on endpoint api/tasks/1 , 2 , 3 etc.
    public Task findTaskById(@PathVariable Long Id) {
        // @pathvariable gets the value in the URL
        return this.taskService.findByIDTask(Id);
    }

    @PostMapping() // Reponse a post on /api/tasks
    public Task creteTask(@RequestBody Task task) {
        // @requestbody converts a json on a Task object
        return this.taskService.createTask(task);
    }

    @PutMapping("/{id}")
    public Task updateTask(@PathVariable Long id, @RequestBody Task task) {
        return this.taskService.updateTask(id, task);
    }

    @DeleteMapping("/{Id}")
    public void deleteTask(@PathVariable Long Id) {
        taskService.deleteTask(Id);
    }

}
