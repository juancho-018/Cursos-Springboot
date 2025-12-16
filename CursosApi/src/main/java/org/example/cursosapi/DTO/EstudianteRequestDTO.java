package org.example.cursosapi.DTO;

import java.util.List;

import lombok.Data;

@Data
public class EstudianteRequestDTO {
    private String nombre;
    private String email;
    private List<Long> cursosIds;
}
