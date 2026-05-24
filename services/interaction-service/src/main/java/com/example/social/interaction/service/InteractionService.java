package com.example.social.interaction.service;

import com.example.social.interaction.model.Interaction;
import com.example.social.interaction.repository.InteractionRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class InteractionService {
    private final InteractionRepository interactionRepository;

    public InteractionService(InteractionRepository interactionRepository) {
        this.interactionRepository = interactionRepository;
    }

    public List<Interaction> getInteractionsByPostId(Long postId) {
        return interactionRepository.findAll().stream().filter(i -> i.getPostId().equals(postId)).toList();
    }

    public Interaction createInteraction(Interaction interaction) {
        return interactionRepository.save(interaction);
    }
}
