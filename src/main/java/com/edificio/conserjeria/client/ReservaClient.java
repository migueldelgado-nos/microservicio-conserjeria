package com.edificio.conserjeria.client;

import com.edificio.conserjeria.dto.DepartamentoDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "reservas", url = "http://localhost:8082")
public interface ReservaClient {

    @GetMapping("/api/departamentos/{id}")
    DepartamentoDto buscarDepartamento(@PathVariable Long id);

}
