package com.ppe._2.Models;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder @Getter
@Setter
@Table(name="recherches")
public class Recherche {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String critere;
    private LocalDate dateRecherche;

    //@ManyToOne
    //private Agents agents;
}
