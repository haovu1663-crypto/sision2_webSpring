package re.sision2.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import re.sision2.model.Task;
import re.sision2.service.TaskService;

import java.util.List;

@RestController
@RequestMapping("/api/v1/task")
@RequiredArgsConstructor
public class TaskController {
    private final TaskService taskService;
    @GetMapping()
    public ResponseEntity<?> findAll(){
        List<Task> tasks = taskService.findAll();
        if(tasks == null){
            return ResponseEntity.notFound().build();
        }
        return new ResponseEntity<>(tasks, HttpStatus.OK);
    }
    @GetMapping("/{id}")
    public ResponseEntity<?> findById(@PathVariable int id){
        Task task = taskService.findById(id);
        if(task == null){
            return ResponseEntity.notFound().build();
        }
        return new ResponseEntity<>(task, HttpStatus.OK);
    }
    @PostMapping()
    public ResponseEntity<?> save(@RequestBody Task task){
        taskService.save(task);
        return new ResponseEntity<>(task, HttpStatus.CREATED);
    }
    @PutMapping("/{id}")
    public ResponseEntity<?> update(@RequestBody Task task, @PathVariable int id){
        Task task1 = taskService.findById(id);
        if(task1 == null){
            return ResponseEntity.notFound().build();
        }
        return new ResponseEntity<>(taskService.update(task,id), HttpStatus.OK);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable int id){
        Task task = taskService.findById(id);
        if(task == null){
            return ResponseEntity.notFound().build();
        }
        return new ResponseEntity<>(taskService.delete(id), HttpStatus.OK);
    }

}
