package com.ppe._2.Models;


import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@Getter
@Setter
@Table(name="agents")
//@DiscriminatorValue("AGENTS")
public class Agents  {
    //@Id
    //@GeneratedValue(strategy = GenerationType.IDENTITY)
    //private Long id;

    @Id
    private Long id;

    @OneToOne
    @MapsId // 🔥 PARTAGE L’ID AVEC USER
    @JoinColumn(name = "id")
    @JsonBackReference
    private User user;


    private String nom;
    private String prenoms;
    private String nomAgence;
    private String licence;
    private String adresseAgence;
    private String paysAgence;



}
