# YouTube Video Search App

Android application for Assignment 2 in Mobile App Development 2. The app lets the user enter a YouTube search keyword, sends a request to the YouTube Data API, and displays video results in a RecyclerView.

## Features

- Search input using EditText
- Search trigger using a button or keyboard search action
- YouTube Data API request with Retrofit
- RecyclerView result list
- Video title, description, publish time, channel title, and thumbnail
- Thumbnail loading with Glide
- ProgressBar while loading
- Error messages for empty input, network failure, no results, and API errors
- Optional sorting by relevance, upload date, view count, or rating
- Optional filtering by video duration: any, short, medium, or long
- View count sorting loads video statistics and sorts videos by views inside the app

## Setup

1. Open this folder in Android Studio.
2. Wait for Gradle sync to finish.
3. Run the app on an emulator or Android device.
4. Add your YouTube API key to `local.properties`:

```properties
youtube.api.key=YOUR_API_KEY_HERE
```

5. Choose a sort option and duration filter if needed.
6. Enter a search term such as `android tutorial` and press Search.

## API

The app uses this YouTube search endpoint:

```text
https://www.googleapis.com/youtube/v3/search?part=snippet&type=video&q={query}&maxResults=10&key={api_key}
```

The API key is stored locally in `local.properties`, which is ignored by Git.

## Files

- `MainActivity.java`: Handles UI events, sorting/filtering, loading state, API call, and errors.
- `YouTubeApiService.java`: Retrofit API interface for search and video statistics.
- `VideoItem.java` and `YouTubeSearchResponse.java`: Model classes for the API response.
- `VideoAdapter.java`: RecyclerView adapter that displays each video.
- `activity_main.xml`: Main app layout.
- `item_video.xml`: Layout for each result row.

## Demo Video Checklist

Record a 3-5 minute video showing:

- Opening the app
- Searching for a keyword
- Results appearing in the RecyclerView
- Scrolling through results
- Empty input validation
- A short explanation of loading/error handling
