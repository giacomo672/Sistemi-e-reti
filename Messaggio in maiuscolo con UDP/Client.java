import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class Client {

  private static final int PORT = 5000;
  private static final String ADDRESS = "127.0.0.1";
  private static final int BUFFER_SIZE = 1024;

  public static void main(String[] args) throws Exception {
    DatagramSocket socket = new DatagramSocket();
    Scanner in = new Scanner(System.in);

    System.out.print("inserisci il messaggio da convertire: ");
    String messaggio;
    do {
      messaggio = in.nextLine();
    } while (messaggio.isEmpty());

    byte[] dati = messaggio.getBytes(StandardCharsets.UTF_8);
    DatagramPacket packet = new DatagramPacket(dati, dati.length, InetAddress.getByName(ADDRESS), PORT);
    socket.send(packet);

    byte[] buffer = new byte[BUFFER_SIZE];
    DatagramPacket packetReceiver = new DatagramPacket(buffer, BUFFER_SIZE);
    socket.receive(packetReceiver);

    String risposta = new String(packetReceiver.getData(), packetReceiver.getOffset(), packetReceiver.getLength(),StandardCharsets.UTF_8);
    System.out.println(risposta);

    socket.close();
    in.close();
  }
}
