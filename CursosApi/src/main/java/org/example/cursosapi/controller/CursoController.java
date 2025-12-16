package org.example.cursosapi.controller;

import org.example.cursosapi.DTO.CursoRequestDTO;
import org.example.cursosapi.DTO.CursoResponseDTO;
import org.example.cursosapi.service.CursoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cursos")
public class CursoController {

    @Autowired
    private CursoService service;

    @GetMapping
    public ResponseEntity<List<CursoResponseDTO>> listarCursos() {
        List<CursoResponseDTO> cursos = service.listar();
        return ResponseEntity.status(HttpStatus.FOUND).body(cursos);
    }

    @PostMapping
    public ResponseEntity<CursoResponseDTO> guardarCurso(@RequestBody CursoRequestDTO curso) {
        CursoResponseDTO nuevoCurso = service.guardar(curso);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoCurso);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CursoResponseDTO> buscarCurso(@PathVariable Long id) {
        CursoResponseDTO curso = service.buscar(id).orElse(null);

        if (curso != null) {
            return ResponseEntity.status(HttpStatus.FOUND).body(curso);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<CursoResponseDTO> actualizarCurso(
            @PathVariable Long id,
            @RequestBody CursoRequestDTO curso) {

        CursoResponseDTO cursoActualizado = service.actualizar(id, curso).orElse(null);

        if (cursoActualizado != null) {
            return ResponseEntity.status(HttpStatus.OK).body(cursoActualizado);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarCurso(@PathVariable Long id) {
        boolean eliminado = service.eliminar(id);

        if (eliminado) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
}
