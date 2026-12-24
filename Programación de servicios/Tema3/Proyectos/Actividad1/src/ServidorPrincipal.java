import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketException;

class HiloServidorUDP implements Runnable {

    private final static int MAX_BYTES = 1400;
    private final static String COD_TEXTO = "UTF-8";
    private final GestorTutorias gestor;
    private final int numPuerto;

    HiloServidorUDP(GestorTutorias gestor, int numPuerto) {
        this.gestor = gestor;
        this.numPuerto = numPuerto;
    }

    @Override
    public void run() {
        try (DatagramSocket serverSocket = new DatagramSocket(numPuerto)) {
            System.out.printf("Creado socket de datagramas para puerto %s.\n", numPuerto);

            while (true) {
                byte[] datosRecibidos = new byte[MAX_BYTES];
                DatagramPacket paqueteRecibido = new DatagramPacket(datosRecibidos, datosRecibidos.length);
                serverSocket.receive(paqueteRecibido);

                String lineaRecibida = new String(paqueteRecibido.getData(), 0, paqueteRecibido.getLength(), COD_TEXTO);

                InetAddress IPCliente = paqueteRecibido.getAddress();
                int puertoCliente = paqueteRecibido.getPort();
                System.out.printf("Recibido datagrama de %s:%d (%s)\n",
                        IPCliente.getHostAddress(), puertoCliente, lineaRecibida);

                String respuesta;
                if (lineaRecibida.equals("@estadisticas@")) {
                    respuesta = gestor.obtenerEstadisticas();
                } else {
                    respuesta = "@error#comando no reconocido@";
                }
                byte[] b = respuesta.getBytes(COD_TEXTO);
                DatagramPacket paqueteEnviado = new DatagramPacket(b, b.length, IPCliente, puertoCliente);
                serverSocket.send(paqueteEnviado);
            }
        } catch (SocketException ex) {
            System.out.println("Excepción de sockets");
            ex.printStackTrace();
        } catch (IOException ex) {
            System.out.println("Excepción de E/S");
            ex.printStackTrace();
        }
    }
}

public class ServidorPrincipal {

    public static void main(String[] args) {
        int puertoTCP = 7000;
        int puertoUDP = 7001;
        if (args.length > 0) {
            puertoTCP = Integer.parseInt(args[0]);
        }

        GestorTutorias gestor = new GestorTutorias();

        Thread hiloUDP = new Thread(new HiloServidorUDP(gestor, puertoUDP));
        hiloUDP.start();

        try (ServerSocket socketServidor = new ServerSocket(puertoTCP)) {
            System.out.printf("Creado socket de servidor en puerto %d. Esperando conexiones de clientes.\n", puertoTCP);

            while (true) {
                Socket socketComNuevoCliente = socketServidor.accept();

                System.out.printf("Cliente conectado desde %s:%d.\n",
                        socketComNuevoCliente.getInetAddress().getHostAddress(), socketComNuevoCliente.getPort());

                Thread hiloSesion = new Thread(new HiloClienteTCP(socketComNuevoCliente, gestor));
                hiloSesion.start();
            }
        } catch (IOException ex) {
            System.out.println("Excepción de E/S");
            ex.printStackTrace();
            System.exit(1);
        }
    }
}
