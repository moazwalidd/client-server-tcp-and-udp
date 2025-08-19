import java.io.*;
import java.net.*;
import java.util.Scanner;


//note!!!: run server.java first then client.java
public class Client {
    public static void main(String[] args) {
        String host = "localhost";
        int port = 1234;

        try (Socket socket = new Socket(host, port);
             BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
             Scanner scanner = new Scanner(System.in)) {

            System.out.println("Connected to server.");
            String input;

            while (true) {
                System.out.print("Enter rock, paper, scissors or quit: ");
                input = scanner.nextLine().toLowerCase();

                out.println(input);

                if (input.equals("quit")) {
                    System.out.println("You quited the game.");
                    break;
                }

                String response = in.readLine();
                System.out.println(response);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
