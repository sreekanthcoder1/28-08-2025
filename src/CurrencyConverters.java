import java.util.Scanner;

public class CurrencyConverters {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Your Amount:");
        double amount = sc.nextDouble();
        System.out.println("Enter Amount Convert from (EUR, INR, USD):");
        String fromConversion = sc.next().toUpperCase();

        System.out.println("Enter Amount Convert to (EUR, USD, INR):");
        String toConversion = sc.next().toUpperCase();

        double conversionRate = 0;

        switch (fromConversion) {
            case "USD":
                switch (toConversion) {
                    case "EUR":
                        conversionRate = 0.92; // Example rate
                        break;
                    case "INR":
                        conversionRate = 90.00;
                        break;
                    default:
                        System.out.println("Invalid target currency");
                        return;
                }
                break;
            case "EUR":
                switch (toConversion) {
                    case "USD":
                        conversionRate = 1.09;
                        break;
                    case "INR":
                        conversionRate = 89.00;
                        break;
                    default:
                        System.out.println("Invalid target currency");
                        return;
                }
                break;
            case "INR":
                switch (toConversion) {
                    case "USD":
                        conversionRate = 0.011;
                        break;
                    case "EUR":
                        conversionRate = 0.0112;
                        break;
                    default:
                        System.out.println("Invalid target currency");
                        return;
                }
                break;
            default:
                System.out.println("Invalid source currency");
                return;
        }

        double convertedAmount = amount * conversionRate;
        System.out.println(amount + " " + fromConversion + " = " + convertedAmount + " " + toConversion);
    }
}
