import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.lang.Exception;

class Converti extends Thread{
  private DatagramPacket packet;
  private DatagramSocket socket;
  private int port;

  Converti(DatagramSocket socket, DatagramPacket packet, int port){
    this.packet = packet;
    this.socket = socket;
    this.port = port;
  }

  public void run(){
    String messaggio = new String(packet.getData(), 0, packet.getLength());
    messaggio = messaggio.toUpperCase();
    DatagramPacket packet_sender = new DatagramPacket(messaggio.getBytes(), messaggio.length(), socket.getInetAddress(), port);
    try {
      socket.send(packet_sender);
    } catch (Exception e) {
      e.printStackTrace();
    }
  }
}

public class Server extends Thread{
  private static int port = 5000;
  private final static int BUFFER_SIZE = 1024;


  public static void main(String[] args) throws Exception{
    DatagramSocket socket = new DatagramSocket(port);
    byte[] buffer = new byte[BUFFER_SIZE];

    DatagramPacket packet = new DatagramPacket(buffer, BUFFER_SIZE);
    System.out.println("Ascolto i pacchetti in entrata su porta: " + port + "\n");
    socket.receive(packet);
    System.out.println(buffer.toString());
    Thread t = new Converti(socket,packet,port);
    t.start();
  }
}
