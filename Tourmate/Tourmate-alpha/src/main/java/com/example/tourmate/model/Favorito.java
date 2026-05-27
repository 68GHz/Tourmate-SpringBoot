package com.example.tourmate.model;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.ManyToOne;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Favorito {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id_favorito;
    private LocalDateTime fecha_guardado;

    @ManyToOne
    @JoinColumn (name = "id_guia")
    private GuiaTuristico guiaTuristico;

    @ManyToOne
    @JoinColumn(name = "id_usuario")
    private Usuario usuario;
}
