package com.ayush.mongodbdemo.entity;

import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "movies")
@Getter
@Setter
public class Movie {
    @Id
    private ObjectId id;
    @NonNull
    private String title;


}
