package baozi_store.model;
import jakarta.persistence.*;
import lombok.Data;
@Entity
@Data
public class Pedido {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long clienteId;
    private Long produtoId;
    private Integer quantidade;
}