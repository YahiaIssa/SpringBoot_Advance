package com.example.SpringBootKotlin_Advance3.repository;

import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document("todos")
public record Todo(
        String title,
        String description,
        String createdAt,
        boolean isDone,
       @Id ObjectId id
) {



}
