package modelo;

import java.util.ArrayList;
import java.util.List;

public class RegistroCompras {

    private static final int LIMITE_BOLETAS = 3;
    private final List<Compra> compras = new ArrayList<>();

    public record Compra(
            String nombre,
            String apellido,
            String cedula,
            String concierto,
            int cantidad,
            String pago
    ) {
    }

    public int cupoDisponible(String cedula) {
        int compradas = 0;

        for (Compra compra : compras) {
            if (compra.cedula().equals(cedula)) {
                compradas += compra.cantidad();
            }
        }

        return LIMITE_BOLETAS - compradas;
    }

    public boolean registrar(Compra compra) {
        if (compra.cantidad() < 1
                || compra.cantidad() > cupoDisponible(compra.cedula())) {
            return false;
        }

        compras.add(compra);
        return true;
    }

    public List<Compra> getCompras() {
        return List.copyOf(compras);
    }
}