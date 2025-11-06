package org.example.nftodobackend.model.dto;

import org.example.nftodobackend.utils.enums.TodoStatus;

public record NewTodo(
        String description,
        TodoStatus status
) {
}