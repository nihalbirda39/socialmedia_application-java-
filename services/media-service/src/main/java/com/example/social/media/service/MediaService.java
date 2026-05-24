package com.example.social.media.service;

import com.example.social.media.model.Media;
import com.example.social.media.repository.MediaRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MediaService {
    private final MediaRepository mediaRepository;

    public MediaService(MediaRepository mediaRepository) {
        this.mediaRepository = mediaRepository;
    }

    public List<Media> getAllMedia() {
        return mediaRepository.findAll();
    }

    public Media saveMedia(Media media) {
        return mediaRepository.save(media);
    }
}
