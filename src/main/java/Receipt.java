import Interfaces.Price;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Receipt {

    public void print(Order order) {
        LocalDateTime orderDateTime = LocalDateTime.now();
        DateTimeFormatter fileNameFormat = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss-SSS");
        String fileName = "src/main/resources/Receipt" + orderDateTime.format(fileNameFormat) + ".txt";
        try {
            FileWriter fileWriter = new FileWriter(fileName);
            BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);
            bufferedWriter.write("------Pizza Receipts-------\n");
            bufferedWriter.write("Date: " + orderDateTime.toLocalDate() + " " + orderDateTime.toLocalTime().withNano(0) + "\n");
            for (Price pizza : order.getPizzas()) {
                bufferedWriter.write("Pizza: $" + pizza.getPrice());
                bufferedWriter.newLine();
            }
            for (Price drink : order.getDrinks()) {
                bufferedWriter.write("Drink: $" + drink.getPrice());
                bufferedWriter.newLine();
            }

            for (Price garlicKnot : order.getGarlicKnots()) {
                bufferedWriter.write("Drink :$" + garlicKnot.getPrice());
                bufferedWriter.newLine();
            }
            bufferedWriter.write("Total is :$" + order.getPrice());
            bufferedWriter.newLine();
            bufferedWriter.close();


        } catch (IOException e) {
            System.err.println("Could not save receipt: " + e.getMessage());

        }
    }
}
