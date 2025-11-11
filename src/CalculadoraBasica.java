public class CalculadoraBasica implements Calculable{
    @Override
    public int calcular(double a, double b) {
        System.out.println("Operaciones básicas:");
        System.out.println("Suma: " + (a + b));
        System.out.println("Resta: " + (a - b));
        System.out.println("Multiplicación: " + (a * b));
        System.out.println("División: " + (b != 0 ? (a / b) : "No se puede dividir entre cero"));
        return 0;
    }
}
