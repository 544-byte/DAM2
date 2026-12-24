import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.Socket;
import java.util.ArrayList;

public class HiloClienteTCP implements Runnable {

    private final static String COD_TEXTO = "UTF-8";
    private final Socket socketComunicacion;
    private final GestorTutorias gestor;

    enum Estado { INICIAL, AUTENTICADO }

    HiloClienteTCP(Socket socketComunicacion, GestorTutorias gestor) {
        this.socketComunicacion = socketComunicacion;
        this.gestor = gestor;
    }

    private void enviar(BufferedWriter bwACliente, String texto) throws IOException {
        bwACliente.write(texto);
        bwACliente.newLine();
        bwACliente.flush();
    }

    @Override
    public void run() {
        try (InputStream isDeCliente = this.socketComunicacion.getInputStream();
             OutputStream osACliente = this.socketComunicacion.getOutputStream();
             InputStreamReader isrDeCliente = new InputStreamReader(isDeCliente, COD_TEXTO);
             BufferedReader brDeCliente = new BufferedReader(isrDeCliente);
             OutputStreamWriter oswACliente = new OutputStreamWriter(osACliente, COD_TEXTO);
             BufferedWriter bwACliente = new BufferedWriter(oswACliente)) {

            String lineaRecibida;
            Estado estado = Estado.INICIAL;
            String usuario = null;

            boolean salir = false;
            while ((lineaRecibida = brDeCliente.readLine()) != null && lineaRecibida.length() > 0) {

                switch (estado) {
                    case INICIAL:
                        if (lineaRecibida.startsWith("@usuario#")) {
                            usuario = lineaRecibida.substring(9).replace("@", "");
                            estado = Estado.AUTENTICADO;
                            enviar(bwACliente, "@ok@");
                        } else {
                            enviar(bwACliente, "@error#identificate primero@");
                        }
                        break;
                    case AUTENTICADO:
                        if (lineaRecibida.equals("@horarios@")) {
                            ArrayList<String> lineas = gestor.obtenerHorarios();
                            for (int i = 0; i < lineas.size(); i++) {
                                enviar(bwACliente, lineas.get(i));
                            }
                            enviar(bwACliente, "FIN");
                        } else if (lineaRecibida.startsWith("@reservar#")) {
                            String[] partes = lineaRecibida.replace("@", "").split("#");
                            if (partes.length < 3) {
                                enviar(bwACliente, "@error#horario ocupado@");
                            } else if (gestor.reservar(partes[1], partes[2], usuario)) {
                                enviar(bwACliente, "@ok#reserva realizada@");
                            } else {
                                enviar(bwACliente, "@error#horario ocupado@");
                            }
                        } else if (lineaRecibida.equals("@misreservas@")) {
                            ArrayList<String> lineas = gestor.obtenerMisReservas(usuario);
                            for (int i = 0; i < lineas.size(); i++) {
                                enviar(bwACliente, lineas.get(i));
                            }
                            enviar(bwACliente, "FIN");
                        } else if (lineaRecibida.startsWith("@cancelar#")) {
                            String[] partes = lineaRecibida.replace("@", "").split("#");
                            if (partes.length < 3) {
                                enviar(bwACliente, "@error#horario no existe@");
                            } else if (gestor.cancelar(partes[1], partes[2], usuario)) {
                                enviar(bwACliente, "@ok#reserva cancelada@");
                            } else {
                                enviar(bwACliente, "@error#horario no existe@");
                            }
                        } else if (lineaRecibida.equals("@exit@")) {
                            enviar(bwACliente, "@bye@");
                            salir = true;
                        } else {
                            enviar(bwACliente, "@error#comando no reconocido@");
                        }
                        break;
                }
                if (salir) {
                    break;
                }
            }
        } catch (IOException ex) {
            System.out.println("Excepción de E/S");
            ex.printStackTrace();
        } finally {
            if (this.socketComunicacion != null) {
                try {
                    this.socketComunicacion.close();
                    System.out.println("Cliente desconectado.");
                } catch (IOException ex) {
                }
            }
        }
    }
}
