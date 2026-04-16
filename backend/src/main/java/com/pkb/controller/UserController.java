package com.pkb.controller;

import com.pkb.common.Result;
import com.pkb.entity.User;
import com.pkb.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
@CrossOrigin
public class UserController {
    
    @Autowired
    private UserService userService;
    
    @GetMapping
    public Result<List<User>> list() {
        List<User> users = userService.findAll();
        users.forEach(u -> u.setPassword(null));
        return Result.success(users);
    }
    
    @GetMapping("/{id}")
    public Result<User> getById(@PathVariable Long id) {
        User user = userService.findById(id);
        if (user != null) {
            user.setPassword(null);
        }
        return Result.success(user);
    }
    
    @PostMapping
    public Result<String> save(@RequestBody User user) {
        boolean success = userService.save(user);
        return success ? Result.success("保存成功") : Result.error("保存失败");
    }
    
    @PutMapping("/{id}")
    public Result<String> update(@PathVariable Long id, @RequestBody User user) {
        user.setId(id);
        boolean success = userService.update(user);
        return success ? Result.success("更新成功") : Result.error("更新失败");
    }
    
    @DeleteMapping("/{id}")
    public Result<String> delete(@PathVariable Long id) {
        boolean success = userService.deleteById(id);
        return success ? Result.success("删除成功") : Result.error("删除失败");
    }
    
    @PutMapping("/{id}/password")
    public Result<String> updatePassword(@PathVariable Long id, @RequestBody Map<String, String> params) {
        String password = params.get("password");
        boolean success = userService.updatePassword(id, password);
        return success ? Result.success("密码修改成功") : Result.error("密码修改失败");
    }
}
