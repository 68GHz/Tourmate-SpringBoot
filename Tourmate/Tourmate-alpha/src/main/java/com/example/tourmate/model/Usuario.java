package com.example.tourmate.model;

import java.time.LocalDateTime;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.OneToMany;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "tbUsuarios")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id_usuario;
    private String correo;
    private String nombre;
    private int edad;
    private String password;
    private String telefono;
    private String pais_origen;
    private String idioma_preferido;
    private LocalDateTime fecha_creacion;
    private String rol;

    //solo guias
    private String tipo_experiencia;

    @OneToMany(mappedBy = "usuario")
    private List<Contacto> contactos;

    @OneToMany(mappedBy = "usuario")
    private List<Favorito> favoritos;

    @OneToMany(mappedBy = "usuario")
    private List<Recomendacion> recomendaciones;

    @OneToMany(mappedBy = "usuario")
    private List<Cuestionario> cuestionarios;
}
