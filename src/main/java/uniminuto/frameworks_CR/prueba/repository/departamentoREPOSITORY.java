package uniminuto.frameworks_CR.prueba.repository;
import uniminuto.frameworks_CR.prueba.entity.departamentoENTITY;
import org.springframework.data.jpa.repository.JpaRepository;
public interface departamentoREPOSITORY extends JpaRepository<departamentoENTITY, Long> {
    
}
