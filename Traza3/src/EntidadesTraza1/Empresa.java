package EntidadesTraza1;

import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.HashSet;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@SuperBuilder

public class Empresa {

    private String nombre;
    private String razonSocial;
    private Long cuil;
    private String logo;
    private Long id;
    @Builder.Default
    HashSet<Sucursal> sucursales = new HashSet<>();

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== EMPRESA ===\n");
        sb.append("Nombre: ").append(nombre).append("\n");
        sb.append("Razón Social: ").append(razonSocial).append("\n");
        sb.append("CUIT: ").append(cuil).append("\n");
        sb.append("Logo: ").append(logo).append("\n");
        sb.append("Sucursales (").append(sucursales.size()).append("):\n");
        
        if (sucursales.isEmpty()) {
            sb.append("  - No hay sucursales registradas\n");
        } else {
            int contador = 1;
            for (Sucursal sucursal : sucursales) {
                sb.append("  ").append(contador).append(". ").append(sucursal.getNombre())
                  .append(" - ").append(sucursal.getDomicilioSucursal().getCalle())
                  .append(" ").append(sucursal.getDomicilioSucursal().getNumero())
                  .append(", ").append(sucursal.getDomicilioSucursal().getLocalidad().getNombre())
                  .append(", ").append(sucursal.getDomicilioSucursal().getLocalidad().getProvincia().getNombre())
                  .append("\n");
                contador++;
            }
        }
        sb.append("===============");
        return sb.toString();
    }
}
