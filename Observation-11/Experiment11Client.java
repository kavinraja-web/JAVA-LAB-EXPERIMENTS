package observation;

import java.net.Socket;
import java.net.ConnectException;
import java.util.Scanner;
import java.io.DataInputStream;
import java.io.DataOutputStream;

public class obs11Client {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter Database URL: ");
        String url = input.nextLine().trim();

        System.out.print("Enter Username: ");
        String username = input.nextLine().trim();

        System.out.print("Enter Password: ");
        String password = input.nextLine();

        System.out.print("Enter Table Name: ");
        String table = input.nextLine().trim();

        try (
            Socket socket = new Socket("localhost", 5000);

            DataInputStream in = new DataInputStream(
                    socket.getInputStream());

            DataOutputStream out = new DataOutputStream(
                    socket.getOutputStream())
        ) {

            // Send details to Server
            out.writeUTF(url);
            out.writeUTF(username);
            out.writeUTF(password);
            out.writeUTF(table);
            out.flush();

            // Receive status
            String status = in.readUTF();

            // Error handling
            if (status.equals("ERROR")) {

                String error = in.readUTF();

                System.out.println("\n" + error);
            }

            // Successful connection
            else if (status.equals("SUCCESS")) {

                int columns = in.readInt();

                String[] columnNames = new String[columns];

                // Receive column names
                for (int i = 0; i < columns; i++) {
                    columnNames[i] = in.readUTF();
                }

                // Receive record count
                int rows = in.readInt();

                System.out.println("\nStudent Details");
                System.out.println("==============================");

                // Empty table
                if (rows == 0) {

                    System.out.println("No records found.");

                } else {

                    // Display records
                    for (int r = 0; r < rows; r++) {

                        System.out.println("\nRecord " + (r + 1));

                        for (int c = 0; c < columns; c++) {

                            String value = in.readUTF();

                            System.out.println(
                                    columnNames[c] + " : " + value);
                        }

                        System.out.println(
                                "------------------------------");
                    }

                    System.out.println("\nTotal records: " + rows);
                }
            }

        } catch (ConnectException e) {

            System.out.println("\nServer connection failed.");

        } catch (Exception e) {

            System.out.println("\nClient Error: " + e.getMessage());

        } finally {

            input.close();
        }
        System.out.println("================");  
        System.out.println("KAVINRAJA A R");         
        System.out.println("2117250020194");         
        System.out.println("================"); 
    }
}