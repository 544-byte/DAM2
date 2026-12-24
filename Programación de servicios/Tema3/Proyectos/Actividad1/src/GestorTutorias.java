import java.util.ArrayList;

class GestorTutorias {

    private String[][] horarios = {
        {"Ana", "Lunes 17:00", "Martes 18:00"},
        {"Carlos", "Martes 16:00", "Jueves 18:00"}
    };

    private ArrayList<String[]> reservas = new ArrayList<String[]>();

    public synchronized boolean reservar(String profesor, String horario, String usuario) {
        boolean existe = false;
        for (int i = 0; i < horarios.length; i++) {
            if (horarios[i][0].equals(profesor)) {
                for (int j = 1; j < horarios[i].length; j++) {
                    if (horarios[i][j].equals(horario)) {
                        existe = true;
                    }
                }
            }
        }
        if (!existe) {
            return false;
        }
        for (int i = 0; i < reservas.size(); i++) {
            String[] reserva = reservas.get(i);
            if (reserva[1].equals(profesor) && reserva[2].equals(horario)) {
                return false; // horario ocupado
            }
        }
        reservas.add(new String[]{usuario, profesor, horario});
        return true;
    }

    public synchronized boolean cancelar(String profesor, String horario, String usuario) {
        for (int i = 0; i < reservas.size(); i++) {
            String[] reserva = reservas.get(i);
            if (reserva[0].equals(usuario) && reserva[1].equals(profesor) && reserva[2].equals(horario)) {
                reservas.remove(i);
                return true;
            }
        }
        return false;
    }

    public synchronized ArrayList<String> obtenerHorarios() {
        ArrayList<String> lineas = new ArrayList<String>();
        for (int i = 0; i < horarios.length; i++) {
            String linea = horarios[i][0];
            for (int j = 1; j < horarios[i].length; j++) {
                if (!estaOcupado(horarios[i][0], horarios[i][j])) {
                    linea = linea + "#" + horarios[i][j];
                }
            }
            if (linea.contains("#")) {
                lineas.add(linea);
            }
        }
        return lineas;
    }

    private boolean estaOcupado(String profesor, String horario) {
        for (int i = 0; i < reservas.size(); i++) {
            String[] reserva = reservas.get(i);
            if (reserva[1].equals(profesor) && reserva[2].equals(horario)) {
                return true;
            }
        }
        return false;
    }

    public synchronized ArrayList<String> obtenerMisReservas(String usuario) {
        ArrayList<String> lineas = new ArrayList<String>();
        for (int i = 0; i < reservas.size(); i++) {
            String[] reserva = reservas.get(i);
            if (reserva[0].equals(usuario)) {
                lineas.add(reserva[1] + "#" + reserva[2]);
            }
        }
        return lineas;
    }

    public synchronized String obtenerEstadisticas() {
        int totalHorarios = 0;
        for (int i = 0; i < horarios.length; i++) {
            totalHorarios = totalHorarios + horarios[i].length - 1;
        }
        int numReservas = reservas.size();
        return "horarios totales: " + totalHorarios
                + ", reservas realizadas: " + numReservas
                + ", horarios libres: " + (totalHorarios - numReservas);
    }
}
