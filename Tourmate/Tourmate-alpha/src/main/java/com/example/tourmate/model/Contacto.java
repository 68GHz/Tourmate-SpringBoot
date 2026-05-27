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
@Table(name = "tbContacto")
public class Contacto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id_contacto;
    private LocalDateTime fecha_contacto;
    private String medio;
    private String mensaje;
    private String estado;

    @ManyToOne
    @JoinColumn (name = "id_guia")
    private GuiaTuristico guiaTuristico;

    @ManyToOne
    @JoinColumn (name = "id_usuario")
    private Usuario usuario;
}
