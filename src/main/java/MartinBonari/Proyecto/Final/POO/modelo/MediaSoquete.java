
package MartinBonari.Proyecto.Final.POO.modelo;

import MartinBonari.Proyecto.Final.POO.excepcion.DatosInvalidosException;

import jakarta.persistence.*;

@Entity
@Table(name = "medias_soquete")
@PrimaryKeyJoinColumn(name = "producto_id")
public class MediaSoquete extends Producto {

    private int talleExacto;

    protected MediaSoquete() {
    }

    public MediaSoquete(int stock, String codigo, String nombre,
                        String detalle, double precio,
                        Categoria categoria, int talleExacto) {
        super(stock, codigo, nombre, detalle, precio, categoria);
        this.talleExacto = talleExacto;
    }

    public int getTalleExacto() {
        return talleExacto;
    }

    public void setTalleExacto(int talleExacto) {
        this.talleExacto = talleExacto;
    }

    @Override
    protected void validarDatosEspecificos() {
        if (talleExacto <= 0 || talleExacto > 60) {
            throw new DatosInvalidosException("el talle tiene un valor incoherente");
        }
    }

    @Override
    protected void actualizarDatosEspecificos(Producto productoActualizado) {
        MediaSoquete producto = (MediaSoquete) productoActualizado;
        this.talleExacto = producto.talleExacto;
    }
}
