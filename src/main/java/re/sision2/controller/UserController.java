package re.sision2.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import re.sision2.model.User;
import re.sision2.service.UserService;

import java.util.List;

@RestController
@RequestMapping("/api/v1/user")
@RequiredArgsConstructor // tự tạo constructor cho các trường đc đánh dấu final
public class UserController {
    private final UserService userService;
    @GetMapping
    public ResponseEntity<?> getAllStudents(){
        List<User> users = userService.findAll() ;
        if(users.isEmpty()){
            return ResponseEntity.notFound().build();
        }
        return new ResponseEntity<>(users, HttpStatus.OK);
    }
    @GetMapping("/{id}")
    public ResponseEntity<?> getStudentsbyid(@PathVariable int id){
         User users = userService.findById(id) ;
        if(users == null){
            return ResponseEntity.notFound().build(); // 404 ko tìm thấy
        }
        return new ResponseEntity<>(users, HttpStatus.OK);
    }
    @PostMapping()
    public ResponseEntity<?> addStudent(@RequestBody User user){
        userService.save(user);
        return new ResponseEntity<>(user, HttpStatus.CREATED);// 201 thêm thành công
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateStudent(@RequestBody User user,@PathVariable int id){
        User users = userService.findById(id) ;
        if(users == null){
            return ResponseEntity.notFound().build(); // 404 ko tìm thấy
        }
        return new ResponseEntity<>(userService.update(user,id), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteStudent(@PathVariable int id){
        User users = userService.findById(id) ;
        if(users == null){
            return ResponseEntity.notFound().build();
        }
        return new ResponseEntity<>(userService.delete(id), HttpStatus.OK);
    }


}
