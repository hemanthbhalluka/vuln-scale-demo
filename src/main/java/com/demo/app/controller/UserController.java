package com.demo.app.controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.jdbc.core.JdbcTemplate;
import java.util.List;
import java.util.Map;
@RestController @RequestMapping("/api/users")
public class UserController {
    private final JdbcTemplate db;
    public UserController(JdbcTemplate db) { this.db = db; }
    @GetMapping("/find")
    public List<Map<String, Object>> findUser(@RequestParam String name) {
        return db.queryForList("SELECT * FROM users WHERE username = '" + name + "'");
    }
}