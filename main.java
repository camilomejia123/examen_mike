import java.util.Scanner;

public class main {
    public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);
            guerrero guerrero = null;
            mago mago = null;
            arquero arquero = null;
            int opcion;
            do {
                System.out.println("Seleccione el tipo de personaje a crear:");
                System.out.println("1. Guerrero");
                System.out.println("2. Mago");
                System.out.println("3. Arquero");
                System.out.println("4. Salir");
                opcion = scanner.nextInt();
                scanner.nextLine();
                switch (opcion) {
                    case 1:
                        System.out.print("Ingrese el nombre del Guerrero: ");
                        String nombreG = scanner.nextLine();
                        System.out.print("Ingrese la edad: ");
                        int edadG = scanner.nextInt();
                        scanner.nextLine();
                        System.out.print("Ingrese la habilidad especial: ");
                        String habilidadG = scanner.nextLine();
                        guerrero guerrero1 = new guerrero(nombreG, edadG, "Guerrero", habilidadG);
                        guerrero1.mostrarInfo();
                        break;
                    case 2:
                        System.out.print("Ingrese el nombre del Mago: ");
                        String nombreM = scanner.nextLine();
                        System.out.print("Ingrese la edad: ");
                        int edadM = scanner.nextInt();
                        scanner.nextLine();
                        System.out.print("Ingrese la habilidad especial: ");
                        String habilidadM = scanner.nextLine();
                        mago mago1 = new mago(nombreM, edadM, "Mago", habilidadM);
                        mago1.mostrarInfo();
                        break;
                    case 3:
                        System.out.print("Ingrese el nombre del Arquero: ");
                        String nombreA = scanner.nextLine();
                        System.out.print("Ingrese la edad: ");
                        int edadA = scanner.nextInt();
                        scanner.nextLine();
                        System.out.print("Ingrese la habilidad especial: ");
                        String habilidadA = scanner.nextLine();
                        arquero arquero1 = new arquero(nombreA, edadA, "Arquero", habilidadA);
                        arquero1.mostrarInfo();
                        break;
                    case 4:
                        System.out.println("Saliendo...");
                        break;
                    default:
                        System.out.println("Opción no válida. Intente de nuevo.");
                }
            } while (opcion != 4);
            scanner.close();
        }
}
