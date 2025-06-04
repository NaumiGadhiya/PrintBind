package com.printbind.service;

import com.printbind.model.response.AppRatingResponse;
import com.printbind.payload.AppRatingPayload;

import java.util.List;

public interface AppRatingService {

    AppRatingResponse create(AppRatingPayload payload);
    List<AppRatingResponse> getAll();
    List<AppRatingResponse> getRatingsByStar(Double star);

}
