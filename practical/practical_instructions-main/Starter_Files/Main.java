import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import org.json.JSONArray;
import org.json.JSONObject;

public class Main {

    public static void main(String[] args) {
        // JDBC URL, username, and password of MySQL server
        String host = System.getenv("DB_HOST");
        String port = System.getenv("DB_PORT");
        String dbName = System.getenv("DB_NAME");
        String user = System.getenv("DB_USER");
        String url = "jdbc:mysql://" + host + ":" + port + "/" + dbName;

        try {
            // Create an HTTP server that listens on port 8080
            HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);

            // Create a context for `/database` URI
            server.createContext("/database", new HttpHandler() {
                @Override
                public void handle(HttpExchange exchange) throws IOException {
                    // Handle HTTP GET method
                    if ("GET".equals(exchange.getRequestMethod())) {

                        // Get the password from the "DB-Password" header
                        String password = exchange.getRequestHeaders().getFirst("ZCode");

                        if (password == null || password.isEmpty()) {
                            // Respond with 401 (Unauthorized) if the ZCode header is missing
                            String response = "Unauthorized: Missing ZCode header.";
                            exchange.getResponseHeaders().set("Content-Type", "text/plain");
                            exchange.sendResponseHeaders(401, response.getBytes().length);
                            OutputStream os = exchange.getResponseBody();
                            os.write(response.getBytes());
                            os.close();
                            return;
                        }

                        try (Connection connection = DriverManager.getConnection(url, user, password)) {
                            JSONArray result = getDatabaseState(connection);

                            // Send response with the database state in JSON format
                            String jsonResponse = result.toString();
                            exchange.getResponseHeaders().set("Content-Type", "application/json");
                            exchange.sendResponseHeaders(200, jsonResponse.getBytes().length);

                            // Write the response body
                            OutputStream os = exchange.getResponseBody();
                            os.write(jsonResponse.getBytes());
                            os.close();
                        } catch (SQLException e) {
                            e.printStackTrace();
                            // Respond with 500 if the password does not authenticate the user
                            String response = "Unauthorized: ZCode is incorrect.";
                            exchange.getResponseHeaders().set("Content-Type", "text/plain");
                            exchange.sendResponseHeaders(500, response.getBytes().length);
                            OutputStream os = exchange.getResponseBody();
                            os.write(response.getBytes());
                            os.close();
                        }
                    } else {
                        // Respond with 405 Method Not Allowed for unsupported HTTP methods
                        exchange.sendResponseHeaders(405, -1);
                    }
                }
            });

            // Start the server
            server.setExecutor(null);
            System.out.println("Server is listening...");
            server.start();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Retrieves the state of the database (example query).
     *
     * @param connection The database connection object.
     * @return A JSONArray representing the state of the database table.
     */
    private static JSONArray getDatabaseState(Connection connection) {
        JSONArray jsonArray = new JSONArray();

        try (Statement statement = connection.createStatement()) {
            String query = "SELECT * FROM ???????";  // TODO: fill this in
            ResultSet resultSet = statement.executeQuery(query);

            while (resultSet.next()) {
                JSONObject jsonObject = new JSONObject();
                jsonObject.put("id", resultSet.???????("id"));  // TODO: fill this in
                jsonObject.put("name", resultSet.???????("name"));  // TODO: fill this in
                jsonObject.put("email", resultSet.???????("email"));  // TODO: fill this in
                jsonObject.put("created_at", resultSet.???????("created_at").toString());  // TODO: fill this in
                jsonArray.put(jsonObject);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return jsonArray;
    }
}
