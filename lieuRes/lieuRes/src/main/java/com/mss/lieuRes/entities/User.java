package com.mss.lieuRes.entities;

import lombok.*;

import java.util.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idU;
    
    private String nom;
    private String prenom;
    private String email;
    private String telephone;
    
    @Temporal(TemporalType.DATE)
    private Date dateInscription;
    
    private String username;
    private String motdepasse;
    private String role;
  
}

