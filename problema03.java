import java.util.Scanner;

public class problema03 {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        String entrada, vip, acompanado;
        int edad;

        System.out.print("¿Tiene entrada? (si/no): ");
        entrada = teclado.nextLine();

        if (entrada.equalsIgnoreCase("si")) {

            System.out.print("Ingrese su edad: ");
            edad = teclado.nextInt();

            teclado.nextLine(); // limpiar buffer

            if (edad >= 18) {

                System.out.print("¿Compró entrada VIP? (si/no): ");
                vip = teclado.nextLine();

                if (vip.equalsIgnoreCase("si")) {
                    System.out.println("Ingreso a zona VIP");
                } else {
                    System.out.println("Ingreso a zona general");
                }

            } else {

                System.out.print("¿Está acompañado por un adulto? (si/no): ");
                acompanado = teclado.nextLine();

                if (acompanado.equalsIgnoreCase("si")) {
                    System.out.println("Ingreso permitido con acompañante");
                } else {
                    System.out.println("No puede ingresar solo");
                }
            }

        } else {

            System.out.println("No puede ingresar al concierto");
        }

        teclado.close();
    }
}
