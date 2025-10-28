import java.util.Scanner;

public class App {
    /*Una empresa tiene tres depósitos (A, B y C) y en cada uno maneja varios productos.
    Cada depósito almacena productos en una matriz productos[filas][columnas] donde:

    Cada celda representa una ubicación física del producto.
    Cada producto tiene atributos: nombre, precio, cantidad, fecha de ingreso.
    */

    // Declarar variables estáticas aquí
    static productoBase[][][] depositos;
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Sistema de Gestión de Depósitos de Productos");

        // Inicializar depósitos
        productoBase[][] depositoA = new productoBase[2][2];
        productoBase[][] depositoB = new productoBase[2][2];
        productoBase[][] depositoC = new productoBase[2][2];

        // Llenar depósito A
        depositoA[0][0] = new ProductoNacional("Producto1", 100.0, 10, java.time.LocalDate.of(2023, 1, 15), 0.1);
        depositoA[0][1] = new productoImportado("Producto2", 200.0, 5, java.time.LocalDate.of(2023, 2, 20), "USA", 0.05);
        depositoA[1][0] = new ProductoNacional("Producto3", 150.0, 8, java.time.LocalDate.of(2023, 3, 10), 0.15);

        // Llenar depósito B
        depositoB[0][0] = new productoImportado("Producto4", 300.0, 12, java.time.LocalDate.of(2023, 4, 5), "China", 0.07);
        depositoB[0][1] = new ProductoNacional("Producto5", 250.0, 7, java.time.LocalDate.of(2023, 5, 18), 0.2);
        depositoB[1][0] = new productoImportado("Producto8", 400.0, 3, java.time.LocalDate.of(2023, 8, 12), "Japan", 0.04);

        // Llenar depósito C
        depositoC[0][0] = new ProductoNacional("Producto6", 180.0, 9, java.time.LocalDate.of(2023, 6, 22), 0.12);
        depositoC[0][1] = new productoImportado("Producto7", 220.0, 4, java.time.LocalDate.of(2023, 7, 30), "Germany", 0.06);
        depositoC[1][0] = new ProductoNacional("Producto9", 130.0, 11, java.time.LocalDate.of(2023, 9, 14), 0.18);

        // Asignar a la variable estática
        depositos = new productoBase[][][]{depositoA, depositoB, depositoC};

        // Imprimir detalles iniciales
        imprimirDeposito(depositoA, "A");
        imprimirDeposito(depositoB, "B");
        imprimirDeposito(depositoC, "C");

