package teatromoro5;

import java.util.ArrayList;
import java.util.Scanner;

public class TeatroMoro5 {

    static String nombreTeatro = "Teatro Moro";
    static double ingresosTotales = 0;
    static int totalVentas = 0;

    static ArrayList<Venta> ventas = new ArrayList<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\nSistema De Venta De Entradas Del " + nombreTeatro);
            System.out.println("1. Comprar entrada");
            System.out.println("2. Ver resumen de ventas");
            System.out.println("3. Generar boleta");
            System.out.println("4. Calcular ingresos totales");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opcion: ");
            opcion = sc.nextInt();

            switch(opcion){
                case 1 -> comprarEntrada(sc);
                case 2 -> verResumen();
                case 3 -> generarBoleta();
                case 4 -> mostrarIngresos();
                case 5 -> System.out.println("\nGracias por su compra\n");
                default -> System.out.println("\nOpcion invalida\n");
            }

        } while(opcion != 5);

        sc.close();
    }

    public static void comprarEntrada(Scanner sc){
        String ubicacion;
        double precioBase = 0;
        double descuento = 0;
        double precioFinal;

        System.out.println("\nElija ubicacion:");
        System.out.println("1. VIP ($20000)");
        System.out.println("2. Platea ($15000)");
        System.out.println("3. Balcon ($10000)");
        int opcionUbicacion = sc.nextInt();

        switch(opcionUbicacion){
            case 1 -> { ubicacion = "VIP"; precioBase = 20000; }
            case 2 -> { ubicacion = "Platea"; precioBase = 15000; }
            case 3 -> { ubicacion = "Balcon"; precioBase = 10000; }
            default -> {
                System.out.println("Opcion invalida. Compra cancelada.");
                return;
            }
        }

        System.out.print("Es estudiante? (si/no): ");
        String estudiante = sc.next();
        if(estudiante.equalsIgnoreCase("si")){
            descuento = 0.10;
        } else {
            System.out.print("Es persona de tercera edad? (si/no): ");
            String terceraEdad = sc.next();
            if(terceraEdad.equalsIgnoreCase("si")){
                descuento = 0.15;
            }
        }

        precioFinal = precioBase - (precioBase * descuento);

        boolean confirmado = false;
        while(true){
            System.out.println("\nDetalle de la compra:");
            System.out.println("Ubicacion: " + ubicacion);
            System.out.println("Costo base: $" + (int)precioBase);
            System.out.println("Descuento aplicado: " + (int)(descuento*100) + "%");
            System.out.println("Precio final: $" + (int)precioFinal);
            System.out.print("Confirma la compra? (si/no): ");
            String respuesta = sc.next();

            if(respuesta.equalsIgnoreCase("si")){
                confirmado = true;
                break;
            } else if(respuesta.equalsIgnoreCase("no")){
                System.out.println("\nCompra cancelada.\n");
                return;
            } else {
                System.out.println("\nEntrada invalida. Intente nuevamente.\n");
            }
        }

        if(confirmado){
            Venta nuevaVenta = new Venta(ubicacion, precioBase, descuento, precioFinal);
            ventas.add(nuevaVenta);

            ingresosTotales += precioFinal;
            totalVentas++;

            System.out.println("\nCompra realizada con exito!\n");
        }
    }

    public static void verResumen(){
        if(ventas.isEmpty()){
            System.out.println("\nNo hay ventas registradas.\n");
            return;
        }

        System.out.println("\nResumen de Ventas");
        for(Venta v : ventas){
            System.out.println("Ubicacion: " + v.ubicacion +
                               " | Costo final: $" + (int)v.precioFinal +
                               " | Descuento aplicado: " + (int)(v.descuento*100) + "%");
        }
    }

    public static void generarBoleta(){
        if(ventas.isEmpty()){
            System.out.println("\nNo hay ventas registradas.\n");
            return;
        }

        for(Venta v : ventas){
            System.out.println("-------------------------------");
            System.out.println("         " + nombreTeatro);
            System.out.println("-------------------------------");
            System.out.println("Ubicacion: " + v.ubicacion);
            System.out.println("Costo Base: $" + (int)v.precioBase);
            System.out.println("Descuento Aplicado: " + (int)(v.descuento*100) + "%");
            System.out.println("Costo Final: $" + (int)v.precioFinal);
            System.out.println("-------------------------------");
            System.out.println("Gracias por su visita al " + nombreTeatro);
            System.out.println("-------------------------------\n");
        }
    }

    public static void mostrarIngresos(){
        System.out.println("\nIngresos totales acumulados: $" + (int)ingresosTotales);
        System.out.println("Total de entradas vendidas: " + totalVentas + "\n");
    }
}

class Venta {
    String ubicacion;
    double precioBase;
    double descuento;
    double precioFinal;

    public Venta(String ubicacion, double precioBase, double descuento, double precioFinal){
        this.ubicacion = ubicacion;
        this.precioBase = precioBase;
        this.descuento = descuento;
        this.precioFinal = precioFinal;
    }
}
