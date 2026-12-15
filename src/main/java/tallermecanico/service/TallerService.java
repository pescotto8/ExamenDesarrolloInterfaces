package tallermecanico.service;

import tallermecanico.dao.VehiculoDao;
import tallermecanico.model.Reparacion;
import tallermecanico.model.Vehiculo;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/** Lógica de negocio y validación. Si un dato no es válido lanza IllegalArgumentException. */
public class TallerService {

    public static final String TURISMO = "Turismo";
    public static final String FURGONETA = "Furgoneta";
    public static final String MOTO = "Moto";
    public static final List<String> TIPOS = List.of(TURISMO, FURGONETA, MOTO);

    private final VehiculoDao dao;

    public TallerService(VehiculoDao dao) {
        this.dao = dao;
    }

    /**
     * Vehículos cuya matrícula contiene el texto y son del tipo indicado.
     * Con el texto vacío y el tipo a null devuelve todos.
     */
    public List<Vehiculo> buscar(String textoMatricula, String tipo) {
        String texto = normalizarMatricula(textoMatricula);
        List<Vehiculo> encontrados = new ArrayList<>();
        for (Vehiculo v : dao.listar()) {
            boolean coincideMatricula = v.getMatricula().contains(texto);
            boolean coincideTipo = tipo == null || v.getTipo().equals(tipo);
            if (coincideMatricula && coincideTipo) {
                encontrados.add(v);
            }
        }
        return encontrados;
    }

    public void eliminar(Vehiculo vehiculo) {
        dao.eliminar(vehiculo);
    }

    public int contarPorTipo(String tipo) {
        return buscar("", tipo).size();
    }

    public double getTotalFacturado() {
        double total = 0;
        for (Vehiculo v : dao.listar()) {
            total += v.getCosteTotal();
        }
        return total;
    }

    public void altaVehiculo(String matricula, String tipo, LocalDate fechaMatriculacion,
                             String propietario, String telefono) {
        String matriculaLimpia = normalizarMatricula(matricula);
        if (matriculaLimpia.isEmpty()) {
            throw new IllegalArgumentException("La matrícula es obligatoria.");
        }
        if (tipo == null) {
            throw new IllegalArgumentException("El tipo es obligatorio.");
        }
        if (propietario.isBlank()) {
            throw new IllegalArgumentException("El propietario es obligatorio.");
        }
        if (!telefono.matches("[0-9]*")) {
            throw new IllegalArgumentException("El teléfono solo admite números.");
        }
        for (Vehiculo v : dao.listar()) {
            if (v.getMatricula().equals(matriculaLimpia)) {
                throw new IllegalArgumentException("Ya existe un vehículo con la matrícula " + matriculaLimpia + ".");
            }
        }
        dao.guardar(new Vehiculo(matriculaLimpia, tipo, fechaMatriculacion, propietario.strip(), telefono));
    }

    /** El importe llega como texto y admite coma o punto decimal: 180,50 o 180.50. */
    public void registrarReparacion(Vehiculo vehiculo, LocalDate fecha, String motivo, String importe) {
        if (fecha == null) {
            throw new IllegalArgumentException("La fecha es obligatoria.");
        }
        if (motivo.isBlank()) {
            throw new IllegalArgumentException("El motivo es obligatorio.");
        }
        String importeLimpio = importe.strip();
        if (importeLimpio.isEmpty()) {
            throw new IllegalArgumentException("El importe es obligatorio.");
        }
        if (!importeLimpio.matches("[0-9]{1,7}([.,][0-9]{1,2})?")) {
            throw new IllegalArgumentException("El importe debe ser un número positivo, por ejemplo 180,50.");
        }
        double valor = Double.parseDouble(importeLimpio.replace(',', '.'));
        if (valor == 0) {
            throw new IllegalArgumentException("El importe debe ser mayor que cero.");
        }
        vehiculo.getReparaciones().add(new Reparacion(fecha, motivo.strip(), valor));
    }

    private String normalizarMatricula(String matricula) {
        return matricula.replace(" ", "").toUpperCase();
    }
}
