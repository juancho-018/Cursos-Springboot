package org.example.cursosapi.DTO;

import lombok.Data;

@Data
public class CursoRequestDTO {
    private String titulo;
    private String descripcion;
    private Long categoriaId;
}
