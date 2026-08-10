package com.codingshuttle.assignments.repository;

import com.codingshuttle.assignments.entity.Author;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AuthorRepository extends JpaRepository<Author,Long> {


    Optional<Author> findByNameContaining(String authorName);



}
