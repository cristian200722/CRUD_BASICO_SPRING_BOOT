package uniminuto.frameworks_CR.prueba.service;
import  java.util.List;

import org.springframework.stereotype.Service;
import uniminuto.frameworks_CR.prueba.repository.departamentoREPOSITORY;
import uniminuto.frameworks_CR.prueba.entity.departamentoENTITY;
@Service

public class departamentoSERVICE {
    private final departamentoREPOSITORY departamentoRepository;

    public departamentoSERVICE(departamentoREPOSITORY departamentoRepository) {
        this.departamentoRepository = departamentoRepository;
    }

public List<departamentoENTITY>listar() {
        return departamentoRepository.findAll();
    }
public departamentoENTITY buscarporId(long id) {
        return departamentoRepository.findById(id).orElseThrow(() -> new RuntimeException("Departamento no encontrado con id: " + id));

    }
    public departamentoENTITY guardar(departamentoENTITY departamento) {
        return departamentoRepository.save(departamento);
    }
}
