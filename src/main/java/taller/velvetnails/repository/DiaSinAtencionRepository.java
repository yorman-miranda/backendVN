package taller.velvetnails.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import taller.velvetnails.entity.DiaSinAtencion;

import java.time.LocalDate;

@Repository
public interface DiaSinAtencionRepository extends JpaRepository<DiaSinAtencion, LocalDate> {
}
