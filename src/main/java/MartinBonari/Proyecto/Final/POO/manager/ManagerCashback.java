
package MartinBonari.Proyecto.Final.POO.manager;

import java.time.LocalDateTime;
import java.time.YearMonth;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import MartinBonari.Proyecto.Final.POO.excepcion.DatosInvalidosException;
import MartinBonari.Proyecto.Final.POO.modelo.Cliente;
import MartinBonari.Proyecto.Final.POO.modelo.Compra;
import MartinBonari.Proyecto.Final.POO.repository.CompraRepository;

@Service
public class ManagerCashback {
    private static final double PORCENTAJE_CASHBACK = 0.12;
    private static final double COMPRA_MINIMA = 30000;
    private static final double LIMITE_MENSUAL = 15000;
    private final CompraRepository compraRepository;
    public ManagerCashback(CompraRepository compraRepository) {
        this.compraRepository = compraRepository;
    }

    @Transactional(readOnly = true)
    public double calcularCashback(Cliente cliente, double totalConDescuento) {
        if (cliente == null) {
            throw new DatosInvalidosException("El cliente es nulo");
        }
        if (cliente.getId() == null) {
            throw new DatosInvalidosException("El cliente no está registrado");
        }
        if (totalConDescuento < 0) {
            throw new DatosInvalidosException("El total no puede ser negativo");
        }
        if (totalConDescuento <= COMPRA_MINIMA) {
            return 0;
        }
        YearMonth mesActual = YearMonth.now();
        LocalDateTime inicio = mesActual.atDay(1).atStartOfDay();
        LocalDateTime fin = mesActual.plusMonths(1).atDay(1).atStartOfDay().minusNanos(1);
        List<Compra> comprasDelMes=compraRepository.findByCliente_IdAndFechaBetween(cliente.getId(), inicio, fin);
        double acumulado = 0;
        for (Compra compra : comprasDelMes) {
            acumulado += compra.getCashbackObtenido();
        }
        double disponible = LIMITE_MENSUAL - acumulado;
        if (disponible <= 0) {
            return 0;
        }
        double cashback = totalConDescuento * PORCENTAJE_CASHBACK;
        return Math.min(cashback, disponible);
    }
}

