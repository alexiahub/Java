package org.example;

import java.io.*;
import java.net.*;

public class InteractiveTcpClient2 {
    public static void main(String[] args) throws IOException {
        try{
            Socket socket = new Socket("localhost", 5001);

            BufferedReader serverIn = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter serverOut = new PrintWriter(socket.getOutputStream(), true);
            BufferedReader userInput = new BufferedReader(new InputStreamReader(System.in));

            Thread receivedThread = new Thread(()->
            {
                String msg;

                try
                {
                    while((msg=serverIn.readLine())!=null)
                    {
                        System.out.println("\n"+msg);
                        System.out.println("You: ");
                    }
                }
                catch(IOException e){
                    e.printStackTrace();
                }
            });

            receivedThread.start();

            String userMessage;
            while (true) {
                System.out.print("You: ");
                userMessage = userInput.readLine();

                if (userMessage.equalsIgnoreCase("exit")) {
                    break;
                }

                serverOut.println(userMessage);

                String response = serverIn.readLine();
                System.out.println("Client2: " + response);
            }
            socket.close();
        }
        catch(IOException e)
        {
            e.printStackTrace();
        }
    }
}
