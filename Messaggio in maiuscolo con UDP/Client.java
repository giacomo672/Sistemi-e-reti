import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Scanner;

public class Client {

  private static int port = 5000;
  private static String address = "127.0.0.1";
  private final static int BUFFER_SIZE = 1024;


  public static void main(String[] args) throws Exception{
    DatagramSocket socket = new DatagramSocket();


    System.out.print("inserisci il messaggio da convertire: ");
    String messaggio;
    Scanner in = new Scanner(System.in);
    do{
      messaggio = in.nextLine();
    } while (messaggio.length() == 0);

    DatagramPacket packet = new DatagramPacket(messaggio.getBytes(), messaggio.length(), InetAddress.getByName(address), port);
    socket.send(packet);

    byte[] buffer = new byte[BUFFER_SIZE];

    DatagramPacket packet_receiver = new DatagramPacket(buffer, BUFFER_SIZE);
    socket.receive(packet_receiver);
    System.out.println("Stringa: " + packet_receiver.toString());

    socket.close();
    in.close();
  }
}
