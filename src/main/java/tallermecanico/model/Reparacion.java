package tallermecanico.model;

import java.time.LocalDate;

public class Reparacion {

    private final LocalDate fecha;
    private final String motivo;
    private final double importe;

    public Reparacion(LocalDate fecha, String motivo, double importe) {
        this.fecha = fecha;
        this.motivo = motivo;
        this.importe = importe;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public String getMotivo() {
        return motivo;
    }

    public double getImporte() {
        return importe;
    }
}
