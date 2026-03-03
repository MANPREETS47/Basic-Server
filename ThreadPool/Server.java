package ThreadPool;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {
    private final Executor ThreadPool;

    public Server(int poolSize) {
        this.ThreadPool = Executors.newFixedThreadPool(poolSize);
    }

    public void handleClient(Socket clientSocket) {
        try {
            PrintWriter toSocket = new PrintWriter(clientSocket.getOutputStream());
            toSocket.println("Welcome to the server!");
            toSocket.close();
            clientSocket.close();
        } catch (Exception e) {
            System.out.println("An error occurred while handling client connection: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        int port = 8010;
        int poolSize = 10;
        Server server = new Server(poolSize);
        try {
            ServerSocket serverSocket = new ServerSocket(port);
            serverSocket.setSoTimeout(10000);
            System.out.println("Server is listening on port " + port);
            while (true) {
                Socket clientSocket = serverSocket.accept();
                server.ThreadPool.execute(() -> server.handleClient(clientSocket));
            }
        } catch (Exception e) {
            System.out.println("Server error: " + e.getMessage());
        }
    }
}
