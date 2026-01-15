import java.util.Scanner;

public class CurrencyConversion {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a USD :");
        double usd = scanner.nextDouble();
        double vnd = 26000;
        double convert = usd * vnd;
        System.out.println("Ti gia VND " + convert);

    }
}
