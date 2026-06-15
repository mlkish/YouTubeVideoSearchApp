package com.example.youtubevideosearchapp;

public class VideoItem {
    private Id id;
    private Snippet snippet;
    private long viewCount;

    public String getVideoId() {
        return id == null ? null : id.getVideoId();
    }

    public String getTitle() {
        return snippet == null ? "" : snippet.getTitle();
    }

    public String getDescription() {
        return snippet == null ? "" : snippet.getDescription();
    }

    public String getPublishedAt() {
        return snippet == null ? "" : snippet.getPublishedAt();
    }

    public String getChannelTitle() {
        return snippet == null ? "" : snippet.getChannelTitle();
    }

    public String getThumbnailUrl() {
        if (snippet == null || snippet.getThumbnails() == null
                || snippet.getThumbnails().getBestThumbnail() == null) {
            return null;
        }
        return snippet.getThumbnails().getBestThumbnail().getUrl();
    }

    public long getViewCount() {
        return viewCount;
    }

    public void setViewCount(long viewCount) {
        this.viewCount = viewCount;
    }

    public static class Id {
        private String videoId;

        public String getVideoId() {
            return videoId;
        }
    }

    public static class Snippet {
        private String title;
        private String description;
        private String publishedAt;
        private String channelTitle;
        private Thumbnails thumbnails;

        public String getTitle() {
            return title == null ? "" : title;
        }

        public String getDescription() {
            return description == null ? "" : description;
        }

        public String getPublishedAt() {
            return publishedAt == null ? "" : publishedAt;
        }

        public String getChannelTitle() {
            return channelTitle == null ? "" : channelTitle;
        }

        public Thumbnails getThumbnails() {
            return thumbnails;
        }
    }

    public static class Thumbnails {
        private Thumbnail medium;
        private Thumbnail high;

        public Thumbnail getBestThumbnail() {
            if (high != null) {
                return high;
            }
            return medium;
        }
    }

    public static class Thumbnail {
        private String url;

        public String getUrl() {
            return url;
        }
    }
}
