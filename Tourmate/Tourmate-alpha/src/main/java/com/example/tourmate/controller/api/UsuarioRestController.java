package com.example.tourmate.controller.api;


import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.tourmate.model.Usuario;
import com.example.tourmate.repository.UsuarioRepository;
import com.example.tourmate.service.UsuarioService;

@RestController
@RequestMapping("/api/usuarios")
@CrossOrigin(origins = "*")
public class UsuarioRestController {

    @Autowired
    private UsuarioService usuarioService;

    @Autowired
    private UsuarioRepository usuarioRepository;

    //listar
    @GetMapping
    public ResponseEntity<List<Usuario>> listarTodos() {
        return ResponseEntity.ok(usuarioService.listarTodos());
    }

    //obtener por id
    @GetMapping("/{id}")
    public ResponseEntity<Usuario> obtenerPorId(@PathVariable int id) {
        Optional<Usuario> usuario = usuarioRepository.findById(id);

        return usuario
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    //crear usuario
    @PostMapping
    public ResponseEntity<Usuario> crear(@RequestBody Usuario usuario) {
        usuario.setId_usuario(0); // para evitar problemas si envian un ID
        Usuario guardado = usuarioRepository.save(usuario);
        return ResponseEntity.status(201).body(guardado);
    }

    
    //actualizar
    @PutMapping("/{id}")
    public ResponseEntity<Usuario> actualizar(
            @PathVariable int id,
            @RequestBody Usuario datosActualizados) {

        Optional<Usuario> usuarioExistente = usuarioRepository.findById(id);

        if (usuarioExistente.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Usuario usuario = usuarioExistente.get();
        usuario.setCorreo(datosActualizados.getCorreo());
        usuario.setNombre(datosActualizados.getNombre());
        usuario.setEdad(datosActualizados.getEdad());
        usuario.setPassword(datosActualizados.getPassword());
        usuario.setTelefono(datosActualizados.getTelefono());
        usuario.setPais_origen(datosActualizados.getPais_origen());
        usuario.setIdioma_preferido(datosActualizados.getIdioma_preferido());
        usuario.setFecha_creacion(datosActualizados.getFecha_creacion());
        usuario.setRol(datosActualizados.getRol());
        usuario.setTipo_experiencia(datosActualizados.getTipo_experiencia());

        Usuario actualizado = usuarioRepository.save(usuario);

        return ResponseEntity.ok(actualizado);
    }

    //eliminar
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable int id) {

        if (!usuarioRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        usuarioRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}