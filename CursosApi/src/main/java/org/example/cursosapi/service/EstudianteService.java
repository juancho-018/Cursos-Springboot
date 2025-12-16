package org.example.cursosapi.service;

import org.example.cursosapi.DTO.EstudianteRequestDTO;
import org.example.cursosapi.DTO.EstudianteResponseDTO;
import org.example.cursosapi.entity.Curso;
import org.example.cursosapi.entity.Estudiante;
import org.example.cursosapi.repository.CursoRepository;
import org.example.cursosapi.repository.EstudianteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class EstudianteService {

    @Autowired
    private EstudianteRepository estudianteRepository;

    @Autowired
    private CursoRepository cursoRepository;

    public EstudianteResponseDTO registrar(EstudianteRequestDTO estudianteRequestDTO) {

        if (estudianteRepository.existsByEmail(estudianteRequestDTO.getEmail())) {
            throw new RuntimeException("Error: El email ya está registrado.");
        }

        List<Curso> cursos = new ArrayList<>();

        if (estudianteRequestDTO.getCursosIds() != null) {
            for (Long cursoId : estudianteRequestDTO.getCursosIds()) {
                Optional<Curso> optionalCurso = cursoRepository.findById(cursoId);
                if (optionalCurso.isPresent()) {
                    cursos.add(optionalCurso.get());
                } else {
                    throw new RuntimeException("Error: Uno de los cursos no existe.");
                }
            }
        }

        Estudiante estudiante = new Estudiante();
        estudiante.setNombre(estudianteRequestDTO.getNombre());
        estudiante.setEmail(estudianteRequestDTO.getEmail());
        estudiante.setCursos(cursos);

        estudianteRepository.save(estudiante);

        EstudianteResponseDTO responseDTO = new EstudianteResponseDTO();
        responseDTO.setId(estudiante.getId());
        responseDTO.setNombre(estudiante.getNombre());
        responseDTO.setEmail(estudiante.getEmail());

        List<Long> cursosIds = new ArrayList<>();
        for (Curso c : cursos) {
            cursosIds.add(c.getId());
        }
        responseDTO.setCursosIds(cursosIds);

        return responseDTO;
    }

    public List<EstudianteResponseDTO> listar() {
        List<Estudiante> estudiantes = estudianteRepository.findAll();
        List<EstudianteResponseDTO> estudiantesDTO = new ArrayList<>();

        for (Estudiante est : estudiantes) {
            EstudianteResponseDTO dto = new EstudianteResponseDTO();
            dto.setId(est.getId());
            dto.setNombre(est.getNombre());
            dto.setEmail(est.getEmail());

            List<Long> cursosIds = new ArrayList<>();
            for (Curso c : est.getCursos()) {
                cursosIds.add(c.getId());
            }
            dto.setCursosIds(cursosIds);

            estudiantesDTO.add(dto);
        }

        return estudiantesDTO;
    }

    public Optional<EstudianteResponseDTO> buscar(Long id) {
        Optional<Estudiante> optionalEstudiante = estudianteRepository.findById(id);

        if (optionalEstudiante.isPresent()) {
            Estudiante est = optionalEstudiante.get();
            EstudianteResponseDTO dto = new EstudianteResponseDTO();
            dto.setId(est.getId());
            dto.setNombre(est.getNombre());
            dto.setEmail(est.getEmail());

            List<Long> cursosIds = new ArrayList<>();
            for (Curso c : est.getCursos()) {
                cursosIds.add(c.getId());
            }
            dto.setCursosIds(cursosIds);

            return Optional.of(dto);
        } else {
            return Optional.empty();
        }
    }

    public Optional<EstudianteResponseDTO> actualizar(Long id, EstudianteRequestDTO estudianteRequestDTO) {

        Optional<Estudiante> optionalEstudiante = estudianteRepository.findById(id);

        if (optionalEstudiante.isPresent()) {

            Estudiante estudiante = optionalEstudiante.get();

            if (!estudiante.getEmail().equals(estudianteRequestDTO.getEmail())
                    && estudianteRepository.existsByEmail(estudianteRequestDTO.getEmail())) {
                throw new RuntimeException("Error: El email ya está registrado.");
            }

            List<Curso> cursos = new ArrayList<>();

            if (estudianteRequestDTO.getCursosIds() != null) {
                for (Long cursoId : estudianteRequestDTO.getCursosIds()) {
                    Optional<Curso> optionalCurso = cursoRepository.findById(cursoId);
                    if (optionalCurso.isPresent()) {
                        cursos.add(optionalCurso.get());
                    } else {
                        throw new RuntimeException("Error: Uno de los cursos no existe.");
                    }
                }
            }

            estudiante.setNombre(estudianteRequestDTO.getNombre());
            estudiante.setEmail(estudianteRequestDTO.getEmail());
            estudiante.setCursos(cursos);

            estudianteRepository.save(estudiante);

            EstudianteResponseDTO dto = new EstudianteResponseDTO();
            dto.setId(estudiante.getId());
            dto.setNombre(estudiante.getNombre());
            dto.setEmail(estudiante.getEmail());

            List<Long> cursosIds = new ArrayList<>();
            for (Curso c : cursos) {
                cursosIds.add(c.getId());
            }
            dto.setCursosIds(cursosIds);

            return Optional.of(dto);
        } else {
            return Optional.empty();
        }
    }

    public boolean eliminar(Long id) {
        Optional<Estudiante> optionalEstudiante = estudianteRepository.findById(id);

        if (optionalEstudiante.isPresent()) {
            estudianteRepository.deleteById(id);
            return true;
        } else {
            return false;
        }
    }

    public List<Curso> obtenerCursosPorEstudiante(Long id) {
        Estudiante estudiante = estudianteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Estudiante no encontrado"));
        return estudiante.getCursos();
    }
}
