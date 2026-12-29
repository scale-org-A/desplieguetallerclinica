package com.jdc.clinicapi.entity;

import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.util.Objects;

@Entity
@Table(name = "agendas")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AgendaEntity {

    @EmbeddedId
    private AgendaId id;

    @ManyToOne
    @MapsId("idcita")
    @JoinColumn(name = "idcita")
    private CitaEntity cita;

    @ManyToOne
    @MapsId("idpaciente")
    @JoinColumn(name = "idpaciente")
    private PacienteEntity paciente;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Embeddable
    public static class AgendaId implements Serializable {
        private Long idcita;
        private Long idpaciente;

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof AgendaId that)) return false;
            return Objects.equals(idcita, that.idcita) &&
                    Objects.equals(idpaciente, that.idpaciente);
        }

        @Override
        public int hashCode() {
            return Objects.hash(idcita, idpaciente);
        }
    }
}
