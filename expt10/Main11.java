package expt10;
// YOKESHWARAN A; 2117250020528
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class Main11 {
    public static void main(String[] args) {
        int port = 6000;
        ServerSocket serverSocket = null;
        Socket socket = null;

        try {
            serverSocket = new ServerSocket(port);
            socket = serverSocket.accept();

            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

            String message = in.readLine();
            if (message != null) {
                System.out.println("Server: Received: " + message);
                out.println("Welcome Client");
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                //if (socket != null) socket.close();
                //if (serverSocket != null) serverSocket.close();
            } catch (Exception ignored) {}
            System.out.println("Server: Connection Successfully");
            System.out.println("================");
    		System.out.println("YOKESHWARAN A");
    		System.out.println("2117250020528");
    		System.out.println("================");
        }
    }
}