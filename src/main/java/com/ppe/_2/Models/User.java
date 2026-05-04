package com.ppe._2.Models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;


import java.time.LocalDate;
import java.util.Collection;
import java.util.List;

    @Entity
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @SuperBuilder
    @Getter
    @Setter
    @Table(name="users")
    //@Inheritance(strategy = InheritanceType.JOINED)
    //@DiscriminatorColumn(name = "dtype", discriminatorType = DiscriminatorType.STRING)
    public class User implements UserDetails {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        private String nomUtilisateur;
        private String email;
        private String password;
        private String telephone;
        private LocalDate dateInscription;
        private Status  status  = Status.OFFLINE;

        @OneToOne(mappedBy = "user")
        @JsonIgnore
        @JsonManagedReference
        private Joueurs joueur;

        @OneToOne(mappedBy = "user")
        @JsonIgnore
        @JsonManagedReference
        private Agents agent;


        @Enumerated(EnumType.STRING)
        private Role role;


        @Column(nullable = false)
        private boolean enabled = false;





    @Override
    @JsonIgnore
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority("ROLE_" + role.name()));
    }

    @Override
    @JsonIgnore
    public String getPassword() {
        return password;
    }

    @Override
    @JsonIgnore
    public String getUsername() {
        return email;
    }

    @Override
    @JsonIgnore
    public boolean isAccountNonExpired() {
        return UserDetails.super.isAccountNonExpired();
    }

    @Override
    @JsonIgnore
    public boolean isAccountNonLocked() {
        return UserDetails.super.isAccountNonLocked();
    }

    @Override
    @JsonIgnore
    public boolean isCredentialsNonExpired() {
        return UserDetails.super.isCredentialsNonExpired();
    }

        @Override
        @JsonIgnore
        public boolean isEnabled() {
            return this.enabled;
        }
}
