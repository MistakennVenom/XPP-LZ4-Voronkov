import java.io.*;
import java.net.*;

public class MetroServer {
    private MetroCardBank bank = new MetroCardBank();
    private int port;

    public MetroServer(int port) { this.port = port; }

    public void start() {
        try (ServerSocket server = new ServerSocket(port)) {
            System.out.println("Server is waiting for clients on port " + port + "...");
            while (true) {
                Socket s = server.accept();
                new Thread(new ClientHandler(s)).start();
            }
        } catch (IOException e) { e.printStackTrace(); }
    }

    private class ClientHandler implements Runnable {
        private Socket s;
        public ClientHandler(Socket s) { this.s = s; }
        public void run() {
            try (ObjectInputStream in = new ObjectInputStream(s.getInputStream());
                 ObjectOutputStream out = new ObjectOutputStream(s.getOutputStream())) {
                while (true) {
                    CardOperation op = (CardOperation) in.readObject();
                    String res = op.execute(bank);
                    out.writeObject(res);
                    if (op instanceof StopOp) {
                        System.out.println("[INFO] Client closed the session correctly.");
                        break;
                    }
                }
            } catch (EOFException e) {
                System.out.println("[INFO] Client disconnected (EOF).");
            } catch (Exception e) {
                System.out.println("[ERROR] Connection problem: " + e.getMessage());
            }
        }
    }

    public static void main(String[] args) { new MetroServer(7891).start(); }
}
