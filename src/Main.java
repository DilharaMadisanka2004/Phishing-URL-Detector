
import java.util.Scanner;
import java.net.URI;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("==================================");
        System.out.println("       PHISHING URL DETECTOR");
        System.out.println("==================================");

        System.out.print("Enter Website URL: ");

        String url = input.nextLine().trim();

        int score = 0;

        try {

            URI uri = URI.create(url);

            String host = uri.getHost();

            if (host == null ||
                    uri.getScheme() == null ||
                    !(uri.getScheme().equalsIgnoreCase("http")
                            || uri.getScheme().equalsIgnoreCase("https"))) {

                System.out.println("Invalid URL!");
                input.close();
                return;
            }

            System.out.println("\n--- SECURITY ANALYSIS ---");

            if (url.length() > 75) {
                score++;
                System.out.println("Warning: URL is too long");
            }

            if (!uri.getScheme().equalsIgnoreCase("https")) {
                score++;
                System.out.println("Warning: HTTPS is not used");
            }

            if (host.matches("\\d{1,3}(\\.\\d{1,3}){3}")) {
                score++;
                System.out.println("Warning: IP address detected");
            }

            if (url.contains("@")) {
                score++;
                System.out.println("Warning: @ symbol detected");
            }

            if (host.split("\\.").length > 4) {
                score++;
                System.out.println("Warning: Many subdomains detected");
            }

            System.out.println("\n==================================");
            System.out.println("         SECURITY REPORT");
            System.out.println("==================================");

            System.out.println("Risk Score: " + score + "/5");

            if (score <= 1) {

                System.out.println("Risk Level: LOW");
                System.out.println("Result: No major warning signs detected.");

            } else if (score <= 3) {

                System.out.println("Risk Level: MEDIUM");
                System.out.println("Result: Suspicious indicators found.");

            } else {

                System.out.println("Risk Level: HIGH");
                System.out.println("Result: Multiple suspicious indicators found.");

            }

            System.out.println("==================================");

        } catch (Exception e) {

            System.out.println("Invalid URL format!");

        }

        input.close();
    }
}
