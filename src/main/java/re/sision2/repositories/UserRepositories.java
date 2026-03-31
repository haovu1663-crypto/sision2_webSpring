package re.sision2.repositories;

import org.springframework.stereotype.Repository;
import re.sision2.model.User;

import java.util.ArrayList;
import java.util.List;
@Repository
public class UserRepositories {
    public  List<User> users ;
    public List<User> getAllUsers()
    {
        return users;
    }
    public User addUser(User user)
    {
        users.add(user);
        return user;
    }
    public User updateUser(User user,User s){
        users.set(users.indexOf(s),user);
        return user;
    }
    public User deleteUser(User user)
    {
        users.remove(user);
        return user;
    }
    public UserRepositories() {
        users = new ArrayList<>();
        users.add(new User(1, "alice", "alice@example.com", "admin"));
        users.add(new User(2, "bob", "bob@example.com", "user"));
        users.add(new User(3, "charlie", "charlie@example.com", "moderator"));
    }
}
