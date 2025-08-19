import java.net.*;
import java.util.Scanner;


//note!!!: run server.java first, then run client.java:
public class Client {
    public static void main(String[] args) {
        DatagramSocket socket = null;
        Scanner scanner = new Scanner(System.in);

        try {
            socket = new DatagramSocket();
            InetAddress serverAddress = InetAddress.getByName("localhost");
            byte[] sendBuffer;
            byte[] receiveBuffer = new byte[1024];

            boolean gameRunning = true;
            while (gameRunning) {
                System.out.print("Enter your guess (1-10): ");
                String guess = scanner.nextLine();

                sendBuffer = guess.getBytes();
                DatagramPacket sendPacket = new DatagramPacket(sendBuffer, sendBuffer.length, serverAddress, 9876);
                socket.send(sendPacket);

                DatagramPacket receivePacket = new DatagramPacket(receiveBuffer, receiveBuffer.length);
                socket.receive(receivePacket);
                String response = new String(receivePacket.getData(), 0, receivePacket.getLength());
                System.out.println("Server says: " + response);

                if (response.contains("Correct")) {
                    gameRunning = false;
                }
            }

            System.out.println("Game finished.");
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (socket != null && !socket.isClosed()) {
                socket.close();
            }
            scanner.close();
        }
    }
}
