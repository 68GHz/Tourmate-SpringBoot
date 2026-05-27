package com.example.tourmate.model;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "tbDisponibilidad")
public class Disponibilidad {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id_disponibilidad;
    private LocalDateTime fecha_inicio;
    private LocalDateTime fecha_fin;
    private String recurrente;
    private String notas;

    @ManyToOne
    @JoinColumn (name = "id_guia")
    private GuiaTuristico guiaTuristico;

}
