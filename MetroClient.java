import java.io.*;
import java.net.*;

public class MetroClient {
    public static void main(String[] args) {
        try (Socket s = new Socket("localhost", 7891);
             ObjectOutputStream out = new ObjectOutputStream(s.getOutputStream());
             ObjectInputStream in = new ObjectInputStream(s.getInputStream())) {

            // Card registration
            User u = new User("Oleksandr", "Voronkov", "M", "01.01.2005");
            out.writeObject(new AddCardOp(new MetroCard("X-100", u, "Karazin Uni", 50.0)));
            System.out.println("Server: " + in.readObject());

            // Add money
            out.writeObject(new AddMoneyOp("X-100", 150.0));
            System.out.println("Server: " + in.readObject());

            // Exit
            out.writeObject(new StopOp());
            System.out.println("Server: " + in.readObject());

        } catch (Exception e) { e.printStackTrace(); }
    }
}
