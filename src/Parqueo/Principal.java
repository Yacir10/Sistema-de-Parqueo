
package Parqueo;

import java.time.LocalDate;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;
import javax.swing.JOptionPane;


public class Principal {
    
      // Instancia global de la clase comun
    private static final clsServicio servicio = new clsServicio();

    // Instancia global del nodo cliente
    private static NodoCliente nodo = new NodoCliente();

    // Instancia global de la cola de clientes
    private static Queue<NodoCliente> cola = new LinkedList<>();

    // Instancia global del nodo de resultados
    private static NodoResultados nodoResultado = new NodoResultados();

    // Instancia global de la pila de resultados
    private static Stack<NodoResultados> pila = new Stack<>();

    public static void main(String[] args) {

        int opcion = 0;

        while (opcion != 5) {

            String menu =
                    "SISTEMA DE PARQUEO\n\n"
                    + "1. Cargar Datos Base\n"
                    + "2. Registrar Clientes\n"
                    + "3. Procesar Servicio\n"
                    + "4. Mostrar Estadisticas\n"
                    + "5. Salir\n\n"
                    + "Seleccione una opcion:";

            String entrada = JOptionPane.showInputDialog(
                    null,
                    menu,
                    "Menu Principal",
                    JOptionPane.QUESTION_MESSAGE
            );

            if (entrada == null) {
                opcion = 5;
            } else {

                try {

                    opcion = Integer.parseInt(entrada);

                    switch (opcion) {

                        case 1:
                            cargarDatosBase();
                            break;

                        case 2:
                            registrarClientes();
                            break;

                        case 3:
                            procesarServicio();
                            break;

                        case 4:
                            mostrarEstadisticas();
                            break;

                        case 5:
                            JOptionPane.showMessageDialog(
                                    null,
                                    "Gracias por utilizar el Sistema de Parqueo."
                            );
                            break;

                        default:
                            JOptionPane.showMessageDialog(
                                    null,
                                    "Seleccione una opcion del 1 al 5."
                            );
                            break;
                    }

                } catch (NumberFormatException e) {

                    JOptionPane.showMessageDialog(
                            null,
                            "Debe ingresar un numero valido."
                    );
                }
            }
        }

        System.exit(0);
    }

    // MOSTRAR MENU

    public static void mostrarMenu() {

        JOptionPane.showMessageDialog(
                null,
                "SISTEMA DE PARQUEO\n"
                + "1. Cargar Datos Base\n"
                + "2. Registrar Clientes\n"
                + "3. Procesar Servicio\n"
                + "4. Mostrar Estadisticas\n"
                + "5. Salir"
        );
    }

    // OPCION 1: CARGAR DATOS BASE

    public static void cargarDatosBase() {

        boolean correcto = false;

        while (!correcto) {

            String entrada = JOptionPane.showInputDialog(
                    "Digite el precio por unidad del parqueo:"
            );

            if (entrada == null) {
                return;
            }

            try {

                double precio = Double.parseDouble(
                        entrada.replace(",", ".")
                );

                if (precio > 0) {

                    servicio.setPrecio_Unidad(precio);

                    correcto = true;

                    JOptionPane.showMessageDialog(
                            null,
                            "DATOS GUARDADOS CORRECTAMENTE\n\n"
                            + "Precio por unidad: "
                            + servicio.getPrecio_Unidad()
                    );

                } else {

                    JOptionPane.showMessageDialog(
                            null,
                            "El precio debe ser mayor que cero."
                    );
                }

            } catch (NumberFormatException e) {

                JOptionPane.showMessageDialog(
                        null,
                        "Ingrese un precio numerico valido."
                );
            }
        }
    }

    // OPCION 2: REGISTRAR CLIENTES

    public static void registrarClientes() {

        if (cola.size() == 0) {
            JOptionPane.showMessageDialog(
                    null,
                    "INICIO DEL REGISTRO DE CLIENTES"
            );
        }

        boolean continuar = true;

        while (continuar) {

            // Leer codigo del cliente
            int codigo = leerEntero(
                    "Digite el codigo del cliente:"
            );

            if (codigo == -1) {
                return;
            }

            if (codigo <= 0) {
                JOptionPane.showMessageDialog(
                        null,
                        "El codigo debe ser mayor que cero."
                );
                continue;
            }

            // Verificar si el codigo ya existe
            boolean existe = false;

            for (NodoCliente cliente : cola) {

                if (cliente.getCodigo_Cliente() == codigo) {
                    existe = true;
                    break;
                }
            }

            if (existe) {

                JOptionPane.showMessageDialog(
                        null,
                        "Ese codigo de cliente ya existe."
                );

                continue;
            }

            // Guardar codigo en el nodo global
            nodo.setCodigo_Cliente(codigo);

            // Leer nombre
            String nombre = JOptionPane.showInputDialog(
                    "Digite el nombre del cliente:"
            );

            if (nombre == null) {
                return;
            }

            while (nombre.trim().isEmpty()) {

                nombre = JOptionPane.showInputDialog(
                        "El nombre no puede estar vacio. Digite el nombre:"
                );

                if (nombre == null) {
                    return;
                }
            }

            nodo.setNombre(nombre);

            // Leer identificacion como INT
            int identificacion = leerEntero(
                    "Digite el numero de identificacion personal:"
            );

            if (identificacion == -1) {
                return;
            }

            while (identificacion <= 0) {

                JOptionPane.showMessageDialog(
                        null,
                        "La identificacion debe ser mayor que cero."
                );

                identificacion = leerEntero(
                        "Digite nuevamente el numero de identificacion:"
                );

                if (identificacion == -1) {
                    return;
                }
            }

            nodo.setNumero_Identificacion(identificacion);

            // Leer edad
            int edad = leerEntero("Digite la edad del cliente:");

            if (edad == -1) {
                return;
            }

            while (edad <= 0 || edad > 120) {

                JOptionPane.showMessageDialog(
                        null,
                        "Digite una edad valida."
                );

                edad = leerEntero("Digite nuevamente la edad:");

                if (edad == -1) {
                    return;
                }
            }

            nodo.setEdad(edad);

            // Crear una copia del nodo para guardar en la cola
            NodoCliente nuevoCliente = new NodoCliente();

            nuevoCliente.setCodigo_Cliente(
                    nodo.getCodigo_Cliente()
            );

            nuevoCliente.setNombre(
                    nodo.getNombre()
            );

            nuevoCliente.setNumero_Identificacion(
                    nodo.getNumero_Identificacion()
            );

            nuevoCliente.setEdad(
                    nodo.getEdad()
            );

            // Agregar cliente a la cola
            cola.add(nuevoCliente);

            JOptionPane.showMessageDialog(
                    null,
                    "CLIENTE REGISTRADO CORRECTAMENTE\n\n"
                    + "Codigo: " + nodo.getCodigo_Cliente() + "\n"
                    + "Nombre: " + nodo.getNombre() + "\n"
                    + "Identificacion: "
                    + nodo.getNumero_Identificacion() + "\n"
                    + "Edad: " + nodo.getEdad()
            );

            // Preguntar si desea registrar otro cliente
            int respuesta = JOptionPane.showConfirmDialog(
                    null,
                    "Desea registrar otro cliente?",
                    "Registrar Clientes",
                    JOptionPane.YES_NO_OPTION
            );

            if (respuesta != JOptionPane.YES_OPTION) {
                continuar = false;
            }
        }

        JOptionPane.showMessageDialog(
                null,
                "Registro finalizado.\n"
                + "Total de clientes registrados: " + cola.size()
        );
    }

    // OPCION 3: PROCESAR SERVICIO

