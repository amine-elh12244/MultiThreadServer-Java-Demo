package server;

import java.io.*;
import java.net.Socket;

public class Conversation extends Thread {
    private Socket socket;
    private int clientId;

    public Conversation(Socket socket,int clientId) {
        this.socket = socket;
        this.clientId = clientId;
    }

    @Override
    public void run() {
        try {
            // Handle the conversation with the client
            // Read a line from the client
            InputStream is=socket.getInputStream();
            InputStreamReader isr=new InputStreamReader(is);
            BufferedReader br= new BufferedReader(isr);

            // Write a line to the client
            OutputStream os=socket.getOutputStream();
            PrintWriter pw = new PrintWriter(os, true);

            System.out.println("Client " + clientId + " connected.");
            String IP = socket.getRemoteSocketAddress().toString();
            System.out.println("Waiting for message from client " + clientId + " at " + IP);

            while (true) {
                pw.println("Enter a message (type 'exit' to disconnect):");
                String message = br.readLine();
                if (message == null || message.equalsIgnoreCase("exit")) {
                    System.out.println("Client " + clientId + " disconnected.");
                    break;
                }
                System.out.println("Received from client " + IP + ": " + message);
                pw.println("Echo from server: " + message);
                pw.println("Message length: " + message.length());
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
}
