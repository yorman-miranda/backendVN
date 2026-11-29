package taller.velvetnails.service.Impl;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import taller.velvetnails.entity.DiaSinAtencion;
import taller.velvetnails.repository.DiaSinAtencionRepository;

import java.time.LocalDate;
import java.util.List;

@Service
public class DiasSinAtencionService {

    private final DiaSinAtencionRepository repository;

    public DiasSinAtencionService(DiaSinAtencionRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<LocalDate> obtenerTodos() {
        return repository.findAll(Sort.by(Sort.Direction.ASC, "fecha"))
                .stream()
                .map(DiaSinAtencion::getFecha)
                .toList();
    }

    @Transactional
    public List<LocalDate> reemplazarTodos(List<LocalDate> fechas) {
        List<LocalDate> ordenadas = fechas.stream().distinct().sorted().toList();
        repository.deleteAllInBatch();
        repository.saveAll(ordenadas.stream().map(DiaSinAtencion::new).toList());
        return ordenadas;
    }
}
