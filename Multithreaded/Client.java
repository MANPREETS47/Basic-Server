package Multithreaded;

import java.net.InetAddress;
import java.net.Socket;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;

public class Client {
    public Runnable getRunnable(){
        return new Runnable(){
            @Override
            public void run(){
                int port = 8010;
                try{
                    InetAddress address = InetAddress.getByName("localhost");
                    Socket socket = new Socket(address, port);
                    PrintWriter toSocket = new PrintWriter(socket.getOutputStream());
                    BufferedReader fromSocket = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                    toSocket.println("Hello, Server!");
                    String line = fromSocket.readLine();
                    System.out.println("Received from server: " + line);
                    toSocket.close();
                    fromSocket.close();
                    socket.close();
                }catch(Exception e){
                    System.out.println("Error in client thread: " + e.getMessage());
                }
            }
        };
    }
    public static void main(String[] args) {
        Client client = new Client();
        for(int i = 0; i<100; i++){
            try{
                Thread thread = new Thread(client.getRunnable());
                thread.start();
            }catch(Exception e){
                System.out.println("Error starting thread: " + e.getMessage());
            }
        }
    }
}
