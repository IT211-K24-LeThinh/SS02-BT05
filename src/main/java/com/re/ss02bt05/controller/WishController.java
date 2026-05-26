package com.re.ss02bt05.controller;

import com.re.ss02bt05.dto.CreateWishRequest;
import com.re.ss02bt05.dto.ErrorResponse;
import com.re.ss02bt05.entity.Wish;
import com.re.ss02bt05.entity.WishStatus;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WishController {
    private static final int MAX_WISHES = 3;

    private final List<Wish> wishes = new CopyOnWriteArrayList<>(List.of(
        Wish.builder()
            .id(UUID.randomUUID())
            .userId("user_1")
            .wishText("Mong co cong viec tot")
            .status(WishStatus.GRANTED)
            .responseMessage("Than den da giup ban tim viec tot hon.")
            .createdAt(LocalDateTime.now().minusDays(1))
            .build(),
        Wish.builder()
            .id(UUID.randomUUID())
            .userId("user_2")
            .wishText("Muon nhanh giau co")
            .status(WishStatus.REJECTED)
            .errorCode("INVALID_WISH")
            .responseMessage("Dieu uoc khong hop le, than den chi co the giup ban tim viec tot hon.")
            .createdAt(LocalDateTime.now().minusHours(6))
            .build()
    ));

    @PostMapping("/wishes")
    public ResponseEntity<?> createWish(@RequestBody(required = false) CreateWishRequest request) {
        if (request == null || isBlank(request.getUserId()) || isBlank(request.getWishText())) {
            return ResponseEntity.badRequest()
                .body(new ErrorResponse("BAD_REQUEST", "user_id va wish_text la bat buoc."));
        }

        String userId = request.getUserId().trim();
        long existingCount = wishes.stream()
            .filter(wish -> userId.equals(wish.getUserId()))
            .count();
        if (existingCount >= MAX_WISHES) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                .body(new ErrorResponse("WISH_LIMIT_EXCEEDED", "Nguoi dung da het luot dieu uoc."));
        }

        if (isInvalidWish(request.getWishText())) {
            Wish rejectedWish = Wish.builder()
                .id(UUID.randomUUID())
                .userId(userId)
                .wishText(request.getWishText().trim())
                .status(WishStatus.REJECTED)
                .errorCode("INVALID_WISH")
                .responseMessage("Dieu uoc khong hop le, than den chi co the giup ban tim viec tot hon.")
                .createdAt(LocalDateTime.now())
                .build();
            wishes.add(rejectedWish);
            return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY).body(rejectedWish);
        }

        Wish grantedWish = Wish.builder()
            .id(UUID.randomUUID())
            .userId(userId)
            .wishText(request.getWishText().trim())
            .status(WishStatus.GRANTED)
            .responseMessage("Dieu uoc da duoc thuc hien.")
            .createdAt(LocalDateTime.now())
            .build();
        wishes.add(grantedWish);
        return ResponseEntity.status(HttpStatus.CREATED).body(grantedWish);
    }

    @GetMapping("/users/{userId}/wishes")
    public ResponseEntity<List<Wish>> getWishes(@PathVariable String userId) {
        List<Wish> userWishes = wishes.stream()
            .filter(wish -> userId.equals(wish.getUserId()))
            .toList();
        return ResponseEntity.ok(userWishes);
    }

    private boolean isInvalidWish(String wishText) {
        if (wishText == null) {
            return true;
        }
        String normalized = wishText.toLowerCase(Locale.ROOT);
        return normalized.contains("giau");
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}
