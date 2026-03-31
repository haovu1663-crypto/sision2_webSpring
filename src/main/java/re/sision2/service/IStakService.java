package re.sision2.service;

import re.sision2.model.Task;

import java.util.List;

public interface IStakService {
    List<Task> findAll();
    Task findById(int id);
    Task save(Task task);
    Task update(Task task,int id);
    Task delete(int id);

}
