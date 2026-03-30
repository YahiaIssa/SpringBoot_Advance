package com.example.SpringBootKotlin_Advance3.repository;

import org.bson.types.ObjectId;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface TodoRepository extends MongoRepository<Todo, ObjectId> {
    Page<Todo> findAllByOrderByCreatedAtDesc(Pageable pageable);

}
