package com.example.social.interaction.controller;

import com.example.social.interaction.model.Interaction;
import com.example.social.interaction.service.InteractionService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/interactions")
public class InteractionController {
    private final InteractionService interactionService;

    public InteractionController(InteractionService interactionService) {
        this.interactionService = interactionService;
    }

    @GetMapping("/{postId}")
    public List<Interaction> getInteractions(@PathVariable Long postId) {
        return interactionService.getInteractionsByPostId(postId);
    }

    @PostMapping
    public Interaction createInteraction(@RequestBody Interaction interaction) {
        return interactionService.createInteraction(interaction);
    }
}
