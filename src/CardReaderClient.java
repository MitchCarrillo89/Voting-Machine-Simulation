import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.Map;
import java.util.Scanner;

public class CardReaderClient {

    private static Socket socket;

    private static ObjectOutputStream out;
    private static ObjectInputStream in;
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        connectToServer();
        getUserInput();
    }

    private static void getUserInput() {
        System.out.println("Enter next Card Command:");
        String command = scanner.nextLine();
        sendObjectToServer(command);
        getUserInput();
    }

    private static void connectToServer() {
        try {
            socket = new Socket("localhost", 1234);
            out = new ObjectOutputStream(socket.getOutputStream());
            in = new ObjectInputStream(socket.getInputStream());


        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static void sendObjectToServer(Object object) {
        try {
            out.writeObject(object);
            out.flush();
            out.reset();
            System.out.println("Sent object to server: " + object);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
