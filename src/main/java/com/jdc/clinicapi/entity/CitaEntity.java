package com.jdc.clinicapi.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "citas")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CitaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idcita;

    private String titulo;
    private String nota;

    @Column(name = "fecha_cita")
    private LocalDate fechaCita;

    @Column(length = 500)
    private String sintomas;

    @Column(length = 500)
    private String medicamentos;

    private Integer tipocita;     // En tu diagrama aparece INT
    private Boolean antecedentes;

    @ManyToOne
    @JoinColumn(name = "idmedico")
    private MedicoEntity medico;

    @ManyToOne
    @JoinColumn(name = "idpago")
    private PagoEntity pago;

    @ManyToOne
    @JoinColumn(name = "idestatus")
    private EstatusEntity estatus;
}
