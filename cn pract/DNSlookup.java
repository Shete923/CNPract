import java.net.*;

public class DNSlookup {
    public static void main(String[] args) {
        try {
            // Example domain name
            String domain = "www.google.com";

            // Get InetAddress object for the domain
            InetAddress inetAddress = InetAddress.getByName(domain);

            System.out.println("DNS Lookup:");
            System.out.println("Domain Name : " + domain);
            System.out.println("IP Address  : " + inetAddress.getHostAddress());

            // Reverse DNS Lookup
            String ipAddress = "8.8.8.8";
            InetAddress addr = InetAddress.getByName(ipAddress);
            System.out.println("\nReverse DNS Lookup:");
            System.out.println("IP Address  : " + ipAddress);
            System.out.println("Host Name   : " + addr.getHostName());
        } 
        catch (UnknownHostException e) {
            System.out.println("Host not found: " + e.getMessage());
        }
    }
}
