package com.ppe._2.Models;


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
        //@Table(name="agents")
public class Agents extends User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nomAgence;
    private String licence;
    private String adresseAgence;
    private String paysAgence;



}
