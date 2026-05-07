package com.alphorm.publisher_mobile;

import android.os.Bundle;
import android.util.Log;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;

import com.alphorm.publisher_mobile.models.Event;
import com.alphorm.publisher_mobile.services.IEventService;
import com.alphorm.publisher_mobile.services.ServiceConfig;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {

    private IEventService eventService;
    List<Event>  events = new ArrayList<>();
    private EventAdapter eventAdapter;
    private RecyclerView recyclerView;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        recyclerView=findViewById(R.id.eventRecyclerView);
        eventService= ServiceConfig.api;
        eventService.listEvents().enqueue(new Callback<List<Event>>() {
            @Override
            public void onResponse(Call<List<Event>> call, Response<List<Event>> response) {
                events=response.body();
                eventAdapter=new EventAdapter(events, MainActivity.this);
                recyclerView.setAdapter(eventAdapter);
                events.forEach(event -> {
                    Log.d("EVENT ID"+ event.getIdEvent(),
                            "TITRE "+ event.getTitre());
                });
            }

            @Override
            public void onFailure(Call<List<Event>> call, Throwable t) {
                Log.e("ERROR", t.getMessage());
            }
        });
    }
}