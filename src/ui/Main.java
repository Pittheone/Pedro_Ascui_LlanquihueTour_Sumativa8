package ui;

import data.GestorEntidades;
import javax.swing.JOptionPane;
import model.ColaboradorExterno;
import model.Guia;
import model.Vehiculo;


public class Main {

    public static void main(String[] args) {
        GestorEntidades gestor = new GestorEntidades();
        String[] opciones = {"Guía", "Vehículo", "Colaborador externo", "Ver resumen", "Salir"};
        int opcion;

        do {
            opcion = JOptionPane.showOptionDialog(null, "¿Qué desea hacer?", "Llanquihue Tour",
                    JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, opciones, opciones[0]);

            switch (opcion) {
                case 0:
                    registrarGuia(gestor);
                    break;
                case 1:
                    registrarVehiculo(gestor);
                    break;
                case 2:
                    registrarColaborador(gestor);
                    break;
                case 3:
                    verResumen(gestor);
                    break;
                default:
                    break;
            }
        } while (opcion != 4 && opcion != -1);
    }

    private static void registrarGuia(GestorEntidades gestor) {
        String nombre = pedirTexto("Ingrese nombre del Guía:", "Registro de Guía");
        if (nombre == null) return;
        String especialidad = pedirTexto("Ingrese especialidad del Guía:", "Registro de Guía");
        if (especialidad == null) return;

        gestor.agregar(new Guia(nombre, especialidad));
        mensaje("Guía registrado correctamente.");
    }

    private static void registrarVehiculo(GestorEntidades gestor) {
        String modelo = pedirTexto("Ingrese modelo del Vehículo:", "Registro de Vehículo");
        if (modelo == null) return;
        String capTexto = pedirTexto("Ingrese capacidad de pasajeros:", "Registro de Vehículo");
        if (capTexto == null) return;

        try {
            int capacidad = Integer.parseInt(capTexto);
            if (capacidad <= 0) {
                error("La capacidad debe ser mayor a 0.");
                return;
            }
            gestor.agregar(new Vehiculo(modelo, capacidad));
            mensaje("Vehículo registrado correctamente.");
        } catch (NumberFormatException e) {
            error("Capacidad inválida; no se registró el vehículo.");
        }
    }

    private static void registrarColaborador(GestorEntidades gestor) {
        String nombre = pedirTexto("Ingrese nombre del Colaborador:", "Registro de Colaborador");
        if (nombre == null) return;
        String empresa = pedirTexto("Ingrese empresa del Colaborador:", "Registro de Colaborador");
        if (empresa == null) return;

        gestor.agregar(new ColaboradorExterno(nombre, empresa));
        mensaje("Colaborador registrado correctamente.");
    }

    private static void verResumen(GestorEntidades gestor) {
        if (gestor.estaVacio()) {
            mensaje("Aún no hay registros.");
        } else {
            JOptionPane.showMessageDialog(null, gestor.generarResumen(),
                    "Llanquihue Tour - Resumen", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    /** Pide un texto; devuelve null si cancela o lo deja vacío. */
    private static String pedirTexto(String mensaje, String titulo) {
        String texto = JOptionPane.showInputDialog(null, mensaje, titulo, JOptionPane.QUESTION_MESSAGE);
        if (texto == null) {
            return null;
        }
        texto = texto.trim();
        if (texto.isEmpty()) {
            error("El campo no puede estar vacío.");
            return null;
        }
        return texto;
    }

    private static void mensaje(String texto) {
        JOptionPane.showMessageDialog(null, texto, "Llanquihue Tour", JOptionPane.INFORMATION_MESSAGE);
    }

    private static void error(String texto) {
        JOptionPane.showMessageDialog(null, texto, "Error", JOptionPane.ERROR_MESSAGE);
    }
}