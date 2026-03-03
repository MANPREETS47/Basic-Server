package Multithreaded;

import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.function.Consumer;

public class Server {

    public Consumer<Socket> getConsumer(){
        return (clientSocket) -> {
            try{
                PrintWriter toClient = new PrintWriter(clientSocket.getOutputStream());
                toClient.println("Welcome to the server!");
                toClient.close();
                clientSocket.close();
            }catch(Exception e){
                System.out.println("An error occurred while handling client connection: " + e.getMessage());
        }
        };
}

    public static void main(String[] args) {
        int port = 8010;
        Server server = new Server();
        try{
            ServerSocket socket = new ServerSocket(port);
            socket.setSoTimeout(10000);
            System.out.println("Server is listening on port " + port);
            while(true){
                Socket acceptedconnection = socket.accept();
                Thread thread = new Thread(() -> server.getConsumer().accept(acceptedconnection));
                thread.start();
                socket.close();
            }
        }catch(Exception e){
                System.out.println("Server timed out after 10 seconds of inactivity.");
            }
        }
    }
