package com.ppe._2.Models;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder @Getter
@Setter
@Table(name="profilJoueurs")
public class ProfilJoueurs {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String biographie;
    private String parcours;
    private String palmares;

    @OneToOne
    @JoinColumn(name = "joueur_id")
    @JsonBackReference
    private Joueurs joueur;
}
