package portchecker;

import java.net.Socket;
import java.util.Scanner;

public class PortChecker {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Port Checker ===");

        System.out.print("Enter IP Address: ");
        String ip = scanner.nextLine().trim();

        System.out.print("Enter Port Number: ");
        int port = Integer.parseInt(scanner.nextLine().trim());

        // Validate BEFORE attempting connection
        if (port < 1 || port > 65535) {
            System.out.println("Invalid port number. Must be between 1 and 65535.");
            scanner.close();
            return;
        }

        // Try-with-resources automatically closes the socket
        try (Socket socket = new Socket(ip, port)) {
            System.out.println("Port " + port + " is OPEN on " + ip);
        } catch (Exception e) {
            System.out.println("Port " + port + " is CLOSED on " + ip);
        }

        scanner.close();
    }
}