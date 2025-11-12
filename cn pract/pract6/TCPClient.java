import java.io.*;
import java.net.*;

public class TCPClient {
    public static void main(String[] args) {
        try {
            // Connect to server using server's IP and port
            Socket socket = new Socket("localhost", 5000);
            System.out.println("Connected to server.");

            // Receive file
            InputStream inputStream = socket.getInputStream();
            FileOutputStream fileOutputStream = new FileOutputStream("received.txt");
            BufferedOutputStream bos = new BufferedOutputStream(fileOutputStream);

            byte[] buffer = new byte[4096];
            int bytesRead;

            System.out.println("Receiving file...");
            while ((bytesRead = inputStream.read(buffer)) != -1) {
                bos.write(buffer, 0, bytesRead);
            }

            System.out.println("File received successfully.");

            bos.close();
            socket.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
