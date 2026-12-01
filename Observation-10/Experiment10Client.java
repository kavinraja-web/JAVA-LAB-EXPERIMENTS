package observation;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ConnectException;
import java.net.InetAddress;
import java.net.Socket;

public class OBS10CLIENT {

    public static void main(String[] args) {

        int port = 5000;
        Socket socket = null;

        try {
            String ip = "10.35.142.243";

            // Client Hostname and IP
            InetAddress clientAddress = InetAddress.getLocalHost();

            System.out.println("Client Host Name: "
                    + clientAddress.getHostName());

            System.out.println("Client IP Address: "
                    + clientAddress.getHostAddress());

            // Server Hostname and IP
            InetAddress serverAddress = InetAddress.getByName(ip);

            System.out.println("Server Host Name: "
                    + serverAddress.getHostName());

            System.out.println("Server IP Address: "
                    + serverAddress.getHostAddress());

            socket = new Socket(ip, port);

            PrintWriter out = new PrintWriter(
                    socket.getOutputStream(), true);

            BufferedReader in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));

            String message = "Hello Server";

            System.out.println("Client: " + message);

            out.println(message);

            String reply = in.readLine();

            System.out.println("Client: Reply: " + reply);

        } catch (ConnectException e) {
            System.out.println("Unable to connect to the server.");

        } catch (Exception e) {
            System.out.println("Unable to connect to the server.");

        } finally {
            if (socket != null && !socket.isClosed()) {
                try {
                    socket.close();
                } catch (Exception ignored) {
                }

                System.out.println("Client: Socket Closed");
            }
        }

        System.out.println("================");
        System.out.println("KAVINRAJA A R");
        System.out.println("2117250020194");
        System.out.println("================");
    }
}