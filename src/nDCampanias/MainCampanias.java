package nDCampanias;

public class MainCampanias {
    static void main() {
        Campania[] campanias = new Campania[5];
        campanias[0] = new Campania("BlackFriday", "Facebook", 1500.00, true);
        campanias[1] = new Campania("RegresoAClases", "Instagram", 900.50, true);
        campanias[2] = new Campania("Lanzamiento", "Google Ads", 2500.00, false);
        campanias[3] = new Campania("ConectarConLaChaviza", "TikTok", 700.00, true);
        campanias[4] = new Campania("Networking", "LinkedIn", 1200.75, false);


        AnalizadorCampanias analizador = new AnalizadorCampanias(campanias);

        System.out.println("=== Listado de campañas ===");
        System.out.println(analizador.listarCampanias());

        System.out.println("Campanias activas: " + analizador.contarActivas());
        System.out.println("Presupuesto total: $" + analizador.calcularPresupuestoTotal());

        Campania existente = analizador.buscarPorNombre("ConectarConLaChaviza");
        if (existente != null) {
            System.out.println("Busqueda "+existente.getNombre()+" : " + existente.mostrarInformacion());
        } else {
            System.out.println("Busqueda no encontrada");
        }

        Campania inexistente = analizador.buscarPorNombre("Navidad");
        if (inexistente == null) {
            System.out.println("Busqueda Navidad: null (no existe)");
        }

        Campania mayor = analizador.obtenerCampaniaMayorPresupuesto();
        if (mayor != null) {
            System.out.println("Mayor presupuesto: " + mayor.mostrarInformacion());
        }

        /* Reflexión:
         1. Porque AnalizadorCampanias guarda el arreglo como atributo, una dependencia solo lo usaría como parámetro
         2. Sí, pues se crean fuera y existen sin el analizador
         3. Devuelve null */

    }
}
