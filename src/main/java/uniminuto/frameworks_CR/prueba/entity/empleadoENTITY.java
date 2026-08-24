package uniminuto.frameworks_CR.prueba.entity;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Data
@Entity
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor

public class empleadoENTITY {
    @Id
 @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;
    private String nombre;
    private String cargo;
    private double salario;


    @ManyToOne
    @JoinColumn(name = "departamento_id")
    private departamentoENTITY departamento;
    
}
