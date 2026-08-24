package uniminuto.frameworks_CR.prueba.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class empleadoDTO {
    private String nombre;
    private String cargo;
    private double salario;
    private long departamentoId;
}
