package com.example.baitap2.service;

import com.example.baitap2.model.Comment;
import com.example.baitap2.repository.ICommentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@Service
@Transactional
public class CommentService implements ICommentService {

    @Autowired
    private ICommentRepository repo;

    @Override
    public void save(Comment c) {
        repo.save(c);
    }

    @Override
    public Page<Comment> today(int page, int size) {
        return repo.findByDate(
                LocalDate.now(),
                PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "id"))
        );
    }

    @Override
    public long countToday() {
        return repo.countByDate(LocalDate.now());
    }

    @Override
    public void like(Long id) {
        repo.findById(id).ifPresent(c -> {
            c.setLikes(c.getLikes() + 1);
            repo.save(c);
        });
    }
}
