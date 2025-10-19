package com.example.authorizationservice.service.redis;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
public class RedisTestService {

    @Autowired
    private StringRedisTemplate redisTemplate;

    public void save(String key, String value) {
        redisTemplate.opsForValue().set(key, value);
    }

    public ResponseEntity<String> get(String key) {


        String value = redisTemplate.opsForValue().get(key);
        if (value == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Key expired or does not exist");
        }
        return ResponseEntity.ok(value);
//        return redisTemplate.opsForValue().get(key);
    }

    public void saveWithTTL(String key, String value, long timeoutInSeconds) {
        redisTemplate.opsForValue().set(key, value, timeoutInSeconds, TimeUnit.SECONDS);
    }



}
