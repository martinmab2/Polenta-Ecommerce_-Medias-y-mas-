package MartinBonari.Proyecto.Final.POO.manager;

import MartinBonari.Proyecto.Final.POO.excepcion.*;
import java.time.LocalDate;

import org.springframework.stereotype.Component;

import MartinBonari.Proyecto.Final.POO.modelo.*;
@Component
public class ManagerPromociones {
    private static final double DESCUENTO_SOQUETES = 0.05;
    private static final double DESCUENTO_MEDIAS_LARGAS = 0.05;
    private static final double DESCUENTO_VOLUMEN = 0.10;
    private static final double DESCUENTO_TEMPORADA = 0.06;
    private static final double DESCUENTO_MAXIMO = 0.20;
    
    public double calcularDescuento(Carrito carrito, LocalDate fecha) {
        if(carrito == null) {
            throw new DatosInvalidosException("El carrito es nulo");
        }
        if(fecha == null) {
            throw new DatosInvalidosException("La fecha es nula");
        }
        double descuentoTotal = 0;
        for(ItemCarrito item : carrito.getItems()) {
            Producto producto = item.getProducto();
            int cantidad = item.getCantidad();
            double porcentaje = 0;
            if(producto instanceof MediaSoquete && cantidad >= 3) {
                porcentaje += DESCUENTO_SOQUETES;
            }
            if(producto instanceof MediaLarga && cantidad >= 2) {
                porcentaje += DESCUENTO_MEDIAS_LARGAS;
            }
            if(cantidad >= 10) {
                porcentaje += DESCUENTO_VOLUMEN;
            }
            if(esTemporada(producto, fecha) && cantidad >= 5) {
                porcentaje += DESCUENTO_TEMPORADA;
            }
            porcentaje = Math.min(porcentaje, DESCUENTO_MAXIMO);
            descuentoTotal += item.calcularPrecio() * porcentaje;
        }
        return descuentoTotal;
    }

    private boolean esTemporada(Producto producto, LocalDate fecha) {
        int mes = fecha.getMonthValue();
        // Invierno: junio, julio y agosto.
        if(producto instanceof MediaLarga && mes >= 6 && mes <= 8) {
            return true;
        }
        // Verano: diciembre, enero y febrero.
        if(producto instanceof MediaSoquete && 
           (mes == 12 || mes == 1 || mes == 2)) {
            return true;
        }
        return false;
    }
}
