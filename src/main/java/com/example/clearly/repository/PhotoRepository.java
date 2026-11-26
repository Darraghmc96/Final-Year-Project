package com.example.clearly.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.clearly.model.Photo;
import com.example.clearly.model.User;

public interface PhotoRepository {

	
    // finds the photo only if its log belongs to this user
    @Query("select p from Photo p where p.id = :id and p.dailyLog.user = :user")
    Optional<Photo> findByIdAndOwner(@Param("id") Long id, @Param("user") User user);
}
