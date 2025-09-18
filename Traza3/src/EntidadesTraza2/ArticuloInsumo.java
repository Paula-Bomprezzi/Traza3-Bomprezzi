package EntidadesTraza2;

import lombok.*;
import lombok.experimental.SuperBuilder;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@SuperBuilder
@ToString

public class ArticuloInsumo extends Articulo {

    private Double precioCompra;
    private  Integer stockActual;
    private Integer stockMaximo;
    private Boolean esParaElaborar;

    // Inicializar el tipo de artículo usando @Builder.Default
    @Builder.Default
    private String tipoArticulo = "INSUMO";
}
