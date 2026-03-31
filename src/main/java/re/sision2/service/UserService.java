package re.sision2.service;

import org.springframework.stereotype.Service;
import re.sision2.model.User;
import re.sision2.repositories.UserRepositories;

import java.util.List;
@Service
public class UserService implements IUserService {
    private final UserRepositories userRepositories;

    public UserService(UserRepositories userRepositories) {
        this.userRepositories = userRepositories;
    }

    // ✅ Không khai báo List<User> users ở đây nữa

    @Override
    public List<User> findAll() {
        return userRepositories.getAllUsers();
    }

    @Override
    public User findById(int id) {
        // ✅ Gọi qua repository, không dùng field users
        return userRepositories.getAllUsers()
                .stream()
                .filter(x -> x.getId() == id)
                .findFirst()
                .orElse(null);
    }

    @Override
    public User save(User user) {
        return userRepositories.addUser(user);
    }

    @Override
    public User update(User user, int id) {
        User u = findById(id);
        if (u != null) {
            return userRepositories.updateUser(user, u);
        }
        return null;
    }

    @Override
    public User delete(int id) {
        User u = findById(id);
        if (u != null) {
            return userRepositories.deleteUser(u);
        }
        return null;
    }
}