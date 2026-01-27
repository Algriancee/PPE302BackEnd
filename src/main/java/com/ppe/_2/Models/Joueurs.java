package com.ppe._2.Models;


import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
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
@Table(name="joueurs")
//@DiscriminatorValue("JOUEURS")
public class Joueurs  {

    @Id
    private Long id;

    @OneToOne
    @MapsId // 🔥 PARTAGE L’ID AVEC USER
    @JoinColumn(name = "id")
    @JsonBackReference
    private User user;

    private String nom;
    private String prenoms;
    //private String email;
    private LocalDate dateNaissance;
    private String poste;
    private double taille;
    private double poids;
    private String nationalite;
    private String adresse;
    private String piedFort;
    private String niveau;

    @OneToOne(mappedBy = "joueur", cascade = CascadeType.ALL)
    @JsonManagedReference
    private ProfilJoueurs profil;


    @OneToMany(mappedBy = "joueur", cascade = CascadeType.ALL)
    @JsonManagedReference
    private List<Medias> medias;

}
