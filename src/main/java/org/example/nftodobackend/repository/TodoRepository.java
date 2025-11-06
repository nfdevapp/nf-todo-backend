package org.example.nftodobackend.repository;

import org.example.nftodobackend.model.entity.Todo;
import org.springframework.stereotype.Repository;
import org.springframework.data.mongodb.repository.MongoRepository;

@Repository
public interface TodoRepository extends MongoRepository<Todo, String> {
}
