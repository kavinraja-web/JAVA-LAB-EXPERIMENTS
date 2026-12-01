package observation;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.InetAddress;

public class OBS10SERVER {

    public static void main(String[] args) {

        int port = 5000;

        try {
            // Server IP and Hostname
            InetAddress serverAddress = InetAddress.getLocalHost();

            System.out.println("Server Host Name: "
                    + serverAddress.getHostName());

            System.out.println("Server IP Address: "
                    + serverAddress.getHostAddress());

            ServerSocket serverSocket = new ServerSocket(port);

            System.out.println("Server is waiting for client...");

            Socket socket = serverSocket.accept();

            System.out.println("Client connected.");

            // Client IP and Hostname
            InetAddress clientAddress = socket.getInetAddress();

            System.out.println("Client Host Name: "
                    + clientAddress.getHostName());

            System.out.println("Client IP Address: "
                    + clientAddress.getHostAddress());

            BufferedReader in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));

            PrintWriter out = new PrintWriter(
                    socket.getOutputStream(), true);

            String message = in.readLine();

            System.out.println("Server: Received: " + message);

            String reply = message;

            out.println(reply);

            System.out.println("Server: " + reply);

            socket.close();
            serverSocket.close();

            System.out.println("Server: Socket Closed");

        } catch (Exception e) {
            System.out.println("Server Error: " + e.getMessage());
        }
    }
}