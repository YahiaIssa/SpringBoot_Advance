package com.example.SpringBootKotlin_Advance3.controller;

import com.example.SpringBootKotlin_Advance3.repository.Todo;
import com.example.SpringBootKotlin_Advance3.repository.TodoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PagedModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/todos")
@RequiredArgsConstructor
public class TodoController {
    private final TodoRepository repository;
    @GetMapping
    PagedModel<Todo>findAllTodos(
        @RequestParam(value ="page",defaultValue ="0") int page,
        @RequestParam(value ="size",defaultValue ="20") int size
    ){
        Pageable pageable = PageRequest.of(page,size);
        Page<Todo> todos = repository.findAllByOrderByCreatedAtDesc(pageable);
        return new PagedModel<>(todos);
    }

}
