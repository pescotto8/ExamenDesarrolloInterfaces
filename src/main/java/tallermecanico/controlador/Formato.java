package tallermecanico.controlador;

import javafx.scene.control.DatePicker;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/** Formato de fechas e importes, igual en todas las ventanas. */
public class Formato {

    private static final DateTimeFormatter FECHA = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private Formato() {
    }

    public static String fecha(LocalDate fecha) {
        return fecha.format(FECHA);
    }

    public static String euros(double importe) {
        return String.format("%.2f €", importe);
    }

    /**
     * Fecha de un DatePicker. Si se ha escrito a mano algo que no es una fecha,
     * avisa en vez de ignorarlo.
     */
    public static LocalDate leerFecha(DatePicker datePicker) {
        String escrito = datePicker.getEditor().getText();
        String valor = datePicker.getConverter().toString(datePicker.getValue());
        if (!escrito.equals(valor)) {
            throw new IllegalArgumentException("La fecha no es válida. Usa el formato dd/mm/aaaa.");
        }
        return datePicker.getValue();
    }
}
