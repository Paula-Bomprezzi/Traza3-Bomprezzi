package EntidadesTraza2;

import lombok.*;
import lombok.experimental.SuperBuilder;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@SuperBuilder
@ToString
public class UnidadDeMedida {
    private String denominación;
    private Long id;
}
