package es.daw;

import es.daw.config.ServerConfig;
import es.daw.utils.Descuentos;

public class Main {
    public static void main(String[] args) {
        System.out.println("Iniciando GestorNotas en el puerto: " + ServerConfig.PUERTO_SERVIDOR);
        double precioFinal = Descuentos.aplicarDescuento(100.0, 15.0);
        System.out.println("Ejemplo precio con descuento (100 - 15): " + precioFinal);
    }
}
