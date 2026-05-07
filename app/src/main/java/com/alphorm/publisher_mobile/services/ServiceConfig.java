package com.alphorm.publisher_mobile.services;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.text.SimpleDateFormat;
import java.util.Date;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class ServiceConfig {
    static Gson gson = new GsonBuilder()
            .setDateFormat("yyyy-MM-dd'T'HH:mm:ss") // si tu veux gérer les dates ISO
            .create();
    public static Retrofit retrofit= new Retrofit.Builder()
            .baseUrl("http://10.0.2.2:8081/")
            .addConverterFactory(GsonConverterFactory.create(gson))
            .build();
    public static IEventService api = retrofit.create(IEventService.class);
    public static String formaterDate(long date){
        return new SimpleDateFormat("dd/MM/yyyy hh:mm:ss") .format(new Date(date));
    }
}
