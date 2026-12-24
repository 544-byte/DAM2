import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.Socket;
import java.net.UnknownHostException;

public class ClienteTutoriasTCP {

    private final static String COD_TEXTO = "UTF-8";

    public static void main(String[] args) {
        String nomHost = "localhost";
        int numPuerto = 7000;
        if (args.length > 0) {
            nomHost = args[0];
        }
        if (args.length > 1) {
            numPuerto = Integer.parseInt(args[1]);
        }

        try (Socket socketComunicacion = new Socket(nomHost, numPuerto);
             OutputStream osAServidor = socketComunicacion.getOutputStream();
             InputStream isDeServidor = socketComunicacion.getInputStream();
             InputStreamReader isrDeServidor = new InputStreamReader(isDeServidor, COD_TEXTO);
             OutputStreamWriter oswAServidor = new OutputStreamWriter(osAServidor, COD_TEXTO);
             BufferedWriter bwAServidor = new BufferedWriter(oswAServidor);
             BufferedReader brDeServidor = new BufferedReader(isrDeServidor);
             InputStreamReader isrStdIn = new InputStreamReader(System.in);
             BufferedReader brStdIn = new BufferedReader(isrStdIn)) {

            System.out.println("Conectado a servidor.");

            System.out.print("Nombre de usuario: ");
            String usuario = brStdIn.readLine();
            bwAServidor.write("@usuario#" + usuario + "@");
            bwAServidor.newLine();
            bwAServidor.flush();
            System.out.println("respuesta: " + brDeServidor.readLine());

            String opcion = "";
            while (opcion != null && !opcion.equals("0")) {
                System.out.println("--- Menu ---");
                System.out.println("1. Consultar horarios");
                System.out.println("2. Reservar tutoria");
                System.out.println("3. Mis reservas");
                System.out.println("4. Cancelar reserva");
                System.out.println("0. Salir");
                System.out.print("Elige una opcion: ");
                opcion = brStdIn.readLine();
                if (opcion == null) {
                    break;
                }

                String linea;
                String profesor;
                String horario;
                switch (opcion) {
                    case "1":
                        bwAServidor.write("@horarios@");
                        bwAServidor.newLine();
                        bwAServidor.flush();
                        while ((linea = brDeServidor.readLine()) != null) {
                            if (linea.equals("FIN")) break;
                            System.out.println(linea);
                        }
                        break;
                    case "2":
                        System.out.print("Profesor: ");
                        profesor = brStdIn.readLine();
                        System.out.print("Horario: ");
                        horario = brStdIn.readLine();
                        bwAServidor.write("@reservar#" + profesor + "#" + horario + "@");
                        bwAServidor.newLine();
                        bwAServidor.flush();
                        System.out.println("respuesta: " + brDeServidor.readLine());
                        break;
                    case "3":
                        bwAServidor.write("@misreservas@");
                        bwAServidor.newLine();
                        bwAServidor.flush();
                        while ((linea = brDeServidor.readLine()) != null) {
                            if (linea.equals("FIN")) break;
                            System.out.println(linea);
                        }
                        break;
                    case "4":
                        System.out.print("Profesor: ");
                        profesor = brStdIn.readLine();
                        System.out.print("Horario: ");
                        horario = brStdIn.readLine();
                        bwAServidor.write("@cancelar#" + profesor + "#" + horario + "@");
                        bwAServidor.newLine();
                        bwAServidor.flush();
                        System.out.println("respuesta: " + brDeServidor.readLine());
                        break;
                    case "0":
                        bwAServidor.write("@exit@");
                        bwAServidor.newLine();
                        bwAServidor.flush();
                        System.out.println("respuesta: " + brDeServidor.readLine());
                        break;
                    default:
                        System.out.println("Opcion no valida.");
                }
            }

        } catch (UnknownHostException e) {
            System.err.println("Host desconocido: " + nomHost);
            System.exit(1);
        } catch (IOException ex) {
            System.out.println("Excepción de E/S");
            ex.printStackTrace();
            System.exit(1);
        }
    }
}
