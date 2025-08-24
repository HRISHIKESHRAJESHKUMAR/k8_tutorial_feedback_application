package com.kubeTutorial;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class WorkerService {
    private static final String FEEDBACK_QUEUE = "feedback_queue";

    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    @Autowired
    private FeebackRepository feedbackRepository;

    private final ObjectMapper mapper = new ObjectMapper();

    @Scheduled(fixedRate = 60*5000)
    public void processQueue() {
        System.out.println("Test started");
        List<Feedback> feedbacks = new ArrayList<>();
        Object data;
        while ((data = redisTemplate.opsForList().rightPop(FEEDBACK_QUEUE)) != null) {
            Feedback feedback = mapper.convertValue(data, Feedback.class);
            feedbacks.add(feedback);
        }
        for (Feedback feedback : feedbacks) {
            FeedbackEntity feedbackEntity =
                    feedbackRepository.findByName(feedback.getName());
            if (feedbackEntity == null) {
                feedbackEntity = new FeedbackEntity();
                feedbackEntity.setName(feedback.getName());
                feedbackEntity.setEmail(feedback.getEmail());
                feedbackEntity.setAvgRating((float) feedback.getRating());
                feedbackEntity.setCountOfReviews((long) 1);
                feedbackEntity.setReviews(List.of(feedback.getComment()));
            }else {
                Float newAvg = (feedbackEntity.getAvgRating() * feedbackEntity.getCountOfReviews() + feedback.getRating())/(feedbackEntity.getCountOfReviews()+1);
                feedbackEntity.setCountOfReviews(feedbackEntity.getCountOfReviews() + 1);
                feedbackEntity.setAvgRating(newAvg);
                feedbackEntity.setEmail(feedback.getEmail());
                List<String> reviews = feedbackEntity.getReviews();
                reviews.add(feedback.getComment());
                feedbackEntity.setReviews(reviews);
            }
            feedbackRepository.save(feedbackEntity);
        }
        System.out.println(feedbacks.toString());
        System.out.println("Test completed");
    }
}
