package taller.velvetnails.controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import taller.velvetnails.service.Impl.DiasSinAtencionService;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/agenda/dias-cerrados")
public class DiasSinAtencionController {

    private final DiasSinAtencionService service;

    public DiasSinAtencionController(DiasSinAtencionService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<LocalDate>> obtenerTodos() {
        return ResponseEntity.ok(service.obtenerTodos());
    }

    @PutMapping
    public ResponseEntity<List<LocalDate>> reemplazarTodos(
            @Valid @RequestBody List<@NotNull LocalDate> fechas
    ) {
        return ResponseEntity.ok(service.reemplazarTodos(fechas));
    }
}
