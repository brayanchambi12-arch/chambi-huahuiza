public class MiClase {

    static public int suma(int x, int y) {
        return x + y;
    }

    static public int suma(int x, int y, int z) {
        return x + y + z;
    }

    static public int resta(int w, int x, int y, int z) {
        return w - x - y - z;
    }

    static public int multiplicacion(int w, int x, int y, int z) {
        return w * x * y * z;
    }

    static public int division(int w, int x, int y, int z) {
        return w / x / y / z;
    }

    static public void main(String[] args) {
        System.out.println("Suma 2 numeros: " + suma(5, 4));
        System.out.println("Suma 4 numeros: " + suma(2, 3, 4, 5));
        System.out.println("Resta: " + resta(20, 5, 3, 2));
        System.out.println("Multiplicacion: " + multiplicacion(2, 3, 4, 5));
        System.out.println("Division: " + division(100, 2, 5, 2));
    }
}