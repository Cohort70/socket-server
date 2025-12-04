package ait.socket.server;

import ait.socket.server.task.ClientHandler;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class SockerServerAppl {
    public static void main(String[] args) {
        int port = 9000;
        try (ServerSocket serverSocket = new ServerSocket(port);
             ExecutorService executorService = Executors.newFixedThreadPool(2);) {
            while (true) {
                System.out.println("Server waiting on port " + port);
                Socket socket = serverSocket.accept();
                System.out.println("Client connected");
                System.out.println("Client IP address: " + socket.getInetAddress() + ":" + socket.getPort());
                executorService.execute(new ClientHandler(socket));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