    public static void procesarServicio() {

        if (cola.isEmpty()) {

            JOptionPane.showMessageDialog(
                    null,
                    "No hay clientes registrados en la cola."
            );

            return;
        }

        // Solicitar codigo del cliente a buscar
        int codigoBuscar = leerEntero(
                "Digite el codigo del cliente que desea buscar:"
        );

        if (codigoBuscar == -1) {
            return;
        }

        // Buscar cliente en la cola
        NodoCliente NodoAux = null;

        for (NodoCliente cliente : cola) {

            if (cliente.getCodigo_Cliente() == codigoBuscar) {

                // Recuperar datos del cliente
                NodoAux = new NodoCliente();

                NodoAux.setCodigo_Cliente(
                        cliente.getCodigo_Cliente()
                );

                NodoAux.setNombre(
                        cliente.getNombre()
                );

                NodoAux.setNumero_Identificacion(
                        cliente.getNumero_Identificacion()
                );

                NodoAux.setEdad(
                        cliente.getEdad()
                );

                break;
            }
        }

        // Verificar si el cliente fue encontrado
        if (NodoAux == null) {

            JOptionPane.showMessageDialog(
                    null,
                    "No se encontro un cliente con ese codigo."
            );

            return;
        }

        // Verificar que se haya cargado el precio base
        if (servicio.getPrecio_Unidad() <= 0) {

            JOptionPane.showMessageDialog(
                    null,
                    "Primero debe cargar los datos base "
                    + "en la opcion 1."
            );

            return;
        }

        try {

            // Leer cantidad de unidades
            int cantidad = leerEntero(
                    "Cliente: " + NodoAux.getNombre()
                    + "\nDigite la cantidad de unidades:"
            );

            if (cantidad == -1) {
                return;
            }

            while (cantidad <= 0) {

                JOptionPane.showMessageDialog(
                        null,
                        "La cantidad debe ser mayor que cero."
                );

                cantidad = leerEntero(
                        "Digite nuevamente la cantidad de unidades:"
                );

                if (cantidad == -1) {
                    return;
                }
            }

            servicio.setCant_Unidades(cantidad);

            // Leer fecha de ingreso
            LocalDate fechaDesde = leerFecha(
                    "Digite la fecha de ingreso (AAAA-MM-DD):"
            );

            if (fechaDesde == null) {
                return;
            }

            servicio.setFecha_Desde(fechaDesde);

            // Leer fecha de salida
            LocalDate fechaHasta = leerFecha(
                    "Digite la fecha de salida (AAAA-MM-DD):"
            );

            if (fechaHasta == null) {
                return;
            }

            servicio.setFecha_Hasta(fechaHasta);

            if (!fechaHasta.isAfter(fechaDesde)) {

                JOptionPane.showMessageDialog(
                        null,
                        "La fecha de salida debe ser posterior "
                        + "a la fecha de ingreso."
                );

                return;
            }

            // Ejecutar calculo del monto
            servicio.Calcular_Monto();

            double montoOriginal = servicio.getMonto_Pagar();

            // Aplicar descuento a adultos mayores
            int porcentaje = 0;

            if (NodoAux.getEdad() >= 65) {

                porcentaje = leerEntero(
                        "El cliente es adulto mayor.\n"
                        + "Digite el porcentaje de descuento:"
                );

                if (porcentaje == -1) {
                    return;
                }

                while (porcentaje < 0 || porcentaje > 100) {

                    JOptionPane.showMessageDialog(
                            null,
                            "El descuento debe estar entre 0 y 100."
                    );

                    porcentaje = leerEntero(
                            "Digite nuevamente el porcentaje:"
                    );

                    if (porcentaje == -1) {
                        return;
                    }
                }

                servicio.Aplicar_Descuento(porcentaje);
            }

            // GUARDAR RESULTADO EN LA PILA

            nodoResultado.setNombre_Cliente(
                    NodoAux.getNombre()
            );

            nodoResultado.setMonto_Pagar(
                    servicio.getMonto_Pagar()
            );

            nodoResultado.setCant_Unidades(
                    servicio.getCant_Unidades()
            );

            // Crear una copia para almacenar en la pila
            NodoResultados nuevoResultado = new NodoResultados();

            nuevoResultado.setNombre_Cliente(
                    nodoResultado.getNombre_Cliente()
            );

            nuevoResultado.setMonto_Pagar(
                    nodoResultado.getMonto_Pagar()
            );

            nuevoResultado.setCant_Unidades(
                    nodoResultado.getCant_Unidades()
            );

            // Agregar resultado a la pila
            pila.push(nuevoResultado);

            // Mostrar resultado del servicio
            JOptionPane.showMessageDialog(
                    null,
                    "SERVICIO DE PARQUEO PROCESADO\n\n"
                    + "Codigo del cliente: "
                    + NodoAux.getCodigo_Cliente() + "\n"
                    + "Nombre del cliente: "
                    + NodoAux.getNombre() + "\n"
                    + "Identificacion: "
                    + NodoAux.getNumero_Identificacion() + "\n"
                    + "Edad: " + NodoAux.getEdad() + "\n"
                    + "Cantidad de unidades: "
                    + servicio.getCant_Unidades() + "\n"
                    + "Fecha de ingreso: "
                    + servicio.getFecha_Desde() + "\n"
                    + "Fecha de salida: "
                    + servicio.getFecha_Hasta() + "\n"
                    + "Monto antes del descuento: "
                    + String.format("%.2f", montoOriginal) + "\n"
                    + "Descuento aplicado: "
                    + porcentaje + "%\n"
                    + "MONTO TOTAL A PAGAR: "
                    + String.format(
                            "%.2f",
                            servicio.getMonto_Pagar()
                    )
                    + "\n\nResultado guardado en la pila.",
                    "Resultado del Servicio",
                    JOptionPane.INFORMATION_MESSAGE
            );

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    null,
                    "Debe ingresar un numero valido."
            );

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    null,
                    "No se pudo procesar el servicio: "
                    + e.getMessage()
            );
        }
    }

    // OPCION 4: MOSTRAR ESTADISTICAS

    public static void mostrarEstadisticas() {

        if (pila.isEmpty()) {

            JOptionPane.showMessageDialog(
                    null,
                    "Todavia no se han procesado servicios."
            );

            return;
        }

        int cantidadClientes = 0;
        double totalMonto = 0;

        // Pila auxiliar para conservar los resultados
        Stack<NodoResultados> pilaAuxiliar = new Stack<>();

        // Extraer todos los resultados y sumar los montos
        while (!pila.isEmpty()) {

            NodoResultados resultado = pila.pop();

            cantidadClientes++;

            totalMonto += resultado.getMonto_Pagar();

            // Guardar temporalmente en la pila auxiliar
            pilaAuxiliar.push(resultado);
        }

        // Restaurar los resultados en la pila original
        while (!pilaAuxiliar.isEmpty()) {

            pila.push(pilaAuxiliar.pop());
        }

        // Mostrar estadisticas
        JOptionPane.showMessageDialog(
                null,
                "ESTADISTICAS DEL SISTEMA DE PARQUEO\n\n"
                + "Cantidad de clientes atendidos: "
                + cantidadClientes + "\n"
                + "Total de monto a pagar: ₡"
                + String.format("%.2f", totalMonto),
                "Estadisticas",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    // METODO PARA LEER ENTEROS

    public static int leerEntero(String mensaje) {

        while (true) {

            String entrada = JOptionPane.showInputDialog(mensaje);

            if (entrada == null) {
                return -1;
            }

            try {

                return Integer.parseInt(entrada);

            } catch (NumberFormatException e) {

                JOptionPane.showMessageDialog(
                        null,
                        "Debe ingresar un numero entero."
                );
            }
        }
    }

    // METODO PARA LEER FECHAS

    public static LocalDate leerFecha(String mensaje) {

        while (true) {

            String entrada = JOptionPane.showInputDialog(mensaje);

            if (entrada == null) {
                return null;
            }

            try {

                return LocalDate.parse(entrada);

            } catch (Exception e) {

                JOptionPane.showMessageDialog(
                        null,
                        "Fecha incorrecta.\n"
                        + "Utilice el formato AAAA-MM-DD."
                );
            }
        }
    }
}