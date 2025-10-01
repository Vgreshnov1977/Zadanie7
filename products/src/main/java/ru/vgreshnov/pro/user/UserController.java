package ru.vgreshnov.pro.user;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {
    @Autowired
    private UserService userService;

    @PostMapping
    public void create(@RequestParam("name") String name) {
        userService.create(name);
    }

    @DeleteMapping
    public void delete(@RequestParam("name") String name) {
        userService.delete(name);
    }

    @DeleteMapping("/deleteAll")
    public void deleteAll() {
        userService.deleteAll();
    }

    @PatchMapping
    public void update(@RequestParam("oldName") String oldName,@RequestParam("name") String name) {
        userService.update(oldName, name);
    }

    @GetMapping
    public User find(@RequestParam("name") String name) {
        return userService.find(name);
    }

    @GetMapping("/findAll")
    public List<User> findAll() {
        return userService.findAll();
    }
}
