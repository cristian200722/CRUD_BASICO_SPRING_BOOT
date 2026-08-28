package uniminuto.frameworks_CR.prueba.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import uniminuto.frameworks_CR.prueba.entity.departamentoENTITY;
import uniminuto.frameworks_CR.prueba.service.departamentoSERVICE;

@RestController
@RequestMapping("/api/departamentos")
public class departamentoController {

    private final departamentoSERVICE departamentoService;

    public departamentoController(departamentoSERVICE departamentoService) {
        this.departamentoService = departamentoService;
    }

    @GetMapping
    public List<departamentoENTITY> listar() {
        return departamentoService.listar();
    }

    @GetMapping("/{id}")
    public departamentoENTITY buscarPorId(@PathVariable long id) {
        return departamentoService.buscarporId(id);
    }

    @PostMapping
    public departamentoENTITY guardar(@RequestBody departamentoENTITY departamento) {
        return departamentoService.guardar(departamento);
    }
}