package com.ppe._2.Models;


import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

import javax.print.attribute.standard.Media;
import java.time.LocalDate;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@Getter
@Setter
//@Table(name="joueurs")
public class Joueurs extends User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate dateNaissance;
    private String poste;
    private double taille;
    private double poids;
    private String nationalite;
    private String adresse;
    private String piedFort;
    private String niveau;

    @OneToOne(mappedBy = "joueur", cascade = CascadeType.ALL)
    private ProfilJoueurs profil;


    @OneToMany(mappedBy = "joueur", cascade = CascadeType.ALL)
    private List<Medias> medias;

}
