package re.sision2.repositories;

import org.springframework.stereotype.Repository;
import re.sision2.model.Task;

import java.util.ArrayList;
import java.util.List;

@Repository
public class TaskRepositiories {
    private List<Task> tasks;

    public TaskRepositiories() {
        tasks = new ArrayList<Task>();
        tasks.add(new Task(1, "Thiết kế UI", "Thiết kế giao diện cho trang chủ", "High", "Ngọc"));
        tasks.add(new Task(2, "Viết API", "Xây dựng API cho module đăng nhập", "Medium", "Hảo"));
        tasks.add(new Task(3, "Kiểm thử", "Test chức năng giỏ hàng", "High", "Lan"));
        tasks.add(new Task(4, "Triển khai", "Deploy ứng dụng lên server", "Low", "Minh"));
        tasks.add(new Task(5, "Viết tài liệu", "Hoàn thiện tài liệu hướng dẫn sử dụng", "Medium", "Tuấn"));
    }
    public List<Task> getAllTasks() {
        return tasks;
    }
   public Task addTask(Task task) {
        tasks.add(task);
        return task;
   }
   public Task updateTask(Task task , Task newTask) {
        tasks.set(tasks.indexOf(task), newTask);
        return task;
   }
   public Task deleteTask(Task task) {
        tasks.remove(task);
        return task;
   }
}
