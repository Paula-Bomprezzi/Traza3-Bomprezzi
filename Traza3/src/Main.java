import java.time.LocalTime;
import java.util.HashSet;
import java.util.Set;
import java.util.List;
import java.util.ArrayList;
import java.util.Optional;
import EntidadesTraza1.*;
import EntidadesTraza2.*;
import EntidadIntermedia.SucursalArticulo;
import Repositorio.InMemoryRepository;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //Creo un repo de empresas
        InMemoryRepository<Empresa> empresaRepository = new InMemoryRepository<>();
        
        //Creo un repo de sucursales
        InMemoryRepository<Sucursal> sucursalRepository = new InMemoryRepository<>();


        //Crear un país ( Argentina).

        Pais argentina = Pais.builder() //creo un objeto builder que luegos e copia a Pais
                .nombre("Argentina")
                .build();

        //Crear una provincia relacionarla con el país (Buenos Aires).

        Provincia buenosAires = Provincia.builder()
                .nombre("Buenos Aires")
                .pais(argentina)
                .build();
        //Crear 1 localidad de Buenos Aires, estableciendo su relación ( Caba ).

        Localidad caba = Localidad.builder()
                .nombre("CABA")
                .provincia(buenosAires)
                .build();

        //Crear un domicilio para Caba

        Domicilio dom1 = Domicilio.builder()
                .numero(123)
                .cp(321)
                .calle("Main")
                .localidad(caba)
                .build();

        //Crear otra localidad de Buenos Aires, estableciendo su relación ( La Plata ).
        Localidad laPlata = Localidad.builder()
                .nombre("La Plata")
                .provincia(buenosAires)
                .build();

        //Crear un domicilio para La Plata
        Domicilio dom2 = Domicilio.builder()
                .numero(456)
                .cp(1900)
                .calle("Avenida 7")
                .localidad(laPlata)
                .build();

        //Crear otra provincia relacionarla con el país (Córdoba).
        Provincia cordoba = Provincia.builder()
                .nombre("Córdoba")
                .pais(argentina)
                .build();

        //Crear 1 localidad de Córdoba, estableciendo su relación ( Córdoba Capital ).
        Localidad cordobaCapital = Localidad.builder()
                .nombre("Córdoba Capital")
                .provincia(cordoba)
                .build();

        //Crear un domicilio para Córdoba Capital.
        Domicilio dom3 = Domicilio.builder()
                .numero(789)
                .cp(5000)
                .calle("San Martín")
                .localidad(cordobaCapital)
                .build();

        //Crear otra localidad de Córdoba, estableciendo su relación ( Villa Carlos Paz ).
        Localidad villaCarlosPaz = Localidad.builder()
                .nombre("Villa Carlos Paz")
                .provincia(cordoba)
                .build();

        //Crear un domicilio para Villa Carlos Paz.
        Domicilio dom4 = Domicilio.builder()
                .numero(321)
                .cp(5152)
                .calle("Av. San Martín")
                .localidad(villaCarlosPaz)
                .build();

        //Crear la Sucursal1 y relacionarla con el domicilio de Caba.
        Sucursal sucursal1 = Sucursal.builder()
                .nombre("Sucursal1")
                .horarioApertura(java.time.LocalTime.of(9, 0))
                .horarioCierre(java.time.LocalTime.of(18, 0))
                .es_Casa_Matriz(true)
                .domicilioSucursal(dom1)
                .build();

        //Crear la Sucursal2 y relacionarla con el domicilio de La Plata.
        Sucursal sucursal2 = Sucursal.builder()
                .nombre("Sucursal2")
                .horarioApertura(java.time.LocalTime.of(9, 0))
                .horarioCierre(java.time.LocalTime.of(18, 0))
                .es_Casa_Matriz(false)
                .domicilioSucursal(dom2)
                .build();

        //Crear la Sucursal3 y relacionarla con el domicilio de Córdoba Capital.
        Sucursal sucursal3 = Sucursal.builder()
                .nombre("Sucursal3")
                .horarioApertura(java.time.LocalTime.of(9, 0))
                .horarioCierre(java.time.LocalTime.of(18, 0))
                .es_Casa_Matriz(false)
                .domicilioSucursal(dom3)
                .build();

        //Crear la Sucursal4 y relacionarla con el domicilio de Villa Carlos Paz.
        Sucursal sucursal4 = Sucursal.builder()
                .nombre("Sucursal4")
                .horarioApertura(java.time.LocalTime.of(9, 0))
                .horarioCierre(java.time.LocalTime.of(18, 0))
                .es_Casa_Matriz(false)
                .domicilioSucursal(dom4)
                .build();

        //Crear la Empresa1 y relacionarlas con la sucursal 1 y 2.
        Empresa empresa1 = Empresa.builder()
                .nombre("Empresa1")
                .razonSocial("Empresa 1 S.A.")
                .cuil(20123456789L)
                .logo("logo1.png")
                .build();

        empresa1.getSucursales().add(sucursal1);
        empresa1.getSucursales().add(sucursal2);

        //Crear la Empresa2 y relacionarla con la sucursal 3 y 4.
        Empresa empresa2 = Empresa.builder()
                .nombre("Empresa2")
                .razonSocial("Empresa 2 S.A.")
                .cuil(20987654321L)
                .logo("logo2.png")
                .build();

        empresa2.getSucursales().add(sucursal3);
        empresa2.getSucursales().add(sucursal4);

        //Agregar las empresas al repositorio
        empresaRepository.save(empresa1);
        empresaRepository.save(empresa2);
        
        //Agregar todas las sucursales al repositorio
        sucursalRepository.save(sucursal1);
        sucursalRepository.save(sucursal2);
        sucursalRepository.save(sucursal3);
        sucursalRepository.save(sucursal4);

        //Mostrar información de las empresas creadas
        System.out.println("Empresas creadas:");
        System.out.println(empresa1);
        System.out.println(empresa2);



        //OBJETOS TRAZA 2
        // Crear instancia del repositorio de categorías
        InMemoryRepository<Categoria> categoriaRepository = new InMemoryRepository<>();
        // Repositorio de Artículos (tanto insumos como manufacturados)
        InMemoryRepository<ArticuloInsumo> articuloInsumoRepository = new InMemoryRepository<>();
        InMemoryRepository<ArticuloManufacturado> articuloManufacturadoRepository = new InMemoryRepository<>();
        
        // Repositorio para la relación Sucursal-Articulo
        InMemoryRepository<SucursalArticulo> sucursalArticuloRepository = new InMemoryRepository<>();

        // Crear las categorías
        Categoria categoriaPizzas = Categoria.builder()
                .id(1L)
                .denominación("Pizzas")
                .build();

        Categoria categoriaSandwich = Categoria.builder()
                .id(2L)
                .denominación("Sandwich")
                .build();

        Categoria categoriaLomos = Categoria.builder()
                .id(3L)
                .denominación("Lomos")
                .build();

        Categoria categoriaInsumos = Categoria.builder()
                .id(4L)
                .denominación("Insumos")
                .build();

        // Guardar las categorías en el repositorio
        categoriaRepository.save(categoriaPizzas);
        categoriaRepository.save(categoriaSandwich);
        categoriaRepository.save(categoriaLomos);
        categoriaRepository.save(categoriaInsumos);

        // Crear las unidades de medida
        UnidadDeMedida kilogramos = UnidadDeMedida.builder()
                .id(1L)
                .denominación("Kilogramos")
                .build();

        UnidadDeMedida litros = UnidadDeMedida.builder()
                .id(2L)
                .denominación("Litros")
                .build();

        UnidadDeMedida gramos = UnidadDeMedida.builder()
                .id(3L)
                .denominación("Gramos")
                .build();

        // Crear los artículos insumos
        ArticuloInsumo sal = ArticuloInsumo.builder()
                .id(1L)
                .denominación("Sal")
                .precioVenta(50.0)
                .precioCompra(30.0)
                .stockActual(100)
                .stockMaximo(200)
                .esParaElaborar(true)
                .unidadDeMedida(gramos)
                .build();

        ArticuloInsumo aceite = ArticuloInsumo.builder()
                .id(2L)
                .denominación("Aceite")
                .precioVenta(120.0)
                .precioCompra(80.0)
                .stockActual(50)
                .stockMaximo(100)
                .esParaElaborar(true)
                .unidadDeMedida(litros)
                .build();

        ArticuloInsumo carne = ArticuloInsumo.builder()
                .id(3L)
                .denominación("Carne")
                .precioVenta(800.0)
                .precioCompra(600.0)
                .stockActual(20)
                .stockMaximo(50)
                .esParaElaborar(true)
                .unidadDeMedida(kilogramos)
                .build();

        ArticuloInsumo harina = ArticuloInsumo.builder()
                .id(4L)
                .denominación("Harina")
                .precioVenta(100.0)
                .precioCompra(70.0)
                .stockActual(80)
                .stockMaximo(150)
                .esParaElaborar(true)
                .unidadDeMedida(kilogramos)
                .build();

        // Crear gaseosa Coca-Cola (insumo para venta directa)
        ArticuloInsumo cocaCola = ArticuloInsumo.builder()
                .id(5L)
                .denominación("Coca-Cola 500ml")
                .precioVenta(300.0)
                .precioCompra(200.0)
                .stockActual(50)
                .stockMaximo(100)
                .esParaElaborar(false) // NO es para manufactura, es para venta directa
                .unidadDeMedida(litros)
                .build();

        // Crear las imágenes
        Imagen imagen1 = Imagen.builder()
                .id(1L)
                .denominación("HawainaPizza1")
                .build();

        Imagen imagen2 = Imagen.builder()
                .id(2L)
                .denominación("HawainaPizza2")
                .build();

        Imagen imagen3 = Imagen.builder()
                .id(3L)
                .denominación("HawainaPizza3")
                .build();

        Imagen imagen4 = Imagen.builder()
                .id(4L)
                .denominación("LomoCompletoLomo1")
                .build();

        Imagen imagen5 = Imagen.builder()
                .id(5L)
                .denominación("LomoCompletoLomo2")
                .build();

        Imagen imagen6 = Imagen.builder()
                .id(6L)
                .denominación("LomoCompletoLomo3")
                .build();

        // Crear los objetos detalle
        ArticuloManufacturadoDetalle detallePizzaHawaina1 = ArticuloManufacturadoDetalle.builder()
                .id(1L)
                .cantidad(1)
                .insumoUsado(sal)
                .build();

        ArticuloManufacturadoDetalle detallePizzaHawaina2 = ArticuloManufacturadoDetalle.builder()
                .id(2L)
                .cantidad(2)
                .insumoUsado(harina)
                .build();

        ArticuloManufacturadoDetalle detallePizzaHawaina3 = ArticuloManufacturadoDetalle.builder()
                .id(3L)
                .cantidad(1)
                .insumoUsado(aceite)
                .build();

        ArticuloManufacturadoDetalle detalleLomoCompleto1 = ArticuloManufacturadoDetalle.builder()
                .id(4L)
                .cantidad(1)
                .insumoUsado(sal)
                .build();

        ArticuloManufacturadoDetalle detalleLomoCompleto2 = ArticuloManufacturadoDetalle.builder()
                .id(5L)
                .cantidad(1)
                .insumoUsado(aceite)
                .build();

        ArticuloManufacturadoDetalle detalleLomoCompleto3 = ArticuloManufacturadoDetalle.builder()
                .id(6L)
                .cantidad(1)
                .insumoUsado(carne)
                .build();

        // Crear Pizza Hawaina
        ArticuloManufacturado pizzaHawaina = ArticuloManufacturado.builder()
                .id(1L)
                .denominación("Pizza Hawaina")
                .precioVenta(1200.0)
                .descripción("Pizza con piña y jamón")
                .tiempoEstimadoMinutos(20)
                .preparación("Amasar la masa, agregar ingredientes y hornear")
                .unidadDeMedida(gramos)
                .build();

        // Agregar imágenes a Pizza Hawaina
        pizzaHawaina.getImagenes().add(imagen1);
        pizzaHawaina.getImagenes().add(imagen2);
        pizzaHawaina.getImagenes().add(imagen3);

        // Agregar detalles a Pizza Hawaina
        pizzaHawaina.getArticuloManufacturadoDetalles().add(detallePizzaHawaina1);
        pizzaHawaina.getArticuloManufacturadoDetalles().add(detallePizzaHawaina2);
        pizzaHawaina.getArticuloManufacturadoDetalles().add(detallePizzaHawaina3);

        // Crear Lomo Completo
        ArticuloManufacturado lomoCompleto = ArticuloManufacturado.builder()
                .id(2L)
                .denominación("Lomo Completo")
                .precioVenta(1500.0)
                .descripción("Lomo con lechuga, tomate y mayonesa")
                .tiempoEstimadoMinutos(15)
                .preparación("Cocinar la carne, preparar el pan y armar el lomo")
                .unidadDeMedida(gramos)
                .build();

        // Agregar imágenes a Lomo Completo
        lomoCompleto.getImagenes().add(imagen4);
        lomoCompleto.getImagenes().add(imagen5);
        lomoCompleto.getImagenes().add(imagen6);

        // Agregar detalles a Lomo Completo
        lomoCompleto.getArticuloManufacturadoDetalles().add(detalleLomoCompleto1);
        lomoCompleto.getArticuloManufacturadoDetalles().add(detalleLomoCompleto2);
        lomoCompleto.getArticuloManufacturadoDetalles().add(detalleLomoCompleto3);

        // Guardar artículos insumos en el repositorio
        articuloInsumoRepository.save(sal);
        articuloInsumoRepository.save(aceite);
        articuloInsumoRepository.save(carne);
        articuloInsumoRepository.save(harina);
        articuloInsumoRepository.save(cocaCola);

        // Guardar artículos manufacturados en el repositorio
        articuloManufacturadoRepository.save(pizzaHawaina);
        articuloManufacturadoRepository.save(lomoCompleto);

        // CREAR RELACIONES SUCURSAL-ARTÍCULO CON PRECIOS DIFERENTES
        System.out.println("\n========== CREANDO RELACIONES SUCURSAL-ARTÍCULO ==========");
        
        // Sucursal 1 (CABA) - Casa Matriz
        SucursalArticulo suc1Pizza = new SucursalArticulo(sucursal1, pizzaHawaina, 1200.0, 10);
        suc1Pizza.setId(1L);
        SucursalArticulo suc1Lomo = new SucursalArticulo(sucursal1, lomoCompleto, 1500.0, 15);
        suc1Lomo.setId(2L);
        SucursalArticulo suc1Sal = new SucursalArticulo(sucursal1, sal, 50.0, 100);
        suc1Sal.setId(3L);
        SucursalArticulo suc1Aceite = new SucursalArticulo(sucursal1, aceite, 120.0, 50);
        suc1Aceite.setId(4L);
        
        // Sucursal 2 (La Plata) - Precios más altos
        SucursalArticulo suc2Pizza = new SucursalArticulo(sucursal2, pizzaHawaina, 1300.0, 8);
        suc2Pizza.setId(5L);
        SucursalArticulo suc2Lomo = new SucursalArticulo(sucursal2, lomoCompleto, 1600.0, 12);
        suc2Lomo.setId(6L);
        SucursalArticulo suc2Sal = new SucursalArticulo(sucursal2, sal, 55.0, 80);
        suc2Sal.setId(7L);
        SucursalArticulo suc2Aceite = new SucursalArticulo(sucursal2, aceite, 130.0, 40);
        suc2Aceite.setId(8L);
        
        // Sucursal 3 (Córdoba Capital) - Precios intermedios
        SucursalArticulo suc3Pizza = new SucursalArticulo(sucursal3, pizzaHawaina, 1250.0, 6);
        suc3Pizza.setId(9L);
        SucursalArticulo suc3Lomo = new SucursalArticulo(sucursal3, lomoCompleto, 1550.0, 10);
        suc3Lomo.setId(10L);
        SucursalArticulo suc3Sal = new SucursalArticulo(sucursal3, sal, 52.0, 90);
        suc3Sal.setId(11L);
        SucursalArticulo suc3Aceite = new SucursalArticulo(sucursal3, aceite, 125.0, 45);
        suc3Aceite.setId(12L);
        
        // Sucursal 4 (Villa Carlos Paz) - Precios más baratos
        SucursalArticulo suc4Pizza = new SucursalArticulo(sucursal4, pizzaHawaina, 1100.0, 5);
        suc4Pizza.setId(13L);
        SucursalArticulo suc4Lomo = new SucursalArticulo(sucursal4, lomoCompleto, 1400.0, 8);
        suc4Lomo.setId(14L);
        SucursalArticulo suc4Sal = new SucursalArticulo(sucursal4, sal, 45.0, 70);
        suc4Sal.setId(15L);
        SucursalArticulo suc4Aceite = new SucursalArticulo(sucursal4, aceite, 110.0, 35);
        suc4Aceite.setId(16L);
        
        // Agregar Coca-Cola a algunas sucursales (insumo para venta directa)
        SucursalArticulo suc1CocaCola = new SucursalArticulo(sucursal1, cocaCola, 300.0, 20);
        suc1CocaCola.setId(17L);
        
        SucursalArticulo suc2CocaCola = new SucursalArticulo(sucursal2, cocaCola, 320.0, 15);
        suc2CocaCola.setId(18L);
        
        SucursalArticulo suc3CocaCola = new SucursalArticulo(sucursal3, cocaCola, 310.0, 18);
        suc3CocaCola.setId(19L);
        
        // Guardar todas las relaciones en el repositorio
        sucursalArticuloRepository.save(suc1Pizza);
        sucursalArticuloRepository.save(suc1Lomo);
        sucursalArticuloRepository.save(suc1Sal);
        sucursalArticuloRepository.save(suc1Aceite);
        
        sucursalArticuloRepository.save(suc2Pizza);
        sucursalArticuloRepository.save(suc2Lomo);
        sucursalArticuloRepository.save(suc2Sal);
        sucursalArticuloRepository.save(suc2Aceite);
        
        sucursalArticuloRepository.save(suc3Pizza);
        sucursalArticuloRepository.save(suc3Lomo);
        sucursalArticuloRepository.save(suc3Sal);
        sucursalArticuloRepository.save(suc3Aceite);
        
        sucursalArticuloRepository.save(suc4Pizza);
        sucursalArticuloRepository.save(suc4Lomo);
        sucursalArticuloRepository.save(suc4Sal);
        sucursalArticuloRepository.save(suc4Aceite);
        
        // Guardar las relaciones de Coca-Cola
        sucursalArticuloRepository.save(suc1CocaCola);
        sucursalArticuloRepository.save(suc2CocaCola);
        sucursalArticuloRepository.save(suc3CocaCola);
        
        // FUNCIONALIDADES SOLICITADAS

        // 1. Todas las sucursales y sus articulos

        System.out.println("\n====Articulos por sucursal===="); //Excluye los insumos que no sean para venta
        List<Sucursal> sucursales = sucursalRepository.findAll();
        sucursales.forEach(sucursal -> {
            System.out.println("====La sucursal====");
            System.out.println(sucursal);
            System.out.println("Tiene los siguientes artículos disponibles:");
            
            // Buscar todas las entidades SucursalArticulo que tengan esta sucursal
            List<SucursalArticulo> sucuArt = sucursalArticuloRepository.genericFindByField("sucursal", sucursal);
            
            if (sucuArt.isEmpty()) {
                System.out.println("  No hay artículos disponibles en esta sucursal.");
            } else {
                // Extraer de cada SucursalArticulo el artículo con su precio
                sucuArt.forEach(sa -> {
                    // Excluir insumos que son solo para manufactura
                    if (sa.getArticulo() instanceof ArticuloInsumo) {
                        ArticuloInsumo insumo = (ArticuloInsumo) sa.getArticulo();
                        if (insumo.getEsParaElaborar()) {
                            return; // Saltar este artículo
                        }
                    }
                    
                    System.out.println("  - " + sa.getArticulo().getDenominación() + 
                                     ": $" + sa.getPrecioArtEnSucursal() + 
                                     " (Stock: " + sa.getStockDisponible() + ")");
                });
            }
            System.out.println();
        });


    }
}