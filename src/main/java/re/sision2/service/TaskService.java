package re.sision2.service;

import org.springframework.stereotype.Service;
import re.sision2.model.Task;
import re.sision2.repositories.TaskRepositiories;

import java.util.List;
@Service
public class TaskService implements IStakService{
    private TaskRepositiories taskRepositiories;

    public TaskService(TaskRepositiories taskRepositiories) {
        this.taskRepositiories = taskRepositiories;
    }

    @Override
    public List<Task> findAll() {

        return taskRepositiories.getAllTasks();
    }

    @Override
    public Task findById(int id) {
        return taskRepositiories.getAllTasks().stream().filter(task -> task.getId() == id).findFirst().orElse(null);
    }

    @Override
    public Task save(Task task) {
        return taskRepositiories.addTask(task);
    }

    @Override
    public Task update(Task task, int id) {
        Task ol = findById(id);
        if(ol != null){
            return taskRepositiories.updateTask(ol, task);
        }
      return  null;
    }


    @Override
    public Task delete(int id) {
        Task ol = findById(id);
        if(ol != null){
            return taskRepositiories.deleteTask(ol);
        }
        return null;
    }
}
