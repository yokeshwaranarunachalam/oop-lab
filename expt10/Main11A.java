package expt10;
//YOKESHWARAN A; 211750020528
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ConnectException;
import java.net.InetAddress;
import java.net.Socket;

public class Main11A {
    public static void main(String[] args) {
        int port = 6000;
        Socket socket = null;

        try {
            
            String ip="10.166.204.191";
            socket = new Socket(ip, port);

            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));

            String message = "Hello Server";
            System.out.println("Client: " + message);
            out.println(message);

            String reply = in.readLine();
            System.out.println("Client: Reply: " + reply);

        } catch (ConnectException e) {
            System.out.println("Unable to connect to the server.");
        } catch (Exception e) {
            System.out.println("Unable to connect to the server.");
        } finally {
            if (socket != null && !socket.isClosed()) {
                try {
                    //socket.close();
                } catch (Exception ignored) {}
                //System.out.println("Client: Socket Closed");
            }
            
            System.out.println("================");
    		System.out.println("YOKESHWARAN A");
    		System.out.println("2117250020528");
    		System.out.println("================");

        }
    }
}