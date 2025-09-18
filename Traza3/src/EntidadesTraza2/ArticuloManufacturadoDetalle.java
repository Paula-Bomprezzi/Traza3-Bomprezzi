package EntidadesTraza2;

import lombok.*;
import lombok.experimental.SuperBuilder;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@SuperBuilder
@ToString

public class ArticuloManufacturadoDetalle {
    private Integer cantidad;
    private Long id;
    private ArticuloInsumo insumoUsado;
}
