package com.pnc.gamestore.controllers;

import com.pnc.gamestore.domain.model.Reviews;
import com.pnc.gamestore.services.ReviewsService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/reviews")
public class ReviewsController {

    @Autowired
    private ReviewsService reviewsService;

    @GetMapping
    public ResponseEntity<List<Reviews>> getAll(){
        return ResponseEntity.ok(reviewsService.getAllReviews());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Reviews> getById(@PathVariable UUID id){
        return ResponseEntity.ok(reviewsService.getReviewById(id).orElse(null));
    }

    @PostMapping
    public ResponseEntity<Reviews> createReviews(@Valid @RequestBody Reviews reviews){
        return ResponseEntity.ok(reviewsService.createReview(reviews));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Reviews> updateReview(@PathVariable UUID id ,@RequestBody Reviews reviews){
        reviews.setId(id);
        return ResponseEntity.ok(reviewsService.updateReview(reviews));
    }

    @DeleteMapping
    public ResponseEntity<Void> deleteAll(){
        reviewsService.deleteAllReviews();
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/user/{user}")
    public ResponseEntity<Void> deleteByUser(@PathVariable String user){
        reviewsService.deleteReviewsByUser(user);
        return ResponseEntity.noContent().build();
    }

}
