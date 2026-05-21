package org.example;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;

public class SimpleTcpServer {
    //o lista care tine evidenta tuturor clientilor conectati
    static List<PrintWriter> clients = new ArrayList<>();

    public static void main(String[] args) throws IOException {
        int port = 5001;

        ServerSocket serverSocket = new ServerSocket(port);
        System.out.println("Server listening on port " + port);

        while (true) {
            Socket clientSocket = serverSocket.accept();
            System.out.println("A client connected");

//            BufferedReader in = new BufferedReader(
//                    new InputStreamReader(clientSocket.getInputStream())
//            );
//
//            PrintWriter out = new PrintWriter(
//                    clientSocket.getOutputStream(), true
//            );
//
//            String message;
//            while ((message = in.readLine()) != null) {
//                System.out.println("Client says: " + message);
//                out.println("Server received: " + message);
//            }
//
//            clientSocket.close();

            new ClientHandler(clientSocket).start();
        }
    }
    static class ClientHandler extends Thread {

        private Socket socket;
        private PrintWriter out;
        private BufferedReader in;

        public ClientHandler(Socket socket) {
            this.socket = socket;
        }

        public void run() {
            try {
                in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                out = new PrintWriter(socket.getOutputStream(), true);
                clients.add(out);

                String message;
                while ((message = in.readLine()) != null) {

                    System.out.println("Message: " + message);

                    // trimitem mesajul tuturor clientilor
                    for (PrintWriter client : clients) {
                        client.println(message);
                    }
                }

            } catch (IOException e) {
                e.printStackTrace();

            } finally {
                clients.remove(out);

                try {
                    socket.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}