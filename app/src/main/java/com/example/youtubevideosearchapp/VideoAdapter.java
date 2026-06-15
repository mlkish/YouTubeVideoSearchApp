package com.example.youtubevideosearchapp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

import java.util.ArrayList;
import java.util.List;

public class VideoAdapter extends RecyclerView.Adapter<VideoAdapter.VideoViewHolder> {
    private final List<VideoItem> videos = new ArrayList<>();

    public void setVideos(List<VideoItem> newVideos) {
        videos.clear();
        if (newVideos != null) {
            videos.addAll(newVideos);
        }
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public VideoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_video, parent, false);
        return new VideoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull VideoViewHolder holder, int position) {
        VideoItem video = videos.get(position);

        holder.titleTextView.setText(video.getTitle());
        holder.descriptionTextView.setText(video.getDescription());
        holder.publishTimeTextView.setText(video.getPublishedAt());
        holder.channelTextView.setText(video.getChannelTitle());
        holder.viewsTextView.setText(formatViews(video.getViewCount()));

        Glide.with(holder.thumbnailImageView.getContext())
                .load(video.getThumbnailUrl())
                .centerCrop()
                .into(holder.thumbnailImageView);
    }

    @Override
    public int getItemCount() {
        return videos.size();
    }

    private String formatViews(long viewCount) {
        return viewCount > 0 ? "Views: " + viewCount : "";
    }

    static class VideoViewHolder extends RecyclerView.ViewHolder {
        ImageView thumbnailImageView;
        TextView titleTextView;
        TextView descriptionTextView;
        TextView publishTimeTextView;
        TextView channelTextView;
        TextView viewsTextView;

        VideoViewHolder(@NonNull View itemView) {
            super(itemView);
            thumbnailImageView = itemView.findViewById(R.id.thumbnailImageView);
            titleTextView = itemView.findViewById(R.id.titleTextView);
            descriptionTextView = itemView.findViewById(R.id.descriptionTextView);
            publishTimeTextView = itemView.findViewById(R.id.publishTimeTextView);
            channelTextView = itemView.findViewById(R.id.channelTextView);
            viewsTextView = itemView.findViewById(R.id.viewsTextView);
        }
    }
}
