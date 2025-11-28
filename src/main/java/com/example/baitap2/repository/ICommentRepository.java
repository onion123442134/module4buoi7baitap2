package com.example.baitap2.repository;

import com.example.baitap2.model.Comment;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

public interface ICommentRepository extends JpaRepository<Comment, Long> {

    Page<Comment> findByDate(LocalDate date, Pageable pageable);

    long countByDate(LocalDate date);

    @Query("SELECT COUNT(c) FROM Comment c WHERE c.date = CURRENT_DATE")
    long countTodayComments();

    @Modifying
    @Transactional
    @Query("UPDATE Comment c SET c.likes = c.likes + 1 WHERE c.id = :id")
    void like(Long id);
}
