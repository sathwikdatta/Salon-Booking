package com.datta.controller;

import com.datta.modal.Review;
import com.datta.payload.dto.ApiResponse;
import com.datta.payload.dto.ReviewRequest;
import com.datta.payload.dto.SalonDTO;
import com.datta.payload.dto.UserDTO;
import com.datta.repository.ReviewRepository;
import com.datta.service.ReviewService;
import com.datta.service.client.SalonFeignClient;
import com.datta.service.client.UserFeignClient;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reviews")
@RequiredArgsConstructor
public class ReviewController {

    private final ReviewService reviewService;
    private final UserFeignClient userFeignClient;
    private final SalonFeignClient salonFeignClient;


    @PostMapping("/salon/{salonId}")
    public ResponseEntity<Review> createReview(
            @PathVariable Long salonId,
            @RequestBody ReviewRequest req,
            @RequestHeader("Authorization")  String jwt) throws Exception {

        UserDTO user = userFeignClient.getUserProfile(jwt).getBody();
        SalonDTO salon = salonFeignClient.getSalonById(salonId).getBody();

        Review review = reviewService.createReview(req, user, salon);
        return ResponseEntity.ok(review);
    }

    @GetMapping("/salon/{salonId}")
    public ResponseEntity<List<Review>> createReview(
            @PathVariable Long salonId,
            @RequestHeader("Authorization")  String jwt) throws Exception {

        //UserDTO user = userFeignClient.getUserProfile(jwt).getBody();
        SalonDTO salon = salonFeignClient.getSalonById(salonId).getBody();

        List<Review> review = reviewService.getReviewsBySalonId(salon.getId());

        return ResponseEntity.ok(review);
    }

    @PutMapping("/{reviewId}")
    public ResponseEntity<Review> updateReview(
            @PathVariable Long reviewId,
            @RequestBody ReviewRequest req,
            @RequestHeader("Authorization")  String jwt) throws Exception {

        UserDTO user = userFeignClient.getUserProfile(jwt).getBody();

        Review review = reviewService.updateReview(
                req,
                reviewId,
                user.getId());

        return ResponseEntity.ok(review);
    }

    @DeleteMapping("/{reviewId}")
    public ResponseEntity<ApiResponse> deleteReview(
            @PathVariable Long reviewId,
            @RequestHeader("Authorization")  String jwt) throws Exception {

        UserDTO user = userFeignClient.getUserProfile(jwt).getBody();

        reviewService.deleteReviewById(
                reviewId,
                user.getId());

        ApiResponse apiResponse = new ApiResponse();
        apiResponse.setMessage("Review has been deleted");

        return ResponseEntity.ok(apiResponse);
    }
}
