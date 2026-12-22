import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;

public class SimpleApi {
    public static void main(String[] args) throws IOException {
        // 1. Create a server listening on port 8080
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);
        
        // 2. Map the URL path "/api/hello" to our custom handler
        server.createContext("/api/hello", new HelloHandler());
        
        // 3. Start the API server
        System.out.println("API is running at http://localhost:8080/api/hello");
        server.start();
    }

    // 4. Define what happens when someone calls the API
    static class HelloHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            String response = "Hello, World! This is your first Java API.";
            
            // Set HTTP Status 200 (OK) and the response length
            exchange.sendResponseHeaders(200, response.length());
            
            // Write the text to the browser or client
            OutputStream os = exchange.getResponseBody();
            os.write(response.getBytes());
            os.close();
        }
    }
}