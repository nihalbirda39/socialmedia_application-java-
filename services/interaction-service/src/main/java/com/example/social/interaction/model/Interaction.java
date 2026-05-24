package com.example.social.interaction.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "interactions")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Interaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long postId;
    private String type; // e.g., "LIKE", "COMMENT"
    private String username;
}
