package EntidadIntermedia;

import EntidadesTraza1.Sucursal;
import EntidadesTraza2.Articulo;
import lombok.*;
import lombok.experimental.SuperBuilder;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@SuperBuilder
@ToString
public class SucursalArticulo {
    private Long id;
    private Sucursal sucursal;
    private Articulo articulo;
    private Double precioArtEnSucursal;
    private Integer stockDisponible;
    
    // Constructor adicional para facilitar la creación
    public SucursalArticulo(Sucursal sucursal, Articulo articulo, Double precio, Integer stock) {
        this.sucursal = sucursal;
        this.articulo = articulo;
        this.precioArtEnSucursal = precio;
        this.stockDisponible = stock;
    }


}
