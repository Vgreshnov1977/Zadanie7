package ru.vgreshnov.pro.user;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
//import pro.errors.ErrorUser;
import ru.vgreshnov.pro.errors.ErrorUser;

import java.util.List;

@Service
public class UserService {
    @Autowired
    private UserDao userDao;

    public void create(String name) {
        if (userDao.findByUsername(name) == null) {
            userDao.save(new User(name));
        } else {
            throw new ErrorUser("Error: Not unique name " + name);
        }
    }

    public void delete(String name) {
        User user = userDao.findByUsername(name);
        userDao.delete(user);
    }

    public void deleteAll() {
        userDao.deleteAll();
    }

    public void update(String oldName, String name) {
        User oldUser = userDao.findByUsername(oldName);
        User user = userDao.findByUsername(name);
        if (oldUser != null && user == null) {
            oldUser.setUsername(name);
            userDao.save(oldUser);
        } else {
            throw new ErrorUser("Error: Not find/unique name " + oldName + "/" + name);
        }
    }

    public User find(String name) {
        return userDao.findByUsername(name);
    }

    public List<User> findAll() {
        return userDao.findAll();
    }

}


