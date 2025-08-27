public class Latte extends Coffee {
    // Atributos para el tipo de leche y sabor de sirope
    String milkType;
    String syrupFlavor;

    // Constructor parametrizado
    public Latte(String name, String roast, double price, String milkType, String syrupFlavor) {
        super(name, roast, price); // Llama al constructor de Coffee
        this.milkType = milkType;
        this.syrupFlavor = syrupFlavor;
    }

    // Método para imprimir detalles del latte
    public void printLatteDetails() {
        String flavorText = syrupFlavor.equalsIgnoreCase("none") ? "no flavor" : syrupFlavor + " flavor";
        System.out.println("Your latte has " + milkType + " and " + flavorText + ". Your total bill is $" + price);
    }
}
