import java.util.Scanner;

public class RegistroCompras {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Ingresar datos
        System.out.print("Ingrese el nombre del cliente: ");
        String nombre = sc.nextLine();

        System.out.print("Ingrese compra 1: ");
        double compra1 = sc.nextDouble();

        System.out.print("Ingrese compra 2: ");
        double compra2 = sc.nextDouble();

        System.out.print("Ingrese compra 3: ");
        double compra3 = sc.nextDouble();

        // Calcular total y promedio
        double totalCompras = compra1 + compra2 + compra3;
        double promedioCompras = totalCompras / 3;

        // Mostrar resultados
        System.out.println("\n===== RESULTADOS =====");
        System.out.println("Cliente           : " + nombre);
        System.out.println("Total compras     : " + totalCompras);
        System.out.println("Promedio compras  : " + promedioCompras);
    }
}
