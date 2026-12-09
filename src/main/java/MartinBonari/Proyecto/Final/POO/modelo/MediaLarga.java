
package MartinBonari.Proyecto.Final.POO.modelo;

import MartinBonari.Proyecto.Final.POO.excepcion.DatosInvalidosException;

import jakarta.persistence.*;

@Entity
@Table(name = "medias_largas")
@PrimaryKeyJoinColumn(name = "producto_id")
public class MediaLarga extends Producto {

    private String rangoTalle;

    protected MediaLarga() {
    }

    public MediaLarga(int stock, String codigo, String nombre,
                      String detalle, double precio,
                      Categoria categoria, String rangoTalle) {
        super(stock, codigo, nombre, detalle, precio, categoria);
        this.rangoTalle = rangoTalle;
    }

    public String getRangoTalle() {
        return rangoTalle;
    }

    public void setRangoTalle(String rangoTalle) {
        this.rangoTalle = rangoTalle;
    }

    @Override
    protected void validarDatosEspecificos() {
        if (rangoTalle == null || rangoTalle.isBlank()) {
            throw new DatosInvalidosException("el talle no fue especificado");
        }
    }

    @Override
    protected void actualizarDatosEspecificos(Producto productoActualizado) {
        MediaLarga producto = (MediaLarga) productoActualizado;
        this.rangoTalle = producto.rangoTalle;
    }
}

