package tallermecanico.dao;

import tallermecanico.model.Reparacion;
import tallermecanico.model.Vehiculo;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/** Acceso a los datos. Se guardan en memoria: se pierden al cerrar la aplicación. */
public class VehiculoDao {

    private final List<Vehiculo> vehiculos = new ArrayList<>();

    public VehiculoDao() {
        cargarDatosDeEjemplo();
    }

    public List<Vehiculo> listar() {
        return new ArrayList<>(vehiculos);
    }

    public void guardar(Vehiculo vehiculo) {
        vehiculos.add(vehiculo);
    }

    public void eliminar(Vehiculo vehiculo) {
        vehiculos.remove(vehiculo);
    }

    private void cargarDatosDeEjemplo() {
        Vehiculo v1 = new Vehiculo("1234ABC", "Turismo", LocalDate.of(2018, 6, 20), "Javier Ortega", "600555666");
        v1.getReparaciones().add(new Reparacion(LocalDate.of(2025, 2, 14), "Cambio de frenos", 180.50));
        v1.getReparaciones().add(new Reparacion(LocalDate.of(2025, 3, 2), "Revisión pre-ITV", 65.00));

        Vehiculo v2 = new Vehiculo("5678DEF", "Turismo", LocalDate.of(2020, 1, 15), "Lucía Romero", "611222333");
        v2.getReparaciones().add(new Reparacion(LocalDate.of(2025, 5, 9), "Cambio de aceite", 79.90));

        Vehiculo v3 = new Vehiculo("9012GHJ", "Turismo", null, "Carmen Vidal", "");

        Vehiculo v4 = new Vehiculo("3456KLM", "Furgoneta", LocalDate.of(2016, 9, 3), "Andrés Molina", "622333444");
        v4.getReparaciones().add(new Reparacion(LocalDate.of(2025, 1, 20), "Cambio de embrague", 540.00));
        v4.getReparaciones().add(new Reparacion(LocalDate.of(2025, 6, 11), "Neumáticos nuevos", 320.00));

        Vehiculo v5 = new Vehiculo("7890NPR", "Furgoneta", LocalDate.of(2021, 11, 28), "Marta Salas", "633444555");

        Vehiculo v6 = new Vehiculo("2345STV", "Moto", LocalDate.of(2019, 4, 7), "Sergio Campos", "644555666");
        v6.getReparaciones().add(new Reparacion(LocalDate.of(2025, 4, 18), "Cambio de cadena", 95.75));

        Vehiculo v7 = new Vehiculo("6789WXY", "Moto", LocalDate.of(2023, 7, 1), "Elena Prieto", "");

        Vehiculo v8 = new Vehiculo("4321BCD", "Moto", null, "Raúl Navarro", "655666777");

        vehiculos.addAll(List.of(v1, v2, v3, v4, v5, v6, v7, v8));
    }
}
