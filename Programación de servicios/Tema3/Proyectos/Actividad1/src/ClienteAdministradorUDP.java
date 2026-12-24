import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;

public class ClienteAdministradorUDP {

    private final static int MAX_BYTES = 1400;
    private final static String COD_TEXTO = "UTF-8";

    public static void main(String[] args) {
        String nomHost = "localhost";
        int numPuerto = 7001;
        if (args.length > 0) {
            nomHost = args[0];
        }
        if (args.length > 1) {
            numPuerto = Integer.parseInt(args[1]);
        }

        try (DatagramSocket clientSocket = new DatagramSocket()) {
            InetAddress IPServidor = InetAddress.getByName(nomHost);
            byte[] b = "@estadisticas@".getBytes(COD_TEXTO);
            DatagramPacket paqueteEnviado = new DatagramPacket(b, b.length, IPServidor, numPuerto);

            clientSocket.connect(IPServidor, numPuerto);
            clientSocket.send(paqueteEnviado);

            byte[] datosRecibidos = new byte[MAX_BYTES];
            DatagramPacket paqueteRecibido = new DatagramPacket(datosRecibidos, datosRecibidos.length);
            clientSocket.receive(paqueteRecibido);

            String respuesta = new String(paqueteRecibido.getData(),
                    0, paqueteRecibido.getLength(), COD_TEXTO);
            System.out.println("Respuesta del servidor: " + respuesta);

        } catch (SocketException ex) {
            System.out.println("Excepción de sockets");
            ex.printStackTrace();
        } catch (IOException ex) {
            System.out.println("Excepción de E/S");
            ex.printStackTrace();
        }
    }
}
