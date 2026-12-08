package MartinBonari.Proyecto.Final.POO.manager;

import java.util.ArrayList;
import java.util.List;

import MartinBonari.Proyecto.Final.POO.modelo.Compra;

public class ManagerCarrito {
	private List<Compra> historialCompras;
	
	public ManagerCarrito() {
		historialCompras=new ArrayList<>();
	}
}
