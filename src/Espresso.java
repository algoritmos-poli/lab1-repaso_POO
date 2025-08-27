public class Espresso extends Coffee {
    // Atributo para almacenar el número de shots
    int numberOfShots;

    // Constructor parametrizado
    public Espresso(String name, String roast, double price, int numberOfShots) {
        super(name, roast, price); // Llama al constructor de Coffee
        this.numberOfShots = numberOfShots;
    }

    // Método para imprimir detalles del espresso
    public void printEspressoDetails() {
        double total = price * numberOfShots;
        System.out.println("You asked for " + numberOfShots + " servings! Every serving of Espresso costs $" + price + ". Your total bill is $" + total);
    }
}
