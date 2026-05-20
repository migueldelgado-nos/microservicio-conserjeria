package com.edificio.conserjeria.service;

import com.edificio.conserjeria.client.ReservaClient;
import com.edificio.conserjeria.model.Acceso;
import com.edificio.conserjeria.repository.AccesoRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AccesoService {

    private static final Logger logger = LoggerFactory.getLogger(AccesoService.class);

    private final AccesoRepository accesoRepository;
    private final ReservaClient reservaClient;

    //Listar
    public List<Acceso> listar() {
        logger.info("Mostrando accesos");
        return accesoRepository.findAll();
    }

    //Buscar por id
    public Acceso buscarPorId(Long id) {
        logger.info("Buscando acceso");
        return accesoRepository.findById(id).orElseThrow(() -> new RuntimeException("Acceso no encontrado"));
    }

    //Crear
    public Acceso crear(Acceso acceso) {
        logger.info("Registrando acceso");
        reservaClient.buscarDepartamento(acceso.getDepartamentoId());
        acceso.setFechaIngreso(LocalDateTime.now());
        return accesoRepository.save(acceso);
    }

    //Eliminar
    public void eliminar(Long id) {
        Acceso acceso = buscarPorId(id);
        accesoRepository.delete(acceso);
    }

}
