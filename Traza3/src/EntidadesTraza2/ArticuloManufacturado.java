package EntidadesTraza2;

import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.HashSet;
import java.util.Set;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@SuperBuilder
@ToString

public class ArticuloManufacturado extends Articulo{

    private String descripción;
    private Integer tiempoEstimadoMinutos;
    private String preparación;

    @Builder.Default
    private Set<ArticuloManufacturadoDetalle> articuloManufacturadoDetalles = new HashSet<>();

    // Inicializar el tipo de artículo usando @Builder.Default
    @Builder.Default
    private String tipoArticulo = "MANUFACTURADO";
}
