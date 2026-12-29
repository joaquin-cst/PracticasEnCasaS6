package nDClientes;

public class MainClientes {
    static void main() {
        Cliente[] clientes = new Cliente[6];
        clientes[0] = new Cliente("1712345678", "Ana Torres", 350.50, true);
        clientes[1] = new Cliente("1723456789", "Luis Perez", 120.00, false);
        clientes[2] = new Cliente("1734567890", "Maria Lopez", 980.75, true);
        clientes[3] = new Cliente("1745678901", "Carlos Ruiz", 45.20, true);
        clientes[4] = new Cliente("1756789012", "Sofia Vega", 610.00, false);
        clientes[5] = new Cliente("1767890123", "Diego Mena", 275.90, true);

        AnalizadorClientes analizador = new AnalizadorClientes(clientes);

        System.out.println("Clientes activos: " + analizador.contarActivos());
        System.out.println("Promedio de compras: $" + analizador.calcularPromedioCompras());

        Cliente existente = analizador.buscarPorIdentificacion("1734567890");
        if (existente != null) {
            System.out.println("Busqueda 1734567890: " + existente.mostrarInformacion());
        } else {
            System.out.println("Busqueda 1734567890: no encontrado");
        }

        Cliente inexistente = analizador.buscarPorIdentificacion("0000000000");
        if (inexistente == null) {
            System.out.println("Busqueda 0000000000: null");
        }

        Cliente mayor = analizador.obtenerMayorComprador();
        if (mayor != null) {
            System.out.println("Mayor comprador: " + mayor.mostrarInformacion());
        }

        // Desafio
        System.out.println("\nClientes con compras mayores a $300:");
        System.out.println(analizador.listarClientesConComprasMayoresA(300));

        /* Reflexión:
         1. Cliente es un solo objeto. Cliente[] es una colección de referencias a varios clientes, y cada posición puede apuntar a un cliente o ser null
         2. Porque el arreglo ya está guardado en el atributo desde el constructor
         3. Si no se controla, al llamar un métwodo sobre esa posición se produce una excepcion */
    }
}
