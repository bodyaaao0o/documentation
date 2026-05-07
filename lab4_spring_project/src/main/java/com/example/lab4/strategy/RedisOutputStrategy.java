package com.example.lab4.strategy;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import redis.clients.jedis.Jedis;

@Component("redis")
public class RedisOutputStrategy implements OutputStrategy {

    private final Jedis jedis;
    private final String key;

    public RedisOutputStrategy(
            @Value("${redis.host:localhost}") String host,
            @Value("${redis.port:6379}") int port,
            @Value("${redis.key:lab-list}") String key
    ) {
        this.jedis = new Jedis(host, port);
        this.key = key;
    }

    @Override
    public void output(String data) {
        jedis.lpush(key, data);
    }
}
