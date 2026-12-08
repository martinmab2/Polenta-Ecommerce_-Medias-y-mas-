
package MartinBonari.Proyecto.Final.POO;

import MartinBonari.Proyecto.Final.POO.manager.ManagerProducto;
import MartinBonari.Proyecto.Final.POO.modelo.Categoria;
import MartinBonari.Proyecto.Final.POO.modelo.MediaLarga;
import MartinBonari.Proyecto.Final.POO.modelo.MediaSoquete;

public class PruebaCatalogo {

    public static void main(String[] args) {
        ManagerProducto manager = new ManagerProducto();
        Categoria categoria1 = new Categoria("Deportivas", "CAT-01");
        Categoria categoria2 = new Categoria("Invierno", "CAT-02");
        // PRUEBA 1: Registro de categorías
        try {
            manager.registrarCategoria(categoria1);
            manager.registrarCategoria(categoria2);
            System.out.println("PRUEBA 1: Categorías registradas correctamente");
        } catch (IllegalArgumentException e) {
            System.out.println("PRUEBA 1: ERROR: " + e.getMessage());
        }

        // PRUEBA 2: Registro de producto
        MediaSoquete productoOriginal = new MediaSoquete(10, "MED-001", "Soquete deportivo","Algodon", 5000, categoria1, 40);
        try {
            manager.registrarProducto(productoOriginal);
            System.out.println("PRUEBA 2: Producto registrado correctamente");
        } catch (IllegalArgumentException e) {
            System.out.println("PRUEBA 2: ERROR: " + e.getMessage());
        }

        // PRUEBA 3: Modificación válida y cambio de categoría
        try {
            MediaSoquete productoActualizado = new MediaSoquete(15, "MED-001", "Soquete deportivo premium","Algodon reforzado", 6500, categoria2, 41);
            manager.modificarProducto(productoActualizado);
            System.out.println("PRUEBA 3: Modificación válida");
            System.out.println("Stock actualizado: " + productoOriginal.getStock());
            System.out.println("Nombre actualizado: " + productoOriginal.getNombre());
            System.out.println("Categoría correcta: "+ (productoOriginal.getCategoria() == categoria2));
            System.out.println("Categoría anterior vacía: "+ categoria1.getProductos().isEmpty());
            System.out.println("Producto en categoría nueva: "+ categoria2.getProductos().contains(productoOriginal));
        } catch (IllegalArgumentException e) {
            System.out.println("PRUEBA 3: ERROR: " + e.getMessage());
        }

        // PRUEBA 4: Modificación con stock negativo
        try {
            MediaSoquete productoInvalido = new MediaSoquete(-5, "MED-001", "Soquete defectuoso","Algodon", 7000, categoria1, 40);
            manager.modificarProducto(productoInvalido);
            System.out.println("PRUEBA 4: ERROR: Se aceptó un stock negativo");
        } catch (IllegalArgumentException e) {
            System.out.println("PRUEBA 4: Excepción esperada: " + e.getMessage());
        }
        System.out.println("Producto conserva stock: "+ (productoOriginal.getStock() == 15));
        System.out.println("Producto conserva categoría: "+ (productoOriginal.getCategoria() == categoria2));

        // PRUEBA 5: Modificación con categoría inexistente
        try {
            Categoria categoriaNoRegistrada =new Categoria("Verano", "CAT-99");
            MediaSoquete productoConCategoriaInvalida = new MediaSoquete(20, "MED-001", "Soquete verano","Algodon", 8000, categoriaNoRegistrada, 42);
            manager.modificarProducto(productoConCategoriaInvalida);
            System.out.println("PRUEBA 5: ERROR: Se aceptó una categoría inexistente");
        } catch (IllegalArgumentException e) {
            System.out.println("PRUEBA 5: Excepción esperada: " + e.getMessage());
        }
        System.out.println("Producto conserva stock: "+ (productoOriginal.getStock() == 15));
        System.out.println("Producto conserva categoría: "+ (productoOriginal.getCategoria() == categoria2));
        
     // PRUEBA 6: Categoría nula
        probarError("Categoría nula",
            () -> manager.registrarCategoria(null));

        // PRUEBA 7: Nombre vacío
        probarError("Nombre de categoría vacío",
            () -> manager.registrarCategoria(
                new Categoria("", "CAT-03")));

        // PRUEBA 8: Código vacío
        probarError("Código de categoría vacío",
            () -> manager.registrarCategoria(
                new Categoria("Verano", "")));

        // PRUEBA 9: Código duplicado
        probarError("Categoría duplicada",
            () -> manager.registrarCategoria(
                new Categoria("Otra deportiva", "CAT-01")));
        
     // PRUEBA 10: Producto nulo
        probarError("Producto nulo",
            () -> manager.registrarProducto(null));

        // PRUEBA 11: Producto duplicado
        probarError("Producto duplicado",
            () -> manager.registrarProducto(
                new MediaSoquete(5, "MED-001", "Otro soquete",
                    "Algodon", 3000, categoria2, 39)));

        // PRUEBA 12: Categoría nula
        probarError("Categoría nula en producto",
            () -> manager.registrarProducto(
                new MediaSoquete(5, "MED-002", "Soquete",
                    "Algodon", 3000, null, 39)));

        // PRUEBA 13: Categoría inexistente
        Categoria categoriaFalsa = new Categoria("Verano", "CAT-99");

        probarError("Categoría no registrada",
            () -> manager.registrarProducto(
                new MediaSoquete(5, "MED-002", "Soquete",
                    "Algodon", 3000, categoriaFalsa, 39)));
        
     // PRUEBA 14: Código vacío
        probarError("Código de producto vacío",
            () -> manager.registrarProducto(
                new MediaSoquete(5, "", "Soquete",
                    "Algodon", 3000, categoria1, 39)));

        // PRUEBA 15: Nombre vacío
        probarError("Nombre de producto vacío",
            () -> manager.registrarProducto(
                new MediaSoquete(5, "MED-002", "",
                    "Algodon", 3000, categoria1, 39)));

        // PRUEBA 16: Stock negativo
        probarError("Stock negativo",
            () -> manager.registrarProducto(
                new MediaSoquete(-1, "MED-002", "Soquete",
                    "Algodon", 3000, categoria1, 39)));

        // PRUEBA 17: Precio igual a cero
        probarError("Precio cero",
            () -> manager.registrarProducto(
                new MediaSoquete(5, "MED-002", "Soquete",
                    "Algodon", 0, categoria1, 39)));

        // PRUEBA 18: Precio negativo
        probarError("Precio negativo",
            () -> manager.registrarProducto(
                new MediaSoquete(5, "MED-002", "Soquete",
                    "Algodon", -100, categoria1, 39)));

        // PRUEBA 19: Talle inferior al permitido
        probarError("Talle inferior al permitido",
            () -> manager.registrarProducto(
                new MediaSoquete(5, "MED-002", "Soquete",
                    "Algodon", 3000, categoria1, 0)));

        // PRUEBA 20: Talle superior al permitido
        probarError("Talle superior al permitido",
            () -> manager.registrarProducto(
                new MediaSoquete(5, "MED-002", "Soquete",
                    "Algodon", 3000, categoria1, 61)));
        
     // PRUEBA 22: Producto nulo
        probarError("Modificar producto nulo",
            () -> manager.modificarProducto(null));

        // PRUEBA 23: Producto inexistente
        probarError("Modificar producto inexistente",
            () -> manager.modificarProducto(
                new MediaSoquete(5, "MED-999", "Soquete",
                    "Algodon", 3000, categoria2, 39)));

        // PRUEBA 24: Producto de otra subclase
        probarError("Modificar con otra subclase",
            () -> manager.modificarProducto(
                new MediaLarga(5, "MED-001", "Media larga",
                    "Algodon", 3000, categoria2, "38-42")));

        // PRUEBA 25: Categoría inexistente
        probarError("Modificar con categoría inexistente",
            () -> manager.modificarProducto(
                new MediaSoquete(5, "MED-001", "Soquete",
                    "Algodon", 3000, categoriaFalsa, 39)));

        // PRUEBA 26: Nombre vacío
        probarError("Modificar con nombre vacío",
            () -> manager.modificarProducto(
                new MediaSoquete(5, "MED-001", "",
                    "Algodon", 3000, categoria2, 39)));

        // PRUEBA 27: Precio inválido
        probarError("Modificar con precio inválido",
            () -> manager.modificarProducto(
                new MediaSoquete(5, "MED-001", "Soquete",
                    "Algodon", 0, categoria2, 39)));
        
     // PRUEBA 28: Modificación sin cambiar categoría
        try {
            MediaSoquete productoActualizado = new MediaSoquete(
                25, "MED-001", "Soquete actualizado",
                "Algodon premium", 9000, categoria2, 42
            );

            manager.modificarProducto(productoActualizado);

            System.out.println("PRUEBA 28: Modificación correcta");
            System.out.println("Stock actualizado: "
                + (productoOriginal.getStock() == 25));
            System.out.println("Categoría conservada: "
                + (productoOriginal.getCategoria() == categoria2));
            System.out.println("Un solo producto en categoría: "
                + (categoria2.getProductos().size() == 1));

        } catch (IllegalArgumentException e) {
            System.out.println("PRUEBA 28: ERROR: " + e.getMessage());
        }
        
     // PRUEBA: Impedir eliminar categoría con productos
        probarError("Eliminar categoría con productos",
            () -> manager.eliminarCategoria(categoria2));
        
     // PRUEBA 29: Categoría nula
        probarError("Modificar categoría nula",
            () -> manager.modificarCategoria(null));

        // PRUEBA 30: Categoría inexistente
        probarError("Modificar categoría inexistente",
            () -> manager.modificarCategoria(
                new Categoria("Verano", "CAT-99")));

        // PRUEBA 31: Nombre vacío
        probarError("Modificar con nombre vacío",
            () -> manager.modificarCategoria(
                new Categoria("", "CAT-01")));

        // PRUEBA 32: Modificación válida
        try {
            Categoria categoriaModificada =
                new Categoria("Deportivas Premium", "CAT-01");

            manager.modificarCategoria(categoriaModificada);

            System.out.println("PRUEBA 32: Categoría modificada: "
                + categoria1.getNombre());

        } catch (IllegalArgumentException e) {
            System.out.println("PRUEBA 32: ERROR: " + e.getMessage());
        }
        
     // PRUEBA 33: Producto nulo
        probarError("Eliminar producto nulo",
            () -> manager.eliminarProducto(null));

        // PRUEBA 34: Producto inexistente
        probarError("Eliminar producto inexistente",
            () -> manager.eliminarProducto(
                new MediaSoquete(5, "MED-999", "Soquete",
                    "Algodon", 3000, categoria2, 39)));

        // PRUEBA 35: Eliminación correcta
        try {
            manager.eliminarProducto(productoOriginal);

            System.out.println("PRUEBA 35: Producto eliminado");
            System.out.println("Producto fuera de categoría: "
                + categoria2.getProductos().isEmpty());

        } catch (IllegalArgumentException e) {
            System.out.println("PRUEBA 35: ERROR: " + e.getMessage());
        }
        
     // PRUEBA 36: Categoría nula
        probarError("Eliminar categoría nula",
            () -> manager.eliminarCategoria(null));

        // PRUEBA 37: Categoría inexistente
        probarError("Eliminar categoría inexistente",
            () -> manager.eliminarCategoria(categoriaFalsa));

        // PRUEBA 38: Eliminar categoría vacía
        try {
            manager.eliminarCategoria(categoria2);

            System.out.println("PRUEBA 38: Categoría eliminada correctamente");

        } catch (IllegalArgumentException e) {
            System.out.println("PRUEBA 38: ERROR: " + e.getMessage());
        }
        
     // PRUEBA 39: Impedir eliminar categoría con productos
        probarError("Eliminar categoría con productos",
            () -> manager.eliminarCategoria(categoria2));
        
     // PRUEBA 40: Talle mínimo válido
        try {
            manager.registrarProducto(
                new MediaSoquete(5, "MED-004", "Soquete talle mínimo",
                    "Algodon", 3000, categoria1, 1));

            System.out.println("PRUEBA 40: Talle 1 aceptado");

        } catch (IllegalArgumentException e) {
            System.out.println("PRUEBA 40: ERROR: " + e.getMessage());
        }

        // PRUEBA 41: Talle máximo válido
        try {
            manager.registrarProducto(
                new MediaSoquete(5, "MED-005", "Soquete talle máximo",
                    "Algodon", 3000, categoria1, 60));

            System.out.println("PRUEBA 41: Talle 60 aceptado");

        } catch (IllegalArgumentException e) {
            System.out.println("PRUEBA 41: ERROR: " + e.getMessage());
        }
    }

        private static void probarError(String nombre, Runnable operacion) {
            try {
            	operacion.run();
            	System.out.println(nombre + ": ERROR, no se lanzó excepción");
            } catch (IllegalArgumentException e) {
                System.out.println(nombre + ": Excepción esperada: " + e.getMessage());
            }
        }
        
        
}
