package re.sision2.service;

import re.sision2.model.User;

import java.util.List;

public interface IUserService {
    List<User> findAll();
    User findById(int id);
    User save(User user);
    User update(User user, int id);
    User delete(int id);
}
