package com.frank.literalura.dto;

public record LibroDTO(
        Long id,
        String titulo,
        String idioma,
        Integer numeroDescargas,
        String autor
) {
}
