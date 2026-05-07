package com.alphorm.publisher_mobile;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.recyclerview.widget.RecyclerView;
import com.alphorm.publisher_mobile.databinding.ActivityEventDetailBinding;
import com.alphorm.publisher_mobile.models.Commentaire;
import com.alphorm.publisher_mobile.models.Event;
import com.alphorm.publisher_mobile.models.Vue;
import com.alphorm.publisher_mobile.services.IEventService;
import com.alphorm.publisher_mobile.services.ServiceConfig;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class EventDetailActivity extends AppCompatActivity {

    private AppBarConfiguration appBarConfiguration;
    private ActivityEventDetailBinding binding;
    private ImageView eventImage;
    private RecyclerView commentRecyclerView;
    private TextView eventTitle, eventMeta, eventContent, commentInput;
    private Event event;
    private IEventService eventService;
    private CommentAdapter commentAdapter;
    List<Commentaire> commentaires=new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_event_detail);
        // Reférencement des vues
        eventImage = findViewById(R.id.detailImage);
        eventTitle = findViewById(R.id.detailTitle);
        eventMeta = findViewById(R.id.detailMeta);
        eventContent = findViewById(R.id.detailContent);
        commentInput = findViewById(R.id.commentInput);
        commentRecyclerView=findViewById(R.id.commentRecycler);
        event=EventHolder.selectedEvent;
        eventService= ServiceConfig.api;
        enregistrerVue(new Vue(new Event(event.getIdEvent())));
        commentaires= (List<Commentaire>) event.getCommentaires();
        commentAdapter=new CommentAdapter(commentaires, this);
        commentRecyclerView.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this));
        commentRecyclerView.setAdapter(commentAdapter);
        afficherEvent();
    }
    public void enregistrerVue(Vue vue){
        eventService.enregistrerVue(vue).enqueue(new Callback<Long>() {
            @Override
            public void onResponse(Call<Long> call, Response<Long> response) {
                eventMeta.setText("📅 " + event.getPublieLe()+ " · 📁 " + event.getCategorie() + " · 👁️ "+response.body()+" vues");
            }
            @Override
            public void onFailure(Call<Long> call, Throwable t) {
            }
        });
    }
    private void afficherEvent() {
        eventTitle.setText(event.getTitre());
        eventContent.setText(event.getContenu());
        // ✅ Image depuis base64
        String base64 = event.getImage();
        if (base64 != null && !base64.isEmpty()) {
            try {
                byte[] decoded = Base64.decode(base64, Base64.DEFAULT);
                Bitmap bitmap = BitmapFactory.decodeByteArray(decoded, 0, decoded.length);
                eventImage.setImageBitmap(bitmap);
            } catch (Exception e) {
                eventImage.setImageResource(R.drawable.ic_launcher_background);
                Log.e("Image", "Erreur de décodage base64", e);
            }
        } else {
            eventImage.setImageResource(R.drawable.ic_launcher_background);
        }
        // ✅ Métadonnées initiales
        eventMeta.setText("📅 " + event.getPublieLe()+ " · 📁 " + event.getCategorie() + " · 👁️ "+event.getVues().size()+" vues");
    }

    public void enregistrerCommentaire(View arg){
        eventService.enregistrerCommentaire(new Commentaire(commentInput.getText().toString(), new Event(event.getIdEvent()))).enqueue(new Callback<Commentaire>() {
            @Override
            public void onResponse(Call<Commentaire> call, Response<Commentaire> response) {
                commentaires.add(response.body());
                int position = commentaires.size() - 1; // si ajouté à la fin
                commentAdapter.notifyItemInserted(position);
                commentRecyclerView.scrollToPosition(position);
                commentInput.setText("");
            }

            @Override
            public void onFailure(Call<Commentaire> call, Throwable t) {
                Log.e("ERREUR SOUMISSION COMMENTAIRE", t.getMessage());
            }
        });

    }
}