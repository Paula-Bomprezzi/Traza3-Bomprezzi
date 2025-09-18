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

public class Categoria {
    private String denominación;
    private Long id;
    @Builder.Default
    private Set<Articulo> articulos = new HashSet<>();
}
