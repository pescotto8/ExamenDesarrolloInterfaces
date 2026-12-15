package tallermecanico.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Vehiculo {

    private final String matricula;
    private final String tipo;
    private final LocalDate fechaMatriculacion; // opcional: puede ser null
    private final String propietario;
    private final String telefono;              // opcional: puede estar vacío
    private final List<Reparacion> reparaciones = new ArrayList<>();

    public Vehiculo(String matricula, String tipo, LocalDate fechaMatriculacion,
                    String propietario, String telefono) {
        this.matricula = matricula;
        this.tipo = tipo;
        this.fechaMatriculacion = fechaMatriculacion;
        this.propietario = propietario;
        this.telefono = telefono;
    }

    public String getMatricula() {
        return matricula;
    }

    public String getTipo() {
        return tipo;
    }

    public LocalDate getFechaMatriculacion() {
        return fechaMatriculacion;
    }

    public String getPropietario() {
        return propietario;
    }

    public String getTelefono() {
        return telefono;
    }

    public List<Reparacion> getReparaciones() {
        return reparaciones;
    }

    /** Suma de los importes de todas las reparaciones del vehículo. */
    public double getCosteTotal() {
        double total = 0;
        for (Reparacion r : reparaciones) {
            total += r.getImporte();
        }
        return total;
    }
}
