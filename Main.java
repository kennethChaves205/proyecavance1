import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        // Se crea la estructura principal de la aplicación (lista enlazada simple)
        ListaProductos lista = new ListaProductos();

        Scanner sc = new Scanner(System.in);

        int opcion;

        // El menú se ejecuta de forma repetitiva hasta que el usuario decida salir
        do {

            System.out.println("\n--- MENU DEL SISTEMA ---");
            System.out.println("1. Insertar producto al inicio");
            System.out.println("2. Insertar producto al final");
            System.out.println("3. Mostrar lista");
            System.out.println("4. Modificar producto");
            System.out.println("5. Eliminar producto");
            System.out.println("6. Agregar imagen a producto");
            System.out.println("7. Reporte de costos");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opcion: ");

            // Lectura de la opción elegida por el usuario
            opcion = sc.nextInt();
            sc.nextLine(); 

            switch (opcion) {

                case 1:

                    // Se solicitan los datos necesarios para crear el producto
                    System.out.print("Nombre: ");
                    String nombreInicio = sc.nextLine();

                    System.out.print("Precio: ");
                    double precioInicio = sc.nextDouble();
                    sc.nextLine();

                    System.out.print("Categoria: ");
                    String categoriaInicio = sc.nextLine();

                    System.out.print("Fecha de vencimiento: ");
                    String fechaInicio = sc.nextLine();

                    System.out.print("Cantidad: ");
                    int cantidadInicio = sc.nextInt();
                    sc.nextLine();

                    // Creación del objeto Producto con los datos ingresados
                    Producto productoInicio = new Producto(
                            nombreInicio,
                            precioInicio,
                            categoriaInicio,
                            fechaInicio,
                            cantidadInicio
                    );

                    // Inserción del producto al inicio de la lista enlazada
                    lista.insertarInicio(productoInicio);

                    System.out.println("Producto insertado al inicio correctamente");
                    break;

                case 2:

                    // Se solicitan los datos del nuevo producto
                    System.out.print("Nombre: ");
                    String nombreFinal = sc.nextLine();

                    System.out.print("Precio: ");
                    double precioFinal = sc.nextDouble();
                    sc.nextLine();

                    System.out.print("Categoria: ");
                    String categoriaFinal = sc.nextLine();

                    System.out.print("Fecha de vencimiento: ");
                    String fechaFinal = sc.nextLine();

                    System.out.print("Cantidad: ");
                    int cantidadFinal = sc.nextInt();
                    sc.nextLine();

                    // Creación del objeto Producto
                    Producto productoFinal = new Producto(
                            nombreFinal,
                            precioFinal,
                            categoriaFinal,
                            fechaFinal,
                            cantidadFinal
                    );

                    // Inserción del producto al final de la lista enlazada
                    lista.insertarFinal(productoFinal);

                    System.out.println("Producto insertado al final correctamente");
                    break;

                case 3:
                    // Recorre la lista enlazada e imprime cada nodo
                    lista.mostrarLista();
                    break;

                case 4:

                    // Se solicita el nombre del producto a modificar
                    System.out.print("Nombre del producto a modificar: ");
                    String buscar = sc.nextLine();

                    // Nuevos datos que reemplazarán los actuales
                    System.out.print("Nuevo nombre: ");
                    String nuevoNombre = sc.nextLine();

                    System.out.print("Nuevo precio: ");
                    double nuevoPrecio = sc.nextDouble();
                    sc.nextLine();

                    System.out.print("Nueva categoria: ");
                    String nuevaCategoria = sc.nextLine();

                    System.out.print("Nueva fecha de vencimiento: ");
                    String nuevaFecha = sc.nextLine();

                    System.out.print("Nueva cantidad: ");
                    int nuevaCantidad = sc.nextInt();
                    sc.nextLine();

                    // Actualización del producto dentro de la lista
                    lista.modificar(
                            buscar,
                            nuevoNombre,
                            nuevoPrecio,
                            nuevaCategoria,
                            nuevaFecha,
                            nuevaCantidad
                    );

                    break;

                case 5:

                    // Se solicita el nombre del producto que se desea eliminar
                    System.out.print("Digite el nombre del producto a eliminar: ");
                    String eliminar = sc.nextLine();

                    // Eliminación del nodo correspondiente en la lista enlazada
                    lista.eliminar(eliminar);
                    break;

                case 6:

                    // Se solicita el nombre del producto al que se le agregará la imagen
                    System.out.print("Nombre del producto: ");
                    String nombreImagen = sc.nextLine();

                    System.out.print("Ruta de la imagen: ");
                    String ruta = sc.nextLine();

                    // Se agrega la ruta a la lista de imágenes del producto
                    lista.agregarImagenProducto(nombreImagen, ruta);
                    break;

                case 7:
                    // Recorre la lista y calcula los costos individuales y el total acumulado
                    lista.imprimirReporteCostos();
                    break;

                case 0:
                    // Finaliza la ejecución del programa
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opcion invalida");
            }

        } while (opcion != 0);

        sc.close();
    }
}