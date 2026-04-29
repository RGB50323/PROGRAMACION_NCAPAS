package com.pnc.gamestore.services;

import com.pnc.gamestore.domain.model.Reviews;
import com.pnc.gamestore.repositories.ReviewsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class ReviewsService {

    @Autowired
    private ReviewsRepository reviewsRepository;

    public List<Reviews> getAllReviews(){
        return reviewsRepository.findAll();
    }

    public Optional<Reviews> getReviewById(UUID id){
        return reviewsRepository.findById(id);
    }

    public Reviews createReview(Reviews reviews){

        if (reviewsRepository.existsReviewsByUserAndGame(reviews.getUser(), reviews.getGame())) {
            throw new IllegalArgumentException();
        }

        return reviewsRepository.save(reviews);
    }

    public Reviews updateReview(Reviews reviews){
        return reviewsRepository.save(reviews);
    }

    public void deleteAllReviews(){
        reviewsRepository.deleteAll();
    }

    @Transactional
    public void deleteReviewsByUser(String user){
        reviewsRepository.deleteReviewsByUser(user);
    }
}