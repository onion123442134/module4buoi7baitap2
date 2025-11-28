package com.example.baitap2.service;

import com.example.baitap2.model.Comment;
import org.springframework.data.domain.Page;

public interface ICommentService {
    void save(Comment c);
    Page<Comment> today(int page, int size);

    long countToday();

    void like(Long id);
}
