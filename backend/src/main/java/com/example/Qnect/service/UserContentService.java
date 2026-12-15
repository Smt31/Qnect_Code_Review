package com.example.Qnect.service;

import com.example.Qnect.models.Post;
import com.example.Qnect.repository.PostRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserContentService {

    @Autowired
    private PostRepository postRepository;

    public List<Post> getUserPosts(String userId) {
        // Intentional defect: Missing null check for userId
        return postRepository.findByUserId(userId);
    }
}
