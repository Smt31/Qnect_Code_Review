package com.example.Qnect.controller;

import com.example.Qnect.models.Post;
import com.example.Qnect.service.UserContentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class UserContentController {

    @Autowired
    private UserContentService userContentService;

    @GetMapping("/api/user-content")
    public ResponseEntity<List<Post>> getUserContent(@RequestParam String userId) {
        List<Post> posts = userContentService.getUserPosts(userId);
        return ResponseEntity.ok(posts);
    }
}
