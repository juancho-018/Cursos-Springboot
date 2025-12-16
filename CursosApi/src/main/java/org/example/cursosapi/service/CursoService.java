package org.example.cursosapi.service;

import org.example.cursosapi.DTO.CursoRequestDTO;
import org.example.cursosapi.DTO.CursoResponseDTO;
import org.example.cursosapi.entity.Categoria;
import org.example.cursosapi.entity.Curso;
import org.example.cursosapi.repository.CategoriaRepository;
import org.example.cursosapi.repository.CursoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class CursoService {

    @Autowired
    private CursoRepository cursoRepository;

    @Autowired
    private CategoriaRepository categoriaRepository;

    public List<CursoResponseDTO> listar() {
        List<Curso> cursos = cursoRepository.findAll();
        List<CursoResponseDTO> cursoDTO = new ArrayList<>();

        for (Curso curso : cursos) {
            CursoResponseDTO dto = new CursoResponseDTO();
            dto.setId(curso.getId());
            dto.setTitulo(curso.getTitulo());
            dto.setDescripcion(curso.getDescripcion());
            dto.setCategoriaId(curso.getCategoria().getId());

            cursoDTO.add(dto);
        }

        return cursoDTO;
    }

    public CursoResponseDTO guardar(CursoRequestDTO cursoRequestDTO) {

        Categoria categoria = categoriaRepository.findById(
                cursoRequestDTO.getCategoriaId())
                .orElseThrow(() -> new RuntimeException("Error: La categoría asignada no existe."));

        Curso curso = new Curso();
        curso.setTitulo(cursoRequestDTO.getTitulo());
        curso.setDescripcion(cursoRequestDTO.getDescripcion());
        curso.setCategoria(categoria);

        Curso cursoGuardado = cursoRepository.save(curso);

        CursoResponseDTO response = new CursoResponseDTO();
        response.setId(cursoGuardado.getId());
        response.setTitulo(cursoGuardado.getTitulo());
        response.setDescripcion(cursoGuardado.getDescripcion());
        response.setCategoriaId(categoria.getId());

        return response;
    }

    public Optional<CursoResponseDTO> buscar(Long id) {
        Optional<Curso> optionalCurso = cursoRepository.findById(id);

        if (optionalCurso.isPresent()) {
            Curso curso = optionalCurso.get();
            CursoResponseDTO dto = new CursoResponseDTO();
            dto.setId(curso.getId());
            dto.setTitulo(curso.getTitulo());
            dto.setDescripcion(curso.getDescripcion());
            dto.setCategoriaId(curso.getCategoria().getId());

            return Optional.of(dto);
        } else {
            return Optional.empty();
        }
    }

    public Optional<CursoResponseDTO> actualizar(Long id, CursoRequestDTO cursoRequestDTO) {

        Optional<Curso> optionalCurso = cursoRepository.findById(id);
        Optional<Categoria> optionalCategoria = categoriaRepository.findById(cursoRequestDTO.getCategoriaId());

        if (optionalCurso.isPresent() && optionalCategoria.isPresent()) {

            Curso curso = optionalCurso.get();
            curso.setTitulo(cursoRequestDTO.getTitulo());
            curso.setDescripcion(cursoRequestDTO.getDescripcion());
            curso.setCategoria(optionalCategoria.get());

            cursoRepository.save(curso);

            CursoResponseDTO dto = new CursoResponseDTO();
            dto.setId(curso.getId());
            dto.setTitulo(curso.getTitulo());
            dto.setDescripcion(curso.getDescripcion());
            dto.setCategoriaId(curso.getCategoria().getId());

            return Optional.of(dto);
        } else {
            return Optional.empty();
        }
    }

    public boolean eliminar(Long id) {
        Optional<Curso> optionalCurso = cursoRepository.findById(id);

        if (optionalCurso.isPresent()) {
            cursoRepository.deleteById(id);
            return true;
        } else {
            return false;
        }
    }
}
