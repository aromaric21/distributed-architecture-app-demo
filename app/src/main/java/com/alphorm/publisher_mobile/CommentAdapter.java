package com.alphorm.publisher_mobile;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.alphorm.publisher_mobile.models.Commentaire;
import com.alphorm.publisher_mobile.services.ServiceConfig;

import java.util.List;

public class CommentAdapter extends RecyclerView.Adapter<CommentAdapter.CommentViewHolder>{

    private List<Commentaire> comments;
    private Context context;

    public CommentAdapter(List<Commentaire> comments, Context context) {
        this.comments = comments;
        this.context=context;
    }

    // ViewHolder : relie les vues du layout item
    public static class CommentViewHolder extends RecyclerView.ViewHolder {
        TextView commentText;
        TextView commentDate;

        public CommentViewHolder(View itemView) {
            super(itemView);
            commentText = itemView.findViewById(R.id.commentText);
            commentDate = itemView.findViewById(R.id.commentDate);
        }
    }

    @NonNull
    @Override
    public CommentAdapter.CommentViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context)
                .inflate(R.layout.comment_item, parent, false);
        return new CommentViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CommentAdapter.CommentViewHolder holder, int position) {

        Commentaire comment = comments.get(position);
        holder.commentText.setText(comment.getCommentaire());
        holder.commentDate.setText(ServiceConfig.formaterDate( comment.getCommenteLe().getTime()));
    }

    @Override
    public int getItemCount() {
        return comments.size();
    }

    // Méthode pour ajouter un commentaire
    public void addComment(Commentaire comment) {
        comments.add(comment);
        notifyItemInserted(comments.size() - 1);
    }
}
