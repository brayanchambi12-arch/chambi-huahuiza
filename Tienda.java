import java.util.Scanner;

public class Tienda {public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        double compra, descuento, total;
        String membresia;

        System.out.print("Ingrese el monto de la compra: ");
        compra = teclado.nextDouble();

        teclado.nextLine(); // limpiar buffer

        System.out.print("¿Tiene membresía? (si/no): ");
        membresia = teclado.nextLine();

        if (compra > 100) {

            if (membresia.equalsIgnoreCase("si")) {
                descuento = compra * 0.20;
                total = compra - descuento;

                System.out.println("Descuento del 20%");
                System.out.println("Descuento: S/" + descuento);
                System.out.println("Total a pagar: S/" + total);

            } else {
                descuento = compra * 0.10;
                total = compra - descuento;

                System.out.println("Descuento del 10%");
                System.out.println("Descuento: S/" + descuento);
                System.out.println("Total a pagar: S/" + total);
            }

        } else {
            System.out.println("No aplica descuento");
        }

        teclado.close();
    }
}
