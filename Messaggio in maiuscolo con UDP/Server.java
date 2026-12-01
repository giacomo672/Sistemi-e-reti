import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.nio.charset.StandardCharsets;

class Converti extends Thread {
  private final DatagramPacket packet;
  private final DatagramSocket socket;

  Converti(DatagramSocket socket, DatagramPacket packet) {
    this.packet = packet;
    this.socket = socket;
  }

  @Override
  public void run() {
    String messaggio = new String(packet.getData(), packet.getOffset(), packet.getLength(), StandardCharsets.UTF_8);
    messaggio = messaggio.toUpperCase();
    byte[] dati = messaggio.getBytes(StandardCharsets.UTF_8);
    DatagramPacket packetSender = new DatagramPacket(dati, dati.length, packet.getAddress(), packet.getPort());
    try {
      socket.send(packetSender);
    } catch (IOException e) {
      e.printStackTrace();
    }
  }
}

public class Server extends Thread {
  private static final int PORT = 5000;
  private static final int BUFFER_SIZE = 1024;

  public static void main(String[] args) throws Exception {
    DatagramSocket socket = new DatagramSocket(PORT);
    System.out.println("Ascolto i pacchetti in entrata su porta: " + PORT + "\n");

    while (true) {
      byte[] buffer = new byte[BUFFER_SIZE];
      DatagramPacket packet = new DatagramPacket(buffer, BUFFER_SIZE);
      socket.receive(packet);

      String messaggio = new String(packet.getData(), packet.getOffset(), packet.getLength(), StandardCharsets.UTF_8);
      System.out.println("Ricevuto da " + packet.getSocketAddress() + ": " + messaggio);

      Thread t = new Converti(socket, packet);
      t.start();
    }
  }
}
