package com.ani.main.services;

import com.google.api.client.googleapis.javanet.GoogleNetHttpTransport;
import com.google.api.client.json.jackson2.JacksonFactory;
import com.google.api.services.youtube.YouTube;
import com.google.api.services.youtube.model.SearchListResponse;
import com.google.api.services.youtube.model.SearchResult;
import com.google.api.services.youtube.model.Video;
import com.google.api.services.youtube.model.VideoListResponse;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class YouTubeService {

    @Value("${youtube.api.key}")
    private String apiKey;

    private final YouTube youtube;

    // This constructor initializes the YouTube API client when the service is created
    public YouTubeService() {
        YouTube tempYoutube = null;
        try {
            tempYoutube = new YouTube.Builder(
                GoogleNetHttpTransport.newTrustedTransport(),
                JacksonFactory.getDefaultInstance(),
                null) // No HTTP request initializer needed for public data
                .setApplicationName("Rhythmo")
                .build();
        } catch (Exception e) {
            e.printStackTrace();
        }
        this.youtube = tempYoutube;
    }

    /**
     * Searches YouTube for videos based on a query.
     * @param query The search term (e.g., "happy upbeat Chinese songs").
     * @return A list of simplified song data (videoId, title, thumbnail).
     */
    public List<Map<String, String>> searchVideos(String query) {
        if (youtube == null) {
            System.err.println("YouTube client could not be initialized.");
            return Collections.emptyList();
        }

        try {
            YouTube.Search.List search = youtube.search().list("id,snippet");
            search.setKey(apiKey);
            search.setQ(query);
            search.setType("video");
            search.setTopicId("/m/04rlf"); // Music topic ID
            search.setMaxResults(25L); // Get 25 results to shuffle from

            SearchListResponse searchResponse = search.execute();
            List<SearchResult> searchResultList = searchResponse.getItems();

            // Convert the complex YouTube response into a simple list of maps
            return searchResultList.stream().map(item -> Map.of(
                    "videoId", item.getId().getVideoId(),
                    "title", item.getSnippet().getTitle(),
                    "thumbnail", item.getSnippet().getThumbnails().getDefault().getUrl()
            )).collect(Collectors.toList());

        } catch (Exception e) {
            System.err.println("Error searching YouTube: " + e.getMessage());
            return Collections.emptyList();
        }
    }
    
    public List<Map<String, String>> getTrendingMusic(String RegionCode)
    {
    	if(youtube == null) return Collections.emptyList();
    	
    	try
    	{
    		YouTube.Videos.List request = youtube.videos().list("snippet,contentDetails,statistics");
    		
    		request.setKey(apiKey);
    		request.setChart("mostPopular");
    		request.setRegionCode("IN");
    		request.setVideoCategoryId("10");
    		request.setMaxResults(20L);
    		
    		VideoListResponse response = request.execute();
    		List<Video> videos = response.getItems();
    		
    		return videos.stream().map(item -> Map.of(
    	            // Note: For videos endpoint, ID is just item.getId(), not item.getId().getVideoId()
    	            "videoId", item.getId(),
    	            "title", item.getSnippet().getTitle(),
    	            "thumbnail", item.getSnippet().getThumbnails().getMedium().getUrl(), // Medium is better for Cards
    	            "channel", item.getSnippet().getChannelTitle()
    	        )).collect(Collectors.toList());
    	}
    	catch(Exception e)
    	{
    		e.printStackTrace();
    		return Collections.emptyList();
    	}
    }
}
