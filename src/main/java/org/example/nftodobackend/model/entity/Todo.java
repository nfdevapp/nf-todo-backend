package org.example.nftodobackend.model.entity;

import org.example.nftodobackend.utils.enums.TodoStatus;

public record Todo(String id,
                   String description,
                   TodoStatus status) {
}
