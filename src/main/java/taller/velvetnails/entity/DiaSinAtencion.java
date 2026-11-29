package taller.velvetnails.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.LocalDate;

@Entity
@Table(name = "dia_sin_atencion")
public class DiaSinAtencion {

    @Id
    @Column(name = "fecha", nullable = false)
    private LocalDate fecha;

    protected DiaSinAtencion() {
    }

    public DiaSinAtencion(LocalDate fecha) {
        this.fecha = fecha;
    }

    public LocalDate getFecha() {
        return fecha;
    }
}