        // Menú interactivo
        while (true) {
            mostrarMenu();
            System.out.print("Seleccione una opción: ");
            int opcion = scanner.nextInt();
            scanner.nextLine(); // Limpiar buffer

            if (opcion == 5) {
                System.out.println("Saliendo del sistema...");
                break;
            }

            switch (opcion) {
                case 1:
                    agregarProductoInteractivo();
                    break;
                case 2:
                    retirarProductoInteractivo();
                    break;
                case 3:
                    imprimirValorTotalDeposito(depositoA, "A");
                    imprimirValorTotalDeposito(depositoB, "B");
                    imprimirValorTotalDeposito(depositoC, "C");
                    break;
                case 4:
                    System.out.print("Ingrese el nombre del producto: ");
                    String nombreProducto = scanner.nextLine();
                    imprimirStockDisponible(depositos, nombreProducto);
                    break;
                default:
                    System.out.println("Opción no válida.");
                    break;
            }
        }
        scanner.close();
    }

    // Método para imprimir un depósito
    static void imprimirDeposito(productoBase[][] deposito, String nombreDeposito) {
        System.out.println("\n--- DEPÓSITO " + nombreDeposito + " ---");
        for (int i = 0; i < deposito.length; i++) {
            for (int j = 0; j < deposito[i].length; j++) {
                productoBase producto = deposito[i][j];
                if (producto != null) {
                    System.out.println("Ubicación [" + i + "][" + j + "]: " + producto.nombre + 
                                     ", Precio: " + producto.precio + 
                                     ", Cantidad: " + producto.cantidad + 
                                     ", Fecha de Ingreso: " + producto.fechaIngreso);
                } else {
                    System.out.println("Ubicación [" + i + "][" + j + "]: Vacío");
                }
            }
        }
    }

    // Nuevo método interactivo para agregar producto
    static void agregarProductoInteractivo() {
        System.out.println("\n--- AGREGAR PRODUCTO ---");
        
        // Seleccionar depósito
        System.out.print("Seleccione depósito (A=0, B=1, C=2): ");
        int depositoIndex = scanner.nextInt();
        scanner.nextLine();
        
        if (depositoIndex < 0 || depositoIndex >= depositos.length) {
            System.out.println("Depósito no válido.");
            return;
        }
        
        productoBase[][] deposito = depositos[depositoIndex];
        
        // Seleccionar ubicación
        System.out.print("Fila (0-" + (deposito.length-1) + "): ");
        int fila = scanner.nextInt();
        System.out.print("Columna (0-" + (deposito[0].length-1) + "): ");
        int columna = scanner.nextInt();
        scanner.nextLine();
        
        // Validar ubicación
        if (fila < 0 || fila >= deposito.length || columna < 0 || columna >= deposito[0].length) {
            System.out.println("Ubicación fuera de rango.");
            return;
        }
        
        // Verificar si la ubicación está ocupada
        if (deposito[fila][columna] != null) {
            System.out.print("Ubicación ocupada. ¿Desea reemplazar? (S/N): ");
            String respuesta = scanner.nextLine().trim().toUpperCase();
            if (!respuesta.equals("S")) {
                System.out.println("Operación cancelada.");
                return;
            }
        }
        
        // Solicitar datos del producto
        System.out.print("Tipo de producto - (N)acional o (I)mportado? ");
        String tipo = scanner.nextLine().trim().toUpperCase();
        
        System.out.print("Nombre del producto: ");
        String nombre = scanner.nextLine();
        
        System.out.print("Precio: ");
        double precio;
        try {
            precio = Double.parseDouble(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Precio inválido.");
            return;
        }
        
        System.out.print("Cantidad: ");
        int cantidad;
        try {
            cantidad = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Cantidad inválida.");
            return;
        }
        
        System.out.print("Fecha de ingreso (YYYY-MM-DD): ");
        java.time.LocalDate fecha;
        try {
            fecha = java.time.LocalDate.parse(scanner.nextLine().trim());
        } catch (Exception e) {
            System.out.println("Fecha inválida. Se usará la fecha actual.");
            fecha = java.time.LocalDate.now();
        }

        // Crear producto según el tipo
        if (tipo.equals("I")) {
            System.out.print("País de origen: ");
            String pais = scanner.nextLine();
            System.out.print("Impuesto de importación (ej. 0.05 para 5%): ");
            double impuesto;
            try {
                impuesto = Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Impuesto inválido. Se usará 0.05.");
                impuesto = 0.05;
            }
            productoImportado p = new productoImportado(nombre, precio, cantidad, fecha, pais, impuesto);
            deposito[fila][columna] = p;
        } else {
            // Producto nacional
            System.out.print("Descuento (ej. 0.1 para 10%): ");
            double descuento;
            try {
                descuento = Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Descuento inválido. Se usará 0.0.");
                descuento = 0.0;
            }
            ProductoNacional p = new ProductoNacional(nombre, precio, cantidad, fecha, descuento);
            deposito[fila][columna] = p;
        }

        System.out.println("Producto agregado exitosamente en depósito " + 
                          (char)('A' + depositoIndex) + " [" + fila + "][" + columna + "]");
    }

    // Método interactivo para retirar producto
    static void retirarProductoInteractivo() {
        System.out.println("\n--- RETIRAR PRODUCTO ---");
        
        // Seleccionar depósito
        System.out.print("Seleccione depósito (A=0, B=1, C=2): ");
        int depositoIndex = scanner.nextInt();
        scanner.nextLine();
        
        if (depositoIndex < 0 || depositoIndex >= depositos.length) {
            System.out.println("Depósito no válido.");
            return;
        }
        
        productoBase[][] deposito = depositos[depositoIndex];
        
        // Seleccionar ubicación
        System.out.print("Fila (0-" + (deposito.length-1) + "): ");
        int fila = scanner.nextInt();
        System.out.print("Columna (0-" + (deposito[0].length-1) + "): ");
        int columna = scanner.nextInt();
        scanner.nextLine();
        
        // Validar ubicación
        if (fila < 0 || fila >= deposito.length || columna < 0 || columna >= deposito[0].length) {
            System.out.println("Ubicación fuera de rango.");
            return;
        }
        
        // Verificar si hay producto en esa ubicación
        if (deposito[fila][columna] == null) {
            System.out.println("No hay producto en esta ubicación.");
            return;
        }
        
        // Mostrar información del producto
        productoBase producto = deposito[fila][columna];
        System.out.println("Producto a retirar: " + producto.nombre + 
                          ", Cantidad: " + producto.cantidad + 
                          ", Precio: " + producto.precio);
        
        System.out.print("¿Confirmar retiro? (S/N): ");
        String confirmacion = scanner.nextLine().trim().toUpperCase();
        
        if (confirmacion.equals("S")) {
            deposito[fila][columna] = null;
            System.out.println("Producto retirado exitosamente.");
        } else {
            System.out.println("Operación cancelada.");
        }
    }

    // Métodos auxiliares para agregar/retirar productos (versiones simples)
    static void agregarProducto(productoBase[][] deposito, int fila, int columna, productoBase producto) {
        if (fila < 0 || fila >= deposito.length || columna < 0 || columna >= deposito[0].length) {
            System.out.println("Ubicación fuera de rango.");
            return;
        }
        deposito[fila][columna] = producto;
    }

    static void retirarProducto(productoBase[][] deposito, int fila, int columna) {
        if (fila < 0 || fila >= deposito.length || columna < 0 || columna >= deposito[0].length) {
            System.out.println("Ubicación fuera de rango.");
            return;
        }
        if (deposito[fila][columna] == null) {
            System.out.println("No hay producto en esta ubicación.");
            return;
        }
        deposito[fila][columna] = null;
    }

    // Calcular el valor total de los productos en cada depósito.
    static double calcularValorTotal(productoBase[][] deposito) {
        double valorTotal = 0.0;
        for (int i = 0; i < deposito.length; i++) {
            for (int j = 0; j < deposito[i].length; j++) {
                productoBase producto = deposito[i][j];
                if (producto != null) {
                    valorTotal += producto.precio * producto.cantidad;
                }
            }
        }
        return valorTotal;
    }

    // Imprimir valor total de un depósito
    static void imprimirValorTotalDeposito(productoBase[][] deposito, String nombreDeposito) {
        double valorTotal = calcularValorTotal(deposito);
        System.out.println("El valor total de los productos en el depósito " + nombreDeposito + " es: " + valorTotal);
    }

    // Consultar el stock disponible de un producto por su nombre en todos los depósitos.
    static void imprimirStockDisponible(productoBase[][][] depositos, String nombreProducto) {
        int stockTotal = 0;
        for (int d = 0; d < depositos.length; d++) {
            productoBase[][] deposito = depositos[d];
            for (int i = 0; i < deposito.length; i++) {
                for (int j = 0; j < deposito[i].length; j++) {
                    productoBase producto = deposito[i][j];
                    if (producto != null && producto.nombre.equalsIgnoreCase(nombreProducto)) {
                        stockTotal += producto.cantidad;
                    }
                }
            }
        }
        System.out.println("El stock disponible del producto '" + nombreProducto + "' es: " + stockTotal);
    }

    // Función para mostrar el menú
    static void mostrarMenu() {
        System.out.println("\nMenú de Opciones:");
        System.out.println("1. Agregar Producto");
        System.out.println("2. Retirar Producto");
        System.out.println("3. Calcular Valor Total de Depósitos");
        System.out.println("4. Consultar Stock Disponible por Nombre");
        System.out.println("5. Salir");
    }
}