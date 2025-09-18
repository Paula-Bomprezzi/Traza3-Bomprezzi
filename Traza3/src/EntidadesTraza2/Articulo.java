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
public abstract class Articulo {
    protected String denominación;
    protected Double precioVenta;
    protected Long id;
    @Builder.Default
    private Set<Imagen> imagenes = new HashSet<>();
    private UnidadDeMedida unidadDeMedida;
}
