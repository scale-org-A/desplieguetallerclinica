package com.jdc.clinicapi.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "medicos")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MedicoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idmedico;

    private String nombres;
    private String primerApellido;
    private String segundoApellido;
    private Integer genero; // 0/1 u otro código
    private String email;
    private String telefono;

    @ManyToOne
    @JoinColumn(name = "idcategoria")
    private CategoriaEntity categoria;
}
