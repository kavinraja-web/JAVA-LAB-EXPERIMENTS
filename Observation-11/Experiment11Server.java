package observation;

import java.net.ServerSocket;
import java.net.Socket;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.sql.*;
import java.util.ArrayList;

public class obs11SERVER {

    // Convert MySQL errors into custom messages
    static String getErrorMessage(SQLException e) {

        int code = e.getErrorCode();
        String state = e.getSQLState();
        String message = e.getMessage();

        if (message != null) {
            message = message.toLowerCase();
        }

        // Wrong username or password
        if (code == 1045 ||
            (message != null && message.contains("access denied for user"))) {

            return "Authentication failed / Access denied error.";
        }

        // Database does not exist
        if (code == 1049 ||
            (message != null && message.contains("unknown database"))) {

            return "Connection failed / Unknown database error.";
        }

        // Table does not exist
        if (code == 1146 ||
            (message != null && message.contains("doesn't exist"))) {

            return "SQL Exception: Table doesn't exist.";
        }

        // SQL syntax error
        if (code == 1064) {
            return "SQLSyntaxErrorException.";
        }

        // Database access denied
        if (code == 1044) {
            return "Access denied to the selected database.";
        }

        // Unknown column
        if (code == 1054) {
            return "SQL Exception: Unknown column.";
        }

        // SELECT permission denied
        if (code == 1142) {
            return "Access denied to execute SELECT on the table.";
        }

        // Connection errors
        if (state != null && state.startsWith("08")) {
            return "Unable to connect to database.";
        }

        // SQL errors
        if (state != null && state.startsWith("42")) {
            return "SQL Exception: Invalid table or SQL statement.";
        }

        return "Database error.";
    }

    public static void main(String[] args) {

        int port = 5000;

        try (ServerSocket server = new ServerSocket(port)) {

            System.out.println("Server started...");
            System.out.println("Waiting for client...");

            while (true) {

                Socket socket = server.accept();

                System.out.println("\nClient connected!");

                try (
                    DataInputStream in = new DataInputStream(
                            socket.getInputStream());

                    DataOutputStream out = new DataOutputStream(
                            socket.getOutputStream())
                ) {

                    // Receive inputs from Client
                    String url = in.readUTF();
                    String username = in.readUTF();
                    String password = in.readUTF();
                    String table = in.readUTF();

                    System.out.println("Database URL received");
                    System.out.println("Username received");
                    System.out.println("Table received: " + table);

                    // Validate table name
                    if (!table.matches("[a-zA-Z0-9_]+")) {

                        out.writeUTF("ERROR");
                        out.writeUTF("Invalid table name.");
                        out.flush();

                        System.out.println("Invalid table name.");
                        continue;
                    }

                    String query = "SELECT * FROM `" + table + "`";

                    try (
                        Connection con = DriverManager.getConnection(
                                url, username, password);

                        PreparedStatement ps = con.prepareStatement(query);

                        ResultSet rs = ps.executeQuery()
                    ) {

                        ResultSetMetaData md = rs.getMetaData();
                        int columns = md.getColumnCount();

                        ArrayList<String[]> records = new ArrayList<>();

                        // Store records
                        while (rs.next()) {

                            String[] row = new String[columns];

                            for (int i = 0; i < columns; i++) {
                                row[i] = rs.getString(i + 1);
                            }

                            records.add(row);
                        }

                        // Empty table exception
                        if (records.isEmpty()) {

                            out.writeUTF("ERROR");
                            out.writeUTF(
                                "Table is empty. No records found."
                            );
                            out.flush();

                            System.out.println(
                                "Empty Table Exception: No records found."
                            );

                            continue;
                        }

                        // Send SUCCESS
                        out.writeUTF("SUCCESS");

                        // Send column count
                        out.writeInt(columns);

                        // Send column names
                        for (int i = 1; i <= columns; i++) {
                            out.writeUTF(md.getColumnName(i));
                        }

                        // Send record count
                        out.writeInt(records.size());

                        // Send data
                        for (String[] row : records) {

                            for (String value : row) {
                                out.writeUTF(
                                    value == null ? "NULL" : value
                                );
                            }
                        }

                        out.flush();

                        System.out.println("Total records sent: "
                                + records.size());

                        System.out.println("Records sent successfully!");

                    } catch (SQLException e) {

                        // Send custom database error to Client
                        String error = getErrorMessage(e);

                        out.writeUTF("ERROR");
                        out.writeUTF(error);
                        out.flush();

                        System.out.println("Database Error: " + error);
                    }

                } catch (Exception e) {

                    System.out.println("Client Error: " + e.getMessage());

                } finally {

                    socket.close();
                    System.out.println("Client disconnected.");
                }
            }

        } catch (Exception e) {

            System.out.println("Server Error: " + e.getMessage());
        }
    }
}