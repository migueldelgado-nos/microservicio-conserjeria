package com.edificio.conserjeria.service;

import com.edificio.conserjeria.client.ReservaClient;
import com.edificio.conserjeria.model.Acceso;
import com.edificio.conserjeria.repository.AccesoRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.List;
import net.datafaker.Faker;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AccesoServiceTest {

    private final Faker faker = new Faker();

    @Mock
    private AccesoRepository accesoRepository;

    @Mock
    private ReservaClient reservaClient;

    @InjectMocks
    private AccesoService accesoService;

    @Test
    void buscarPorId_deberiaRetornarAcceso() {

        Acceso acceso = new Acceso();
        acceso.setId(1L);

        when(accesoRepository.findById(1L))
                .thenReturn(Optional.of(acceso));

        Acceso resultado = accesoService.buscarPorId(1L);

        assertNotNull(resultado);
        assertEquals(1L, resultado.getId());
    }

    @Test
    void buscarPorId_deberiaLanzarErrorSiNoExiste() {

        when(accesoRepository.findById(99L))
                .thenReturn(Optional.empty());

        RuntimeException error = assertThrows(RuntimeException.class,
                () -> accesoService.buscarPorId(99L));

        assertEquals("Acceso no encontrado", error.getMessage());
    }

    @Test
    void crear_deberiaGuardarAcceso() {

        Acceso acceso = new Acceso();
        acceso.setNombrePersona(faker.name().fullName());
        acceso.setDepartamentoId(1L);

        when(reservaClient.buscarDepartamento(1L))
                .thenReturn(null);

        when(accesoRepository.save(any(Acceso.class)))
                .thenAnswer(i -> i.getArgument(0));

        Acceso resultado = accesoService.crear(acceso);

        assertNotNull(resultado);
        assertNotNull(resultado.getFechaIngreso());

        verify(reservaClient).buscarDepartamento(1L);
        verify(accesoRepository).save(any(Acceso.class));
    }

    @Test
    void eliminar_deberiaEliminarAcceso() {

        Acceso acceso = new Acceso();
        acceso.setId(1L);

        when(accesoRepository.findById(1L))
                .thenReturn(Optional.of(acceso));

        accesoService.eliminar(1L);

        verify(accesoRepository).delete(acceso);
    }

    @Test
    void listar_deberiaRetornarAccesos() {

        Acceso acceso = new Acceso();
        acceso.setId(1L);

        when(accesoRepository.findAll())
                .thenReturn(List.of(acceso));

        List<Acceso> resultado = accesoService.listar();

        assertEquals(1, resultado.size());
        verify(accesoRepository, times(1)).findAll();
    }

    @Test
    void crear_deberiaLanzarErrorSiFallaReservaClient() {

        Acceso acceso = new Acceso();
        acceso.setDepartamentoId(999L);

        when(reservaClient.buscarDepartamento(999L))
                .thenThrow(new RuntimeException("Departamento no encontrado"));

        RuntimeException error = assertThrows(RuntimeException.class, () -> {
            accesoService.crear(acceso);
        });

        assertEquals("Departamento no encontrado", error.getMessage());

        verify(reservaClient, times(1)).buscarDepartamento(999L);
        verify(accesoRepository, never()).save(any(Acceso.class));
    }
}