package com.carmanagement.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CarDTO {

    private Long id;

    @NotBlank(message = "La marque est obligatoire")
    @Size(min = 2, max = 50, message = "La marque doit contenir entre 2 et 50 caractères")
    private String marque;

    @NotBlank(message = "Le modèle est obligatoire")
    @Size(min = 2, max = 50, message = "Le modèle doit contenir entre 2 et 50 caractères")
    private String modele;

    @NotNull(message = "Le prix est obligatoire")
    @Positive(message = "Le prix doit être positif")
    private Double prix;

    @NotBlank(message = "Le type de carburant est obligatoire")
    @Pattern(regexp = "Essence|Diesel|Électrique|Hybride", message = "Type de carburant invalide")
    private String carburant;

    @Pattern(regexp = "^(https?://.*|)$", message = "URL d'image invalide")
    private String imageUrl;

    @NotNull(message = "La disponibilité est obligatoire")
    private Boolean disponible;

    private LocalDate dateMiseEnVente;
}
