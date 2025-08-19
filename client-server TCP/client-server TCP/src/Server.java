import java.io.*;
import java.net.*;
import java.util.Random;


//note!!!: run server.java first then client.java
public class Server {
    public static void main(String[] args) {
        int port = 1234;
        String[] choices = {"rock", "paper", "scissors"};
        Random random = new Random();

        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Server started. Waiting for client...");

            Socket socket = serverSocket.accept();
            System.out.println("Client connected.");

            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

            String clientChoice;
            while ((clientChoice = in.readLine()) != null) {
                if (clientChoice.equalsIgnoreCase("quit")) {
                    System.out.println("Client quit the game.");
                    break;
                }

                String serverChoice = choices[random.nextInt(choices.length)];
                String result = getResult(clientChoice, serverChoice);

                out.println("Server choice: " + serverChoice + " | " + result);
            }

            socket.close();
            System.out.println("Server stopped.");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static String getResult(String client, String server) {
        if (client.equalsIgnoreCase(server)) {
            return "Draw";
        } else if (
                (client.equalsIgnoreCase("rock") && server.equals("scissors")) ||
                        (client.equalsIgnoreCase("paper") && server.equals("rock")) ||
                        (client.equalsIgnoreCase("scissors") && server.equals("paper"))
        ) {
            return "You win";
        } else {
            return "You lose";
        }
    }
}
