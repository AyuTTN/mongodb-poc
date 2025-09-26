package com.ayush.mongodbdemo.repo;

import com.ayush.mongodbdemo.entity.Movie;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface MovieRepo extends MongoRepository<Movie, ObjectId> {
}
