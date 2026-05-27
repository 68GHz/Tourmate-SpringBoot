package com.example.tourmate.model;

import java.time.LocalDateTime;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "tbGuiaTuristico")
public class GuiaTuristico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id_guia;
    private String nombre;
    private String correo;
    private String telefono;
    private String idiomas;
    private String especialidad;
    private String descripcion;
    private double tarifa_estandar;
    private LocalDateTime fecha_creacion;

    @OneToMany(mappedBy = "guiaTuristico")
    private List<Contacto> contactos;

    @OneToMany(mappedBy = "guiaTuristico")
    private List<Favorito> favoritos;

    @OneToMany(mappedBy = "guiaTuristico")
    private List<Valoracion> valoraciones;

    @OneToMany(mappedBy = "guiaTuristico")
    private List<Disponibilidad> disponibilidades;

    @OneToMany(mappedBy = "guiaTuristico")
    private List<Recomendacion> recomendaciones;
}
