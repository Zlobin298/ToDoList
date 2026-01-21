package com.Task1.service.impl;

import com.Task1.model.Authorization;
import com.Task1.repository.ToDoListRepository;
import com.Task1.service.IToDoList;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ToDoListService implements IToDoList {
    private final ToDoListRepository REPOSITORY;

    @Override
    public void saveUser(Authorization authorization) {
        if (authorization.getPassword().length() < 5) {
            throw new IllegalArgumentException("Длина пароля не должна быть меньше 5 символов");
        }

        REPOSITORY.save(authorization);
    }
}
