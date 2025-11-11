public class Maincalculadora {
    public static void main(String[] args) {
        Calculable Cbasica = new CalculadoraBasica();
        Calculable Cscience = new CalculadoraCientifica();

        System.out.println("Calculadora Basica");
        Cbasica.calcular(4,78);
        System.out.println("Calculadora cientifica");
        Cscience.calcular(4,78);
    }
}