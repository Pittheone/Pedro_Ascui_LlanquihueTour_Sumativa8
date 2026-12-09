package data;

import java.util.ArrayList;
import model.ColaboradorExterno;
import model.Guia;
import model.Registrable;
import model.Vehiculo;


public class GestorEntidades {

    private ArrayList<Registrable> registros;

    public GestorEntidades() {
        this.registros = new ArrayList<>();
    }

    public void agregar(Registrable item) {
        registros.add(item);
    }

    public boolean estaVacio() {
        return registros.isEmpty();
    }

    /**
     * Recorre la colección y usa instanceof para dar un comportamiento
     * distinto según la clase de cada objeto.
     */
    public String generarResumen() {
        StringBuilder sb = new StringBuilder("=== RESUMEN DE REGISTROS ===\n\n");
        int cantGuias = 0;
        int cantVehiculos = 0;
        int cantColaboradores = 0;

        for (Registrable item : registros) {
            sb.append(item.mostrarResumen()).append("\n");

            if (item instanceof Guia) {
                cantGuias++;
                Guia g = (Guia) item;
                sb.append("   -> Asignado a tours de: ").append(g.getEspecialidad()).append("\n\n");

            } else if (item instanceof Vehiculo) {
                cantVehiculos++;
                Vehiculo v = (Vehiculo) item;
                String tipo = (v.getCapacidad() >= 15) ? "Minibús grupal" : "Transporte privado";
                sb.append("   -> Categoría: ").append(tipo).append("\n\n");

            } else if (item instanceof ColaboradorExterno) {
                cantColaboradores++;
                ColaboradorExterno c = (ColaboradorExterno) item;
                sb.append("   -> Proveedor externo de: ").append(c.getEmpresa()).append("\n\n");
            }
        }

        sb.append("Total Guías: ").append(cantGuias)
          .append(" | Total Vehículos: ").append(cantVehiculos)
          .append(" | Total Colaboradores: ").append(cantColaboradores);
        return sb.toString();
    }
}