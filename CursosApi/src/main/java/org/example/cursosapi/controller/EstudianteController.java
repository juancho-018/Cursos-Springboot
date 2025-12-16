package org.example.cursosapi.controller;

import org.example.cursosapi.DTO.EstudianteRequestDTO;
import org.example.cursosapi.DTO.EstudianteResponseDTO;
import org.example.cursosapi.service.EstudianteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/estudiantes")
public class EstudianteController {

    @Autowired
    private EstudianteService estudianteService;

    @GetMapping
    public ResponseEntity<List<EstudianteResponseDTO>> listarEstudiantes() {
        List<EstudianteResponseDTO> estudiantes = estudianteService.listar();
        return ResponseEntity.status(HttpStatus.FOUND).body(estudiantes);
    }

    @PostMapping
    public ResponseEntity<EstudianteResponseDTO> registrarEstudiante(
            @RequestBody EstudianteRequestDTO estudiante) {

        EstudianteResponseDTO nuevoEstudiante = estudianteService.registrar(estudiante);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoEstudiante);
    }

    @GetMapping("/{id}")
    public ResponseEntity<EstudianteResponseDTO> buscarEstudiante(@PathVariable Long id) {
        EstudianteResponseDTO estudiante = estudianteService.buscar(id).orElse(null);

        if (estudiante != null) {
            return ResponseEntity.status(HttpStatus.FOUND).body(estudiante);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<EstudianteResponseDTO> actualizarEstudiante(
            @PathVariable Long id,
            @RequestBody EstudianteRequestDTO estudiante) {

        EstudianteResponseDTO estudianteActualizado =
                estudianteService.actualizar(id, estudiante).orElse(null);

        if (estudianteActualizado != null) {
            return ResponseEntity.status(HttpStatus.OK).body(estudianteActualizado);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarEstudiante(@PathVariable Long id) {
        boolean eliminado = estudianteService.eliminar(id);

        if (eliminado) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
}
