package com.skillsprint.controller.marketplace;

import com.skillsprint.common.ApiResponse;
import com.skillsprint.dto.request.marketplace.UpsertMarketplaceReviewRequest;
import com.skillsprint.dto.response.marketplace.MarketplaceReviewResponse;
import com.skillsprint.service.marketplace.MarketplaceReviewService;
import jakarta.validation.Valid;
import java.util.List;
import java.util.UUID;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/marketplace/items")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class MarketplaceReviewController {

    MarketplaceReviewService marketplaceReviewService;

    @GetMapping("/{itemId}/reviews")
    public ResponseEntity<ApiResponse<List<MarketplaceReviewResponse>>> get(
            @AuthenticationPrincipal Jwt jwt,
            @PathVariable UUID itemId
    ) {
        return ResponseEntity.ok(ApiResponse.success(
                marketplaceReviewService.getReviews(jwt.getSubject(), itemId)
        ));
    }

    @PostMapping("/{itemId}/review")
    public ResponseEntity<ApiResponse<MarketplaceReviewResponse>> upsert(
            @AuthenticationPrincipal Jwt jwt,
            @PathVariable UUID itemId,
            @Valid @RequestBody UpsertMarketplaceReviewRequest request
    ) {
        return ResponseEntity.ok(ApiResponse.success(
                "Đánh giá Quiz Pack thành công",
                marketplaceReviewService.upsert(jwt.getSubject(), itemId, request)
        ));
    }
}
