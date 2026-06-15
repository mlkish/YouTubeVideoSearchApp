package com.example.youtubevideosearchapp;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface YouTubeApiService {
    @GET("youtube/v3/search")
    Call<YouTubeSearchResponse> searchVideos(
            @Query("part") String part,
            @Query("type") String type,
            @Query("q") String query,
            @Query("order") String order,
            @Query("videoDuration") String videoDuration,
            @Query("maxResults") int maxResults,
            @Query("key") String apiKey
    );

    @GET("youtube/v3/videos")
    Call<VideoStatsResponse> getVideoStats(
            @Query("part") String part,
            @Query("id") String videoIds,
            @Query("key") String apiKey
    );
}
