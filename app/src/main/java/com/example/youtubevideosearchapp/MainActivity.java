package com.example.youtubevideosearchapp;

import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MainActivity extends android.app.Activity {
    private static final String BASE_URL = "https://www.googleapis.com/";
    private static final String API_KEY = "AIzaSyAEk7F_bbhTFUWxwJXDn5fzxviwCJYk7EY";
    private static final int MAX_RESULTS = 25;
    private static final String[] ORDER_LABELS = {
            "Sort: Relevance", "Sort: Upload Date", "Sort: View Count", "Sort: Rating"
    };
    private static final String[] ORDER_VALUES = {"relevance", "date", "viewCount", "rating"};
    private static final String[] DURATION_LABELS = {
            "Duration: Any", "Duration: Short", "Duration: Medium", "Duration: Long"
    };
    private static final String[] DURATION_VALUES = {"any", "short", "medium", "long"};

    private EditText searchEditText;
    private Spinner orderSpinner;
    private Spinner durationSpinner;
    private ProgressBar progressBar;
    private TextView statusTextView;
    private VideoAdapter videoAdapter;
    private YouTubeApiService apiService;
    private boolean filtersReady = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        setupViews();
        setupRecyclerView();
        setupFilters();
        setupApi();
        setupSearchActions();
    }

    private void setupViews() {
        searchEditText = findViewById(R.id.searchEditText);
        orderSpinner = findViewById(R.id.orderSpinner);
        durationSpinner = findViewById(R.id.durationSpinner);
        progressBar = findViewById(R.id.progressBar);
        statusTextView = findViewById(R.id.statusTextView);
    }

    private void setupRecyclerView() {
        RecyclerView videosRecyclerView = findViewById(R.id.videosRecyclerView);
        videoAdapter = new VideoAdapter();
        videosRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        videosRecyclerView.setAdapter(videoAdapter);
    }

    private void setupApi() {
        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build();
        apiService = retrofit.create(YouTubeApiService.class);
    }

    private void setupSearchActions() {
        Button searchButton = findViewById(R.id.searchButton);
        searchButton.setOnClickListener(view -> searchVideos());
        searchEditText.setOnEditorActionListener((textView, actionId, keyEvent) -> {
            if (isSearchAction(actionId, keyEvent)) {
                searchVideos();
                return true;
            }
            return false;
        });
    }

    private void setupFilters() {
        orderSpinner.setAdapter(createSpinnerAdapter(ORDER_LABELS));
        durationSpinner.setAdapter(createSpinnerAdapter(DURATION_LABELS));

        AdapterView.OnItemSelectedListener filterChangeListener = new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (filtersReady && !searchEditText.getText().toString().trim().isEmpty()) {
                    searchVideos();
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        };

        orderSpinner.setOnItemSelectedListener(filterChangeListener);
        durationSpinner.setOnItemSelectedListener(filterChangeListener);
        filtersReady = true;
    }

    private ArrayAdapter<String> createSpinnerAdapter(String[] values) {
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                values
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        return adapter;
    }

    private void searchVideos() {
        String query = searchEditText.getText().toString().trim();

        if (query.isEmpty()) {
            videoAdapter.setVideos(null);
            statusTextView.setText("Please enter a search keyword.");
            return;
        }

        setLoading(true);
        statusTextView.setText("");
        videoAdapter.setVideos(null);

        apiService.searchVideos(
                        "snippet",
                        "video",
                        query,
                        getSelectedOrder(),
                        getSelectedDuration(),
                        MAX_RESULTS,
                        API_KEY
                )
                .enqueue(new Callback<YouTubeSearchResponse>() {
                    @Override
                    public void onResponse(@NonNull Call<YouTubeSearchResponse> call,
                                           @NonNull Response<YouTubeSearchResponse> response) {
                        setLoading(false);

                        if (!response.isSuccessful()) {
                            statusTextView.setText("API error " + response.code()
                                    + ". Check your API key or quota.");
                            return;
                        }

                        YouTubeSearchResponse body = response.body();
                        if (body == null || body.getItems() == null || body.getItems().isEmpty()) {
                            statusTextView.setText("No videos found.");
                            return;
                        }

                        displayResults(body.getItems());
                    }

                    @Override
                    public void onFailure(@NonNull Call<YouTubeSearchResponse> call,
                                          @NonNull Throwable throwable) {
                        setLoading(false);
                        statusTextView.setText("Network error. Please check your connection.");
                    }
                });
    }

    private void displayResults(List<VideoItem> videos) {
        if (isViewCountSelected()) {
            loadViewCountsAndDisplay(videos);
            return;
        }

        if (isUploadDateSelected()) {
            sortByUploadDate(videos);
        }
        showVideos(videos);
    }

    private void loadViewCountsAndDisplay(List<VideoItem> videos) {
        String videoIds = getVideoIds(videos);

        if (videoIds.isEmpty()) {
            showVideos(videos);
            return;
        }

        setLoading(true);
        apiService.getVideoStats("statistics", videoIds, API_KEY)
                .enqueue(new Callback<VideoStatsResponse>() {
                    @Override
                    public void onResponse(@NonNull Call<VideoStatsResponse> call,
                                           @NonNull Response<VideoStatsResponse> response) {
                        setLoading(false);

                        Map<String, Long> viewsById = getViewsById(response);
                        if (!viewsById.isEmpty()) {
                            addViewCounts(videos, viewsById);
                            Collections.sort(videos, (first, second) ->
                                    Long.compare(second.getViewCount(), first.getViewCount()));
                        }

                        showVideos(videos);
                    }

                    @Override
                    public void onFailure(@NonNull Call<VideoStatsResponse> call,
                                          @NonNull Throwable throwable) {
                        setLoading(false);
                        videoAdapter.setVideos(videos);
                        statusTextView.setText("Could not load view counts. Showing search results.");
                    }
                });
    }

    private String getVideoIds(List<VideoItem> videos) {
        StringBuilder ids = new StringBuilder();
        for (VideoItem video : videos) {
            String videoId = video.getVideoId();
            if (videoId == null) {
                continue;
            }
            if (ids.length() > 0) {
                ids.append(",");
            }
            ids.append(videoId);
        }
        return ids.toString();
    }

    private Map<String, Long> getViewsById(Response<VideoStatsResponse> response) {
        Map<String, Long> viewsById = new HashMap<>();
        if (!response.isSuccessful() || response.body() == null || response.body().getItems() == null) {
            return viewsById;
        }

        for (VideoStatsResponse.StatsItem item : response.body().getItems()) {
            viewsById.put(item.getId(), parseLong(item.getViewCount()));
        }
        return viewsById;
    }

    private void addViewCounts(List<VideoItem> videos, Map<String, Long> viewsById) {
        for (VideoItem video : videos) {
            Long views = viewsById.get(video.getVideoId());
            video.setViewCount(views == null ? 0 : views);
        }
    }

    private void sortByUploadDate(List<VideoItem> videos) {
        Collections.sort(videos, (first, second) ->
                second.getPublishedAt().compareTo(first.getPublishedAt()));
    }

    private String getSelectedOrder() {
        return ORDER_VALUES[orderSpinner.getSelectedItemPosition()];
    }

    private boolean isViewCountSelected() {
        return orderSpinner.getSelectedItemPosition() == 2;
    }

    private boolean isUploadDateSelected() {
        return orderSpinner.getSelectedItemPosition() == 1;
    }

    private String getSelectedOrderLabel() {
        return orderSpinner.getSelectedItem().toString();
    }

    private String getSelectedDuration() {
        return DURATION_VALUES[durationSpinner.getSelectedItemPosition()];
    }

    private String getSelectedDurationLabel() {
        return durationSpinner.getSelectedItem().toString();
    }

    private void setLoading(boolean isLoading) {
        progressBar.setVisibility(isLoading ? View.VISIBLE : View.GONE);
    }

    private void showVideos(List<VideoItem> videos) {
        videoAdapter.setVideos(videos);
        statusTextView.setText("Applied: " + getSelectedOrderLabel()
                + " | " + getSelectedDurationLabel());
    }

    private boolean isSearchAction(int actionId, KeyEvent keyEvent) {
        return actionId == EditorInfo.IME_ACTION_SEARCH
                || (keyEvent != null
                && keyEvent.getKeyCode() == KeyEvent.KEYCODE_ENTER
                && keyEvent.getAction() == KeyEvent.ACTION_DOWN);
    }

    private long parseLong(String value) {
        try {
            return value == null ? 0 : Long.parseLong(value);
        } catch (NumberFormatException exception) {
            return 0;
        }
    }

}
