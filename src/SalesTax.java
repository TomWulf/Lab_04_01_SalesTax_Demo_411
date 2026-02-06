//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {


    double price = 100.0; // Example price
    double taxRate = 0.05; // Example tax rate (7%)
    double tax = price * taxRate; // Calculate the tax
    double totalPrice = price + tax; // Calculate the total price including tax

    // Print the total price
    System.out.println("Total Price (including tax): $" + totalPrice);
    System.out.println(" The Tax  on " + price + " is $" + tax);

}
