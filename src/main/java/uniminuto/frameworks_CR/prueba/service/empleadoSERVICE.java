package uniminuto.frameworks_CR.prueba.service;
 import uniminuto.frameworks_CR.prueba.repository.empleadoREPOSITORY;
 import java.util.List;
import org.springframework.stereotype.Service;

import uniminuto.frameworks_CR.prueba.DTO.empleadoDTO;
import uniminuto.frameworks_CR.prueba.entity.departamentoENTITY;
import uniminuto.frameworks_CR.prueba.entity.empleadoENTITY;
import uniminuto.frameworks_CR.prueba.repository.departamentoREPOSITORY;
@Service
public class empleadoSERVICE {
    private final empleadoREPOSITORY empleadoRepository;
    private final departamentoREPOSITORY departamentoRepository;
    public empleadoSERVICE(empleadoREPOSITORY empleadoRepository, departamentoREPOSITORY departamentoRepository) {
        this.empleadoRepository = empleadoRepository;
        this.departamentoRepository = departamentoRepository;
    }
    public List<empleadoENTITY> listar() {
        return empleadoRepository.findAll();
    }
    public empleadoENTITY buscarporId(long id) {
        return empleadoRepository.findById(id).orElseThrow(() -> new RuntimeException("Empleado no encontrado con id: " + id));
    }

    public List<empleadoENTITY> listarPorDepartamento(long departamentoId) {
    return empleadoRepository.findByDepartamentoId(departamentoId);
    }
    public empleadoENTITY guardar(empleadoDTO empleadoDto) {
        departamentoENTITY departamento = departamentoRepository.findById(empleadoDto.getDepartamentoId()).orElseThrow(() -> new RuntimeException("Departamento no encontrado con id: " ));
        empleadoENTITY empleado = new empleadoENTITY();
        empleado.setNombre(empleadoDto.getNombre());
        empleado.setCargo(empleadoDto.getCargo());
        empleado.setSalario(empleadoDto.getSalario());
        empleado.setDepartamento(departamento);
        return empleadoRepository.save(empleado);
    }
    
}
