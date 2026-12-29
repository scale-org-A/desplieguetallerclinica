package com.jdc.clinicapi.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "pacientes")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PacienteEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idpaciente;

    private String nombres;
    private String primerApellido;
    private String segundoApellido;
    private String documento;
    private LocalDate fechaNacimiento;

    @Column(length = 500)
    private String medicamentos;

    @Column(length = 500)
    private String alergias;

    @ManyToOne
    @JoinColumn(name = "idusuario")
    private UsuarioEntity usuario;
}
