import java.io.*;
import java.net.*;

public class UDPClient {
    public static void main(String[] args) {
        final int PORT = 5000;
        String serverIP = "10.141.22.25"; // Replace with Server's IPv4 address

        try {
            DatagramSocket socket = new DatagramSocket();
            InetAddress serverAddress = InetAddress.getByName(serverIP);

            File file = new File("sample.pdf"); // File to send (any type)
            String fileName = file.getName();

            // Send file name first
            DatagramPacket namePacket = new DatagramPacket(
                    fileName.getBytes(), fileName.length(), serverAddress, PORT);
            socket.send(namePacket);

            FileInputStream fis = new FileInputStream(file);
            byte[] buffer = new byte[4096];
            int bytesRead;

            System.out.println("Sending file: " + fileName);

            // Send file data
            while ((bytesRead = fis.read(buffer)) != -1) {
                DatagramPacket packet = new DatagramPacket(buffer, bytesRead, serverAddress, PORT);
                socket.send(packet);
            }

            // Send END message
            byte[] end = "END".getBytes();
            DatagramPacket endPacket = new DatagramPacket(end, end.length, serverAddress, PORT);
            socket.send(endPacket);

            System.out.println("File sent successfully.");

            fis.close();
            socket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
