package com.kubeTutorial;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/feedback")
public class FeedbackController {

    private static final String FEEDBACK_QUEUE = "feedback_queue";

    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    @PostMapping
    public String enterFeedback(@RequestBody Feedback feedback){
        redisTemplate.opsForList().leftPush(FEEDBACK_QUEUE, feedback);
        return "Feedback received and queued!";
    }
}
