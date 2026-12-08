import java.io.*;
import java.net.*;
import java.util.Scanner;

public class TCPClient {
    // Replace this with the server computer's current IPv4 address.
    private static final String SERVER_IP = "192.168.137.107";
    private static final int PORT = 5000;

    public static void main(String[] args) {
        try (
            Socket socket = new Socket(SERVER_IP, PORT);
            BufferedReader serverInput = new BufferedReader(
                new InputStreamReader(socket.getInputStream()));
            PrintWriter serverOutput = new PrintWriter(
                socket.getOutputStream(), true);
            Scanner keyboard = new Scanner(System.in)
        ) {
            System.out.println("Connected to chat server.");

            // The server asks for the user's name.
            System.out.println(serverInput.readLine());
            String name = keyboard.nextLine();
            serverOutput.println(name);

            // A separate thread continuously receives messages.
            Thread receiver = new Thread(() -> {
                try {
                    String message;
                    while ((message = serverInput.readLine()) != null) {
                        System.out.println();
                        System.out.println(message);
                        System.out.print("> ");
                    }
                } catch (IOException e) {
                    System.out.println("\nConnection to server closed.");
                }
            });
            receiver.setDaemon(true);
            receiver.start();

            System.out.println("You can now chat. Type /quit to exit.");

            while (keyboard.hasNextLine()) {
                String message = keyboard.nextLine();
                serverOutput.println(message);

                if (message.equalsIgnoreCase("/quit")) {
                    break;
                }
                System.out.print("> ");
            }
        } catch (ConnectException e) {
            System.out.println("Could not connect. Check that the server is running,");
            System.out.println("the server IP is correct, and Windows Firewall allows port 5000.");
        } catch (IOException e) {
            System.out.println("Client error: " + e.getMessage());
        }
    }
}
