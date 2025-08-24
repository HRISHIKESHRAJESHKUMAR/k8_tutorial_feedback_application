package com.kubeTutorial;

import org.springframework.data.jpa.repository.JpaRepository;

public interface FeebackRepository extends JpaRepository<FeedbackEntity, Long> {
    FeedbackEntity findByName(String name);
}
