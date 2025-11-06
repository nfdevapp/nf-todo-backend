package org.example.nftodobackend.model.dto;

import org.example.nftodobackend.utils.enums.TodoStatus;

public record UpdateTodo(
        String description,
        TodoStatus status
) {
}
