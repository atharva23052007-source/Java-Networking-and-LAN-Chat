import java.io.*;
import java.net.*;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class TCPServer {
    private static final int PORT = 5000;
    private static final Set<ClientHandler> clients = ConcurrentHashMap.newKeySet();

    public static void main(String[] args) {
        System.out.println("TCP Chat Server started on port " + PORT);

        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            while (true) {
                Socket socket = serverSocket.accept();
                ClientHandler client = new ClientHandler(socket);
                clients.add(client);
                client.start();
            }
        } catch (IOException e) {
            System.out.println("Server error: " + e.getMessage());
        }
    }

    private static void broadcast(String message, ClientHandler sender) {
        for (ClientHandler client : clients) {
            if (client != sender) {
                client.send(message);
            }
        }
    }

    private static class ClientHandler extends Thread {
        private final Socket socket;
        private PrintWriter out;
        private String name = "Guest";

        ClientHandler(Socket socket) {
            this.socket = socket;
        }

        public void send(String message) {
            if (out != null) {
                out.println(message);
            }
        }

        @Override
        public void run() {
            try (
                BufferedReader in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));
                PrintWriter writer = new PrintWriter(socket.getOutputStream(), true)
            ) {
                out = writer;
                out.println("Enter your name:");
                String enteredName = in.readLine();
                if (enteredName == null || enteredName.trim().isEmpty()) {
                    return;
                }

                name = enteredName.trim();
                System.out.println(name + " connected.");
                broadcast("*** " + name + " joined the chat ***", this);

                String message;
                while ((message = in.readLine()) != null) {
                    if (message.equalsIgnoreCase("/quit")) {
                        break;
                    }
                    if (!message.trim().isEmpty()) {
                        String formatted = name + ": " + message;
                        System.out.println(formatted);
                        broadcast(formatted, this);
                    }
                }
            } catch (IOException e) {
                System.out.println(name + " disconnected unexpectedly.");
            } finally {
                clients.remove(this);
                broadcast("*** " + name + " left the chat ***", this);
                try {
                    socket.close();
                } catch (IOException ignored) {
                }
                System.out.println(name + " disconnected.");
            }
        }
    }
}
