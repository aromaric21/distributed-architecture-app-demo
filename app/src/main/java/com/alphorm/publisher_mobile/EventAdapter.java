package com.alphorm.publisher_mobile;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Base64;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.alphorm.publisher_mobile.models.Event;
import com.alphorm.publisher_mobile.services.ServiceConfig;

import java.util.ArrayList;
import java.util.List;

public class EventAdapter extends RecyclerView.Adapter<EventAdapter.EventViewHolder>{

    private List<Event> eventList = new ArrayList<>();

    private Context context;
    public EventAdapter(List<Event> eventList, Context context){
        this.eventList = eventList;
        this.context = context;
    }

    @NonNull
    @Override
    public EventViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.event_item, parent, false);
        return new EventViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull EventViewHolder holder, int position) {

        Event evt = eventList.get(position);

        // ✅ Image depuis base64
        if (evt.getImage() != null && !evt.getImage().isEmpty()) {
            try {
                byte[] decoded = Base64.decode(evt.getImage(), Base64.DEFAULT);
                Bitmap bitmap = BitmapFactory.decodeByteArray(decoded, 0, decoded.length);
                holder.eventImage.setImageBitmap(bitmap);
            } catch (Exception e) {
                holder.eventImage.setImageResource(R.drawable.ic_launcher_background);
            }
        } else {
            holder.eventImage.setImageResource(R.drawable.ic_launcher_background);
        }

        // ✅ Titre
        holder.eventTitle.setText(evt.getTitre());
        // ✅ Métadonnées (vues simulées à 0 ici)
        holder.publieLe.setText("📅 Publié le "+ ServiceConfig.formaterDate(evt.getPublieLe().getTime()));
        holder.reactions.setText( " · 👁️ " + evt.getVues().size()+ " vues -   💬 "+evt.getCommentaires().size()+" commentaires");
        holder.categorie.setText("📁 " + evt.getCategorie());
        // ✅ Contenu
        holder.eventContent.setText(evt.getContenu());
        holder.itemView.setOnClickListener(v -> {
            Intent i=new Intent(context, EventDetailActivity.class);
            EventHolder.selectedEvent=evt;
            context.startActivity(i);
        });
    }

    @Override
    public int getItemCount() {
        return eventList.size();
    }

     static class EventViewHolder extends RecyclerView.ViewHolder{
        ImageView eventImage;
        TextView eventTitle, publieLe,  reactions, eventContent, categorie;

        public EventViewHolder(@NonNull View itemView) {
            super(itemView);
            eventImage = itemView.findViewById(R.id.eventImage);
            eventTitle = itemView.findViewById(R.id.eventTitle);
            reactions = itemView.findViewById(R.id.reactions);
            eventContent = itemView.findViewById(R.id.eventContent);
            categorie=itemView.findViewById(R.id.categorie);
            publieLe=itemView.findViewById(R.id.publierLe);
        }
    }
}
