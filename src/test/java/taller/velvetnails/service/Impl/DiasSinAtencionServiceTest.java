package taller.velvetnails.service.Impl;

import org.junit.jupiter.api.Test;
import taller.velvetnails.repository.DiaSinAtencionRepository;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

class DiasSinAtencionServiceTest {

    @Test
    void replacesDatesWithSortedDistinctValues() {
        DiaSinAtencionRepository repository = mock(DiaSinAtencionRepository.class);
        DiasSinAtencionService service = new DiasSinAtencionService(repository);
        LocalDate primera = LocalDate.of(2030, 5, 20);
        LocalDate segunda = LocalDate.of(2030, 5, 21);

        List<LocalDate> resultado = service.reemplazarTodos(List.of(segunda, primera, segunda));

        assertEquals(List.of(primera, segunda), resultado);
        verify(repository).deleteAllInBatch();
        verify(repository).saveAll(anyList());
    }
}
