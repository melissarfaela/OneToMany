package com.centroweg.OneToMany.dto.curso;

public record CursoResposta(
        Long id,
        String nomeCurso,
        Long idProfessor,
        String nomeProfessor
) {
}
