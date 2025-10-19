package com.example.authorizationservice.controller;

import com.example.authorizationservice.dto.RedisRequest;
import com.example.authorizationservice.service.redis.RedisTestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/redis")
public class RedisController {

    @Autowired
    private RedisTestService redisTestService;

    @PostMapping("/set")
    public String setKey(@RequestParam String key, @RequestParam String value) {
        redisTestService.save(key, value);
        return "Saved!";
    }

    @GetMapping("/get")
    public ResponseEntity<String> getKey(@RequestParam String key) {
        return redisTestService.get(key);
    }

    @PostMapping("/save")
    public ResponseEntity<String> saveWithTTL(@RequestBody RedisRequest request) {
        redisTestService.saveWithTTL(request.getKey(), request.getValue(), request.getTtl());
        return ResponseEntity.ok("Key saved successfully!");

    }


    @GetMapping("/test")
    public String test() {
        return "Done";
    }
}
