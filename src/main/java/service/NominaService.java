package service;

import java.io.Serializable;
import modelo.Empleado;
import modelo.NominaDTO;

public class NominaService implements Serializable {
    private static final long serialVersionUID = 1L;

    // Constante que tenías en tu clase Nomina original
    private final double AUX_TRANS_BASE = 250000.0;

    /**
     * Toma un objeto Empleado con los datos de entrada y genera
     * un NominaDTO con toda la liquidación matemática procesada.
     */
    public NominaDTO calcularNomina(Empleado emp) {
        NominaDTO dto = new NominaDTO();

        // 1. Pasar datos básicos de identificación y entrada
        dto.setNombre(emp.getNombre());
        dto.setId(emp.getId());
        dto.setSalarioBasico(emp.getSalarioBasico());
        dto.setDiasTrabajados(emp.getDiasTrabajados());
        dto.setPorcentajeAbono(emp.getPorcentajeAbono());

        // 2. Calcular Sueldo Devengado (Salario proporcional a los días trabajados)
        // Fórmula original: ((getSalarioBasico())/30) * getDias()
        double sueldoDevengado = (emp.getSalarioBasico() / 30.0) * emp.getDiasTrabajados();
        dto.setSueldoDevengado(sueldoDevengado);

        // 3. Calcular Auxilio de Transporte (Si el básico es menor o igual a 2 SMMLV de tu regla)
        // Fórmula original: if(getSalarioBasico() <= (2 * 1750000))
        double auxTransporte = 0.0;
        if (emp.getSalarioBasico() <= (2 * 1750000.0)) {
            auxTransporte = AUX_TRANS_BASE;
        }
        dto.setAuxilioTransporte(auxTransporte);

        // 4. Calcular Deducciones obligatorias de Ley (4% sobre el sueldo devengado)
        // Fórmula original: calcularSalario()*4/100
        double salud = (sueldoDevengado * 4.0) / 100.0;
        double pension = (sueldoDevengado * 4.0) / 100.0;
        dto.setDeduccionSalud(salud);
        dto.setDeduccionPension(pension);

        // 5. Calcular el Descuento por Abono / Adelanto
        // Fórmula original: ((calcularSalario() / 100) * getAbono())
        double descuentoAbono = (sueldoDevengado / 100.0) * emp.getPorcentajeAbono();
        dto.setDescuentoAbono(descuentoAbono);

        // 6. Consolidar Totales
        double totalDevengado = sueldoDevengado + auxTransporte;
        double totalDeducciones = salud + pension + descuentoAbono;
        dto.setTotalDevengado(totalDevengado);
        dto.setTotalDeducciones(totalDeducciones);

        // 7. Calcular Neto a Pagar
        // Fórmula original: calcularSalario() - salud - pension - Abono + aux
        double netoPagar = sueldoDevengado - salud - pension - descuentoAbono + auxTransporte;
        dto.setNetoPagar(netoPagar);

        return dto;
    }
}