package nDCupones;

public class MainCupones {
    static void main() {
        Cupon[] cupones = new Cupon[6];
        cupones[0] = new Cupon("TECH10", 10, "Tecnologia", true);
        cupones[1] = new Cupon("TECH25", 25, "Tecnologia", false);
        cupones[2] = new Cupon("ROPA15", 15, "Moda", true);
        cupones[3] = new Cupon("ROPA30", 30, "Moda", true);
        cupones[4] = new Cupon("HOGAR20", 20, "Hogar", false);
        cupones[5] = new Cupon("HOGAR5", 5, "Hogar", true);

        GestorCupones gestor = new GestorCupones(cupones);

        System.out.println("Cupones activos: " + gestor.contarActivos());
        System.out.println("Promedio de descuento: " + gestor.calcularPromedioDescuento() + "%");

        Cupon existente = gestor.buscarPorCodigo("ROPA30");
        if (existente != null) {
            System.out.println("Busqueda ROPA30: " + existente.mostrarInformacion());
        } else {
            System.out.println("Busqueda ROPA30: no encontrado");
        }

        Cupon inexistente = gestor.buscarPorCodigo("XYZ99");
        if (inexistente == null) {
            System.out.println("Busqueda XYZ99: null (no existe)");
        }

        System.out.println("\nCategoria Moda:");
        System.out.println(gestor.listarPorCategoria("Moda"));
        System.out.println("Categoria Tecnologia:");
        System.out.println(gestor.listarPorCategoria("Tecnologia"));
        System.out.println("Categoria Deportes (sin resultados):");
        System.out.println(gestor.listarPorCategoria("Deportes"));

        // Desafio
        Cupon mejor = gestor.obtenerCuponActivoMayorPorcentaje();
        if (mejor != null) {
            System.out.println("Cupon activo con mayor porcentaje: " + mejor.mostrarInformacion());
        }

        /* Reflexión:
            1. Devuelve un Cupon, o null si no lo encuentra
            2. Porque puede haber varios cupones en una categoría o ninguno. Un solo objeto no alcanzaría, y el String permite que el main lo imprima
            3. Que GestorCupones guarda el Cupon[] como atributo, y los cupones se crean y existen fuera de él */

    }
}
