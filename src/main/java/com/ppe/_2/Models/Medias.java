package com.ppe._2.Models;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder @Getter
@Setter
@Table(name="medias")
public class Medias {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String type;       // VIDEO, CV
    private String url;        // lien vidéo
    private String description;
    private LocalDate dateUpload;

    @ManyToOne
    @JoinColumn(name = "joueur_id")
    @JsonBackReference
    private Joueurs joueur;

}
