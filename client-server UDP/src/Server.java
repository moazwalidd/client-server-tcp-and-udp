import java.net.*;
import java.util.Random;


//note!!!: run server.java first, then run client.java:
public class Server {
    public static void main(String[] args) {
        DatagramSocket socket = null;
        try {
            socket = new DatagramSocket(9876);
            byte[] receiveBuffer = new byte[1024];
            byte[] sendBuffer;

            Random rand = new Random();
            int numberToGuess = rand.nextInt(10) + 1;
            System.out.println("Server started. Waiting for client guesses...");

            boolean gameRunning = true;
            while (gameRunning) {
                DatagramPacket receivePacket = new DatagramPacket(receiveBuffer, receiveBuffer.length);
                socket.receive(receivePacket);

                String clientGuess = new String(receivePacket.getData(), 0, receivePacket.getLength());
                int guess = Integer.parseInt(clientGuess);

                String response;
                if (guess < numberToGuess) {
                    response = "Too low";
                } else if (guess > numberToGuess) {
                    response = "Too high";
                } else {
                    response = "Correct! You win!";
                    gameRunning = false;
                }

                sendBuffer = response.getBytes();
                InetAddress clientAddress = receivePacket.getAddress();
                int clientPort = receivePacket.getPort();
                DatagramPacket sendPacket = new DatagramPacket(sendBuffer, sendBuffer.length, clientAddress, clientPort);
                socket.send(sendPacket);
            }

            System.out.println("Game ended. Closing server...");
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (socket != null && !socket.isClosed()) {
                socket.close();
            }
        }
    }
}