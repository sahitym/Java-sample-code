// src/main/java/HelloWorld.java
import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.io.IOException;

public class HelloWorld {

    public void sayHello() {
        System.out.println("Hello World!");
    }

    public void notCovered() {
        System.out.println("This method is not covered by unit tests");
    }

    public static void main(String[] args) throws IOException {
        HelloWorld hw = new HelloWorld();
        hw.sayHello();

        // Create a tiny HTTP server that responds "Hello World!" on /
        int port = 8009;
        HttpServer server = HttpServer.create(new InetSocketAddress(port), 0);
        server.createContext("/", exchange -> {
            String response = "Successfully deployed java application via jenkins shared library. ";
            byte[] bytes = response.getBytes();
            exchange.sendResponseHeaders(200, bytes.length);
            try {
                exchange.getResponseBody().write(bytes);
            } finally {
                exchange.close();
            }
        });

        server.setExecutor(null); // default executor
        server.start();

        System.out.println("HTTP server started on port " + port);
        // Server thread keeps JVM alive. Main method returns but http server keeps process running.
    }
}
