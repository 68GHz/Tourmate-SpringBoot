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
import jakarta.persistence.Table;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "dbValoracion")
public class Valoracion {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id_valoracion;
    private int calificacion;
    private String comentario;
    private LocalDateTime fecha_valoracion;

    @ManyToOne
    @JoinColumn (name = "id_guia")
    private GuiaTuristico guiaTuristico;

    @ManyToOne
    @JoinColumn (name = "id_usuario")
    private Usuario usuario;
}
