package com.example.social.media.controller;

import com.example.social.media.model.Media;
import com.example.social.media.service.MediaService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/media")
public class MediaController {
    private final MediaService mediaService;

    public MediaController(MediaService mediaService) {
        this.mediaService = mediaService;
    }

    @GetMapping
    public List<Media> getAllMedia() {
        return mediaService.getAllMedia();
    }

    @PostMapping("/upload")
    public Media upload(@RequestBody Media media) {
        return mediaService.saveMedia(media);
    }
}
