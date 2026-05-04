package com.ppe._2.Controllers;



import com.ppe._2.Models.Role;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class RegisterRequest {

    private String nomUtilisateur;
    //private String prenom;
    private String email;
    private String telephone;
    private LocalDate dateInscription;
    private String password;
    private Role role;
}
