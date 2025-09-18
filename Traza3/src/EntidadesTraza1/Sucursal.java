package EntidadesTraza1;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.time.LocalTime;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@SuperBuilder

public class Sucursal {

    private String nombre;
    private LocalTime horarioApertura;
    private LocalTime horarioCierre;
    private boolean es_Casa_Matriz;
    private Domicilio domicilioSucursal;
    private Long id;

    @Override
    public String toString() {
        return "Sucursal{ " + "\n" +
                "nombre= " + nombre + "\n" +
                "horarioApertura= " + horarioApertura + "\n" +
                "horarioCierre= " + horarioCierre + "\n" +
                "es_Casa_Matriz= " + es_Casa_Matriz + "\n" +
                "domicilioSucursal= " + domicilioSucursal + "\n" +
                '}';
    }
}
