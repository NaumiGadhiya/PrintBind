package com.printbind.controller;

import com.printbind.model.AppRating;
import com.printbind.model.response.AppRatingResponse;
import com.printbind.model.response.GlobalResponse;
import com.printbind.payload.AppRatingPayload;
import com.printbind.service.AppRatingService;
import com.printbind.util.GlobalConstant;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/rating")
public class AppRatingController extends BaseController {

    private final AppRatingService appRatingService;

    public AppRatingController(AppRatingService appRatingService) {
        this.appRatingService = appRatingService;
    }

    /**
     * Get All product review
     */
    @GetMapping("")
    public ResponseEntity<GlobalResponse> getAll() {
        List<AppRatingResponse> savedAppRating = appRatingService.getAll();

        return ok(savedAppRating, GlobalConstant.RETRIEVE_SUCCESS_MSG);
    }

    /**
     * Create product review
     */
    @PostMapping("")
    public ResponseEntity<GlobalResponse> create(@RequestBody AppRatingPayload appRating) {
        AppRatingResponse savedAppRating = appRatingService.create(appRating);

        return ok(savedAppRating, GlobalConstant.CREATE_SUCCESS_MSG);
    }

    /**
     * Get product reviews by star rating
     */
    @GetMapping("/filter")
    public ResponseEntity<GlobalResponse> getByStar(@RequestParam Double star) {
        List<AppRatingResponse> filteredRatings = appRatingService.getRatingsByStar(star);
        return ok(filteredRatings, GlobalConstant.CREATE_SUCCESS_MSG);
    }
}
