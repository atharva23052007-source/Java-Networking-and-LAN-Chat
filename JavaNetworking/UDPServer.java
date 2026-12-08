
import java.net.*;

public class UDPServer {
    public static void main(String[] args) {
        try {
            DatagramSocket socket = new DatagramSocket(5001);

            System.out.println("UDP Server Waiting...");

            byte[] receiveData = new byte[1024];

            DatagramPacket receivePacket =
                new DatagramPacket(receiveData, receiveData.length);

            socket.receive(receivePacket);

            String message = new String(
                receivePacket.getData(),
                0,
                receivePacket.getLength()
            );

            System.out.println("Client says: " + message);

            String response = "Hello Client!";
            byte[] sendData = response.getBytes();

            DatagramPacket sendPacket = new DatagramPacket(
                sendData,
                sendData.length,
                receivePacket.getAddress(),
                receivePacket.getPort()
            );

            socket.send(sendPacket);

            socket.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
