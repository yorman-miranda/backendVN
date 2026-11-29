package taller.velvetnails.dto;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CitaRequestDTOTest {

    @Test
    void acceptsAppointmentsStartingAtFivePm() {
        assertTrue(violacionesParaHora(17).isEmpty());
    }

    @Test
    void rejectsAppointmentsStartingAfterFivePm() {
        assertTrue(violacionesParaHora(18).stream()
                .anyMatch(violacion -> "horaCita".equals(violacion.getPropertyPath().toString())));
    }

    private Set<ConstraintViolation<CitaRequestDTO>> violacionesParaHora(int hora) {
        CitaRequestDTO request = new CitaRequestDTO(20, 5, 2027, hora, 3, 1L);
        try (ValidatorFactory factory = Validation.buildDefaultValidatorFactory()) {
            Validator validator = factory.getValidator();
            return validator.validate(request);
        }
    }
}
