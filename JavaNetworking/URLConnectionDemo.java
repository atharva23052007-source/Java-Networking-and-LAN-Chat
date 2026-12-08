
import java.net.*;
import java.io.*;

public class URLConnectionDemo {
    public static void main(String[] args) {
        try {
            URL url = URI.create("https://www.google.com").toURL();

            URLConnection connection = url.openConnection();

            System.out.println("Content Type: " +
                connection.getContentType());

            System.out.println("Date: " +
                connection.getDate());

            System.out.println("Content Length: " +
                connection.getContentLength());

            BufferedReader br = new BufferedReader(
                new InputStreamReader(connection.getInputStream())
            );

            System.out.println("\nWebsite Content:");

            String line;
            int count = 0;

            while ((line = br.readLine()) != null && count < 10) {
                System.out.println(line);
                count++;
            }

            br.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
