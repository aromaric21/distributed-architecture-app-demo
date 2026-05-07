package com.alphorm.publisher_mobile.services;

import com.alphorm.publisher_mobile.models.Commentaire;
import com.alphorm.publisher_mobile.models.Event;
import com.alphorm.publisher_mobile.models.Vue;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;

public interface IEventService {

    @GET("/apis/events")
    Call<List<Event>> listEvents();
    @POST("/apis/vues")
    Call<Long> enregistrerVue(@Body Vue vue);
    @POST("/apis/comments")
    Call<Commentaire> enregistrerCommentaire(@Body  Commentaire commentaire);
}
