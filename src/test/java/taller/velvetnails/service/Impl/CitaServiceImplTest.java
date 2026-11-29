package taller.velvetnails.service.Impl;

import org.junit.jupiter.api.Test;
import taller.velvetnails.entity.Cita;
import taller.velvetnails.exception.ModificacionCitaFueraDePlazoException;
import taller.velvetnails.exception.ExistFechaAndHora;
import taller.velvetnails.exception.fechaIvalida;
import taller.velvetnails.repository.CitaRepository;

import java.sql.Date;
import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class CitaServiceImplTest {

    private final CitaServiceImpl service = new CitaServiceImpl(null, null, null);

    @Test
    void requiresAtLeast24HoursOfNoticeWhenBooking() {
        LocalDateTime inicioCita = LocalDateTime.of(2026, 11, 28, 10, 0);

        assertThrows(
                fechaIvalida.class,
                () -> service.validarAnticipacionAgendamiento(inicioCita, inicioCita.minusHours(23))
        );
        assertDoesNotThrow(
                () -> service.validarAnticipacionAgendamiento(inicioCita, inicioCita.minusHours(24))
        );
    }

    @Test
    void permitsModificationAtLeast24HoursBeforeAppointment() {
        LocalDateTime now = LocalDateTime.of(2026, 11, 17, 10, 0);
        Cita cita = citaPara(now.plusHours(24));

        assertDoesNotThrow(() -> service.validarAnticipacion(cita, now.plusHours(24), now));
    }

    @Test
    void rejectsModificationLessThan24HoursBeforeAppointment() {
        LocalDateTime now = LocalDateTime.of(2026, 11, 17, 10, 0);
        Cita cita = citaPara(now.plusHours(23).plusMinutes(59));

        assertThrows(
                ModificacionCitaFueraDePlazoException.class,
                () -> service.validarAnticipacion(cita, now.plusHours(48), now)
        );
    }

    @Test
    void rejectsModificationOfAnAppointmentThatHasAlreadyPassed() {
        LocalDateTime now = LocalDateTime.of(2026, 11, 17, 10, 0);
        Cita cita = citaPara(now.minusHours(1));

        assertThrows(
                ModificacionCitaFueraDePlazoException.class,
                () -> service.validarAnticipacion(cita, now.plusHours(48), now)
        );
    }

    @Test
    void rejectsMovingAppointmentToWithin24Hours() {
        LocalDateTime now = LocalDateTime.of(2026, 11, 17, 10, 0);
        Cita cita = citaPara(now.plusHours(48));

        assertThrows(
                ModificacionCitaFueraDePlazoException.class,
                () -> service.validarAnticipacion(cita, now.plusHours(23), now)
        );
    }

    @Test
    void allowsThreeHourAppointmentsAtAnyStartTimeThatEndsBySeventeen() {
        Date fecha = Date.valueOf("2027-05-20");
        CitaServiceImpl service = serviceConCitas(fecha, List.of());

        assertDoesNotThrow(() -> service.validarCupo(fecha, 8, 3, null));
        assertDoesNotThrow(() -> service.validarCupo(fecha, 9, 3, null));
        assertDoesNotThrow(() -> service.validarCupo(fecha, 14, 3, null));

        assertThrows(
                ExistFechaAndHora.class,
                () -> service.validarCupo(fecha, 15, 3, null)
        );
        assertThrows(
                ExistFechaAndHora.class,
                () -> service.validarCupo(fecha, 16, 2, null)
        );
    }

    @Test
    void allowsOnlyOneThreeHourAppointmentPerDay() {
        Date fecha = Date.valueOf("2027-05-20");
        CitaServiceImpl service = serviceConCitas(fecha, List.of(new Cita(fecha, 8, 3)));

        ExistFechaAndHora error = assertThrows(
                ExistFechaAndHora.class,
                () -> service.validarCupo(fecha, 16, 3, null)
        );
        assertTrue(error.getMessage().contains("Solo se permite una cita de 3 horas"));
    }

    @Test
    void capsTheDayAtFiveActiveAppointments() {
        Date fecha = Date.valueOf("2027-05-20");
        List<Cita> citas = List.of(
                new Cita(fecha, 8, 2),
                new Cita(fecha, 8, 2),
                new Cita(fecha, 8, 2),
                new Cita(fecha, 8, 2),
                new Cita(fecha, 8, 2)
        );
        CitaServiceImpl service = serviceConCitas(fecha, citas);

        ExistFechaAndHora error = assertThrows(
                ExistFechaAndHora.class,
                () -> service.validarCupo(fecha, 10, 2, null)
        );
        assertTrue(error.getMessage().contains("No se permiten más de 5 citas"));
    }

    private CitaServiceImpl serviceConCitas(Date fecha, List<Cita> citas) {
        CitaRepository repository = mock(CitaRepository.class);
        when(repository.findByFechaCita(fecha)).thenReturn(citas);
        return new CitaServiceImpl(null, repository, null);
    }

    private Cita citaPara(LocalDateTime inicio) {
        Cita cita = new Cita();
        cita.setFechaCita(Date.valueOf(inicio.toLocalDate()));
        cita.setHoraCita(inicio.getHour());
        return cita;
    }
}
