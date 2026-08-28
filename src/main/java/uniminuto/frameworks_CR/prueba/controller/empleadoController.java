package uniminuto.frameworks_CR.prueba.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import uniminuto.frameworks_CR.prueba.service.empleadoSERVICE;
import uniminuto.frameworks_CR.prueba.entity.empleadoENTITY;
import uniminuto.frameworks_CR.prueba.DTO.empleadoDTO;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/api/empleados")


public class empleadoController {
private final empleadoSERVICE empleadoService;

    public empleadoController(empleadoSERVICE empleadoService) {
        this.empleadoService = empleadoService;
    }

    @GetMapping("/departamento/{departamentoId}")
public List<empleadoENTITY> listarPorDepartamento(
        @PathVariable long departamentoId) {

    return empleadoService.listarPorDepartamento(departamentoId);
}

    @GetMapping
    public List<empleadoENTITY> listar() {
        return empleadoService.listar();
    }

    @GetMapping("/{id}")
    public empleadoENTITY buscarporId(@PathVariable long id) {
        return empleadoService.buscarporId(id);
    }

    @PostMapping
    public empleadoENTITY guardar(@RequestBody empleadoDTO empleadoDto) {
        return empleadoService.guardar(empleadoDto);
    }
    
}
