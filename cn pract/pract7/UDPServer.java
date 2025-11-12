import java.io.*;
import java.net.*;

public class UDPServer {
    public static void main(String[] args) {
        final int PORT = 5000;
        byte[] buffer = new byte[4096];

        try {
            DatagramSocket socket = new DatagramSocket(PORT);
            System.out.println("Server started on port " + PORT + ". Waiting for file...");

            // Receive file name
            DatagramPacket namePacket = new DatagramPacket(buffer, buffer.length);
            socket.receive(namePacket);
            String fileName = new String(namePacket.getData(), 0, namePacket.getLength());
            System.out.println("Receiving file: " + fileName);

            FileOutputStream fos = new FileOutputStream("received_" + fileName);

            while (true) {
                DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
                socket.receive(packet);

                // Check for END message
                String msg = new String(packet.getData(), 0, packet.getLength());
                if (msg.equals("END")) {
                    System.out.println("File transfer complete.");
                    break;
                }

                fos.write(packet.getData(), 0, packet.getLength());
            }

            fos.close();
            socket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
