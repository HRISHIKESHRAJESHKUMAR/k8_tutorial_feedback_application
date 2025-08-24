package com.kubeTutorial;

import lombok.Data;

@Data
public class Feedback {
    private String name;
    private String email;
    private int rating;
    private String comment;
}
