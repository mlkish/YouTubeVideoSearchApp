package com.example.youtubevideosearchapp;

import java.util.List;

public class VideoStatsResponse {
    private List<StatsItem> items;

    public List<StatsItem> getItems() {
        return items;
    }

    public static class StatsItem {
        private String id;
        private Statistics statistics;

        public String getId() {
            return id;
        }

        public String getViewCount() {
            return statistics == null ? null : statistics.getViewCount();
        }
    }

    public static class Statistics {
        private String viewCount;

        public String getViewCount() {
            return viewCount;
        }
    }
}
