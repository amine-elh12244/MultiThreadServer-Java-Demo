package server;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class MultiThreadServer extends Thread{
    private  int clientId;

    public static void main(String[] args) {
        new MultiThreadServer().start();
    }

    @Override
    public void run() {
        try {
            ServerSocket serverSocket =new ServerSocket(1234);
            System.out.println("Server is running on port 1234");
            while (true){
                //for each new connection, create a new thread to handle the conversation
                Socket socket = serverSocket.accept();
                ++clientId;
                new Conversation(socket,clientId).start();
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
