package com.kubeTutorial;

import jakarta.persistence.*;
import lombok.Data;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Data
@Entity
@Table(name = "feedback_entity")
public class FeedbackEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long userId;
    @Column(unique = true)
    private String name;
    private String email;
    private Float avgRating;
    private Long countOfReviews;
    private List<String> reviews;
}
