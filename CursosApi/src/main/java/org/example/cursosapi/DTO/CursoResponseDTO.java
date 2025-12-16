package org.example.cursosapi.DTO;

import lombok.Data;

@Data
public class CursoResponseDTO {
    private Long id;
    private String titulo;
    private String descripcion;
    private Long categoriaId;
}
