package com.codingshuttle.assignments.repository;

import com.codingshuttle.assignments.entity.Book;
import com.codingshuttle.assignments.projections.BookProjection;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface BookRepository extends JpaRepository<Book,Long> {

    Optional<Book> findByTitle(String title);

    Optional<Book> findByTitleContaining(String title);

    Page<Book> findByCreatedAtAfter(LocalDate afterDate, Pageable pageable);

    @Query(" select b.id as id,b.title as title,b.price as price,b.createdAt as date,a.name as authorName from Book b join b.author a where a.id=:authorId")
    Page<BookProjection> findBooksByAuthorId(@Param("authorId") Long id, Pageable pageable);

}
