package org.example.cursosapi.service;

import org.example.cursosapi.DTO.CategoriaRequestDTO;
import org.example.cursosapi.DTO.CategoriaResponseDTO;
import org.example.cursosapi.entity.Categoria;
import org.example.cursosapi.repository.CategoriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class CategoriaService {
    @Autowired
    private CategoriaRepository categoriaRepository;

    public List<CategoriaResponseDTO> listar() {
        List<Categoria> categorias = categoriaRepository.findAll();
        List<CategoriaResponseDTO> categoriaDTO = new ArrayList<>();

        for(Categoria categoria : categorias){
            CategoriaResponseDTO categoriaResponseDTO = new CategoriaResponseDTO();

            categoriaResponseDTO.setId(categoria.getId());
            categoriaResponseDTO.setNombre(categoria.getNombre());
            categoriaResponseDTO.setDescripcion(categoria.getDescripcion());

            categoriaDTO.add(categoriaResponseDTO);
        }

        return categoriaDTO;
    }

    public CategoriaResponseDTO guardar(CategoriaRequestDTO categoriaRequestDTO) {
        Categoria categoria = new Categoria();
        categoria.setNombre(categoriaRequestDTO.getNombre());
        categoria.setDescripcion(categoriaRequestDTO.getDescripcion());
        categoriaRepository.save(categoria);

        CategoriaResponseDTO categoriaResponseDTO = new CategoriaResponseDTO();
        categoriaResponseDTO.setId(categoria.getId());
        categoriaResponseDTO.setNombre(categoriaRequestDTO.getNombre());
        categoriaResponseDTO.setDescripcion(categoriaRequestDTO.getDescripcion());

        return categoriaResponseDTO;
    }

    public Optional<CategoriaResponseDTO> buscar(Long id) {
        Optional<Categoria> optionalCategoria = categoriaRepository.findById(id);

        if(optionalCategoria.isPresent()){
            Categoria categoria = optionalCategoria.get();
            CategoriaResponseDTO categoriaResponseDTO = new CategoriaResponseDTO();
            categoriaResponseDTO.setId(categoria.getId());
            categoriaResponseDTO.setNombre(categoria.getNombre());
            categoriaResponseDTO.setDescripcion(categoria.getDescripcion());
            return Optional.of(categoriaResponseDTO);
        } else {
            return Optional.empty();
        }
    }

    public Optional<CategoriaResponseDTO> actualizar(Long id, CategoriaRequestDTO categoriaRequestDTO) {
        Optional<Categoria> optionalCategoria = categoriaRepository.findById(id);

        if(optionalCategoria.isPresent()){
            Categoria categoria = optionalCategoria.get();
            categoria.setNombre(categoriaRequestDTO.getNombre());
            categoria.setDescripcion(categoriaRequestDTO.getDescripcion());
            categoriaRepository.save(categoria);

            CategoriaResponseDTO categoriaResponseDTO = new CategoriaResponseDTO();
            categoriaResponseDTO.setId(categoria.getId());
            categoriaResponseDTO.setNombre(categoria.getNombre());
            categoriaResponseDTO.setDescripcion(categoria.getDescripcion());

            return Optional.of(categoriaResponseDTO);
        } else {
            return Optional.empty();
        }
    }

    public boolean eliminar(Long id) {
        Optional<Categoria> optionalCategoria = categoriaRepository.findById(id);

        if(optionalCategoria.isPresent()){
            categoriaRepository.deleteById(id);
            return true;
        } else {
            return false;
        }
    }
}