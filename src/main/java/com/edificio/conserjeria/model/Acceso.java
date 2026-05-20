package com.edificio.conserjeria.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Acceso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre es obligatorio")
    private String nombrePersona;

    @NotNull(message = "El tipo de acceso es obligatorio")
    @Enumerated(EnumType.STRING)
    private TipoAcceso tipoAcceso;

    @NotNull(message = "El departamento es obligatorio")
    private Long departamentoId;

    private LocalDateTime fechaIngreso;

}
