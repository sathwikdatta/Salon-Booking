package com.datta.service;

import com.datta.modal.Review;
import com.datta.payload.dto.ReviewRequest;
import com.datta.payload.dto.SalonDTO;
import com.datta.payload.dto.UserDTO;

import java.util.List;

public interface ReviewService {

    Review createReview(ReviewRequest req,
                        UserDTO user,
                        SalonDTO salon);

    List<Review> getReviewsBySalonId(Long salonId);

    Review updateReview(ReviewRequest req, Long reviewId, Long userId) throws Exception;

    void deleteReviewById(Long reviewId, Long userId) throws Exception;

}
