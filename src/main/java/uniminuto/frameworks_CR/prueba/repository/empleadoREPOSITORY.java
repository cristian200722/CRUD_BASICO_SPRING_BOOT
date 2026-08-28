package uniminuto.frameworks_CR.prueba.repository;



import uniminuto.frameworks_CR.prueba.entity.empleadoENTITY;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;


public interface  empleadoREPOSITORY extends JpaRepository<empleadoENTITY, Long> {
    List<empleadoENTITY> findByDepartamentoId(Long departamentoId);
}
