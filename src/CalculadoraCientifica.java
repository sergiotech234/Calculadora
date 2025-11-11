public class CalculadoraCientifica implements Calculable {
    @Override
    public int calcular(double a, double b) {
        System.out.println("Operaciones científicas:");
        System.out.println("Potencia: " + Math.pow(a, b));
        System.out.println("Raíz cuadrada de a: " + Math.sqrt(a));
        System.out.println("Seno de a (en radianes): " + Math.sin(a));
        System.out.println("Coseno de b (en radianes): " + Math.cos(b));
        return 0;
    }
}
