package com.printbind.service;

import com.printbind.model.AppRating;

import java.util.List;

public interface AppRatingService {
    
    AppRating create(AppRating appRating);

    List<AppRating> getAll();

    List<AppRating> getRatingsByStar(Double star);
}
