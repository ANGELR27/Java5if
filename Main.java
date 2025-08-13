import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // 1. Sistema de Facturación para un Supermercado

        Scanner sc = new Scanner(System.in);

        System.out.println("----- Sistema de Facturación -----");
        System.out.print("Ingrese el total de la compra: ");
        double totalCompra = sc.nextDouble();
        System.out.print("Ingrese el total de productos comprados: ");
        int productos = sc.nextInt();
        sc.nextLine();
        System.out.print("¿Tienes membresía? (si/no): ");
        String membresia = sc.nextLine().toLowerCase();

        if (membresia.equals("si")) {
            totalCompra *= 0.9;
        }
        if (productos > 10) {
            totalCompra *= 0.95;
        }
        System.out.println("El total a pagar es: $" + totalCompra);


        //2. Clasificación de Mascotas en una Veterinaria
        System.out.println("Clasificación de Mascotas en una Veterinaria");
        System.out.println("ingresa el tipo de animal");
        String tipoAnimal = sc.nextLine().trim().toLowerCase();
        System.out.println("Ingresa su edad ");
        int edad = sc.nextInt();

        switch (tipoAnimal) {
            case "perro":
                if (edad >= 5){
                    System.out.println("se recomienda una vacunación adicional");
//                    System.out.println(" Veterinario asignado : Jhon Doe - Especialista en Perros");
//                } else {
                    System.out.println("Veterinario asignado : Jhon Doe - Especialista en Perros");
                }

                break;
            case "gato":
                if (edad >= 5){
                    System.out.println("se recomienda una vacunación adicional");
                }
                System.out.println("Veterinario asignado : Pedro Rose - Especialista en Gatos");
                break;
            case "ave":
                System.out.println("Veterinario asignada : Roxana Filo - Especialista en Aves");
                break;
            case "rata":
                System.out.println("Veterinario asignado : Alex Leno - Especialista en ratas");
                break;
            case "pez":
                System.out.println("Veterinario asignada : Andrea Mide - Especialista en peces");
                break;
            case "hamster":
                System.out.println("Veterinario asignada : Luisa silve - Especialista en Hamsters");
                break;
                default:
                    System.out.println("No trabajamos con el tipo de animal");


        // Control de Acceso a un Parqueadero

                    System.out.println("----Control de Acceso a un Parqueadero----");
                    System.out.println("Carros = 20$");
                    System.out.println("Motos = 10$");
                    System.out.println("Bicicletas = 5$");
                    System.out.println("Vehículos que lleguen después de las 20:00 hrs tendrán un recargo del 20%");


                    System.out.print("Ingresa el tipo de vehículo: ");
                    String tipoVehiculo = sc.nextLine().trim().toLowerCase();

                    System.out.print("Ingresa la hora de llegada (0-23): ");
                    int hora = sc.nextInt();


                    double pCarro = 20;
                    double pMoto = 10;
                    double pBicicleta = 5;
                    double total = 0;

                    switch (tipoVehiculo) {
                        case "carro":
                            total = pCarro;
                            break;
                        case "moto":
                            total = pMoto;
                            break;
                        case "bicicleta":
                            total = pBicicleta;
                            break;
                        default:
                            System.out.println("Tipo de vehículo no válido.");
                            return;
                    }
                    if (hora >= 20) {
                        total = total + (total * 0.20);
                    }
                    
                    System.out.println("El costo total del parqueo es: $" + total);



                    //4 Promociones en una Tienda de Ropa
                    System.out.println("----Promociones en una Tienda de Ropa----");
                    System.out.println("Camisa = 25$");
                    System.out.println("Pantalón = 40$");
                    System.out.println("Chaqueta = 60$");
                    System.out.println("Si compras más de 5 unidades, tienes un 15% de descuento sobre el total");

                    System.out.print("Ingresa el tipo de prenda: ");
                    String tipoPrenda = sc.nextLine().trim().toLowerCase();

                    System.out.print("Ingresa la cantidad de prendas: ");
                    int cantidad = sc.nextInt();


                    double pCamisa = 25;
                    double pPantalon = 40;
                    double pChaqueta = 60;
                    double totalR = 0;

                    switch (tipoPrenda) {
                        case "camisa":
                            totalR = pCamisa * cantidad;
                            break;
                        case "pantalon":
                            totalR = pPantalon * cantidad;
                            break;
                        case "chaqueta":
                            totalR = pChaqueta * cantidad;
                            break;
                        default:
                            System.out.println("Tipo de prenda no válido.");
                            return;
                    }

                    if (cantidad > 5) {
                        totalR = totalR - (totalR * 0.15);
                    }

                    System.out.println("El total a pagar es: $" + totalR);

                    sc.close();







        }
    }
}
