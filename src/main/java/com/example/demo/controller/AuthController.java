package com.example.demo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class AuthController {

    @PostMapping("/custom-login")
    public ResponseEntity<Map<String, String>> customLogin(
            @RequestParam String username,
            @RequestParam String password) {

        Map<String, String> response = new HashMap<>();

        // 这里可以添加自定义的认证逻辑
        if ("test".equals(username) && "123456".equals(password)) {
            response.put("status", "success");
            response.put("message", "登录成功");
            return ResponseEntity.ok(response);
        } else {
            response.put("status", "error");
            response.put("message", "用户名或密码错误");
            return ResponseEntity.badRequest().body(response);
        }
    }
}
