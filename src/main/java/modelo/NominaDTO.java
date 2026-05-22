package modelo;

public class NominaDTO extends Empleado {
    private static final long serialVersionUID = 1L;

    private double sueldoDevengado;
    private double auxilioTransporte;
    private double deduccionSalud;
    private double deduccionPension;
    private double descuentoAbono;
    private double totalDevengado;
    private double totalDeducciones;
    private double netoPagar;

    // Constructor por defecto
    public NominaDTO() {
        super();
    }

    // Getters y Setters para los resultados calculados
    public double getSueldoDevengado() {
        return sueldoDevengado;
    }

    public void setSueldoDevengado(double sueldoDevengado) {
        this.sueldoDevengado = sueldoDevengado;
    }

    public double getAuxilioTransporte() {
        return auxilioTransporte;
    }

    public void setAuxilioTransporte(double auxilioTransporte) {
        this.auxilioTransporte = auxilioTransporte;
    }

    public double getDeduccionSalud() {
        return deduccionSalud;
    }

    public void setDeduccionSalud(double deduccionSalud) {
        this.deduccionSalud = deduccionSalud;
    }

    public double getDeduccionPension() {
        return deduccionPension;
    }

    public void setDeduccionPension(double deduccionPension) {
        this.deduccionPension = deduccionPension;
    }

    public double getDescuentoAbono() {
        return descuentoAbono;
    }

    public void setDescuentoAbono(double descuentoAbono) {
        this.descuentoAbono = descuentoAbono;
    }

    public double getTotalDevengado() {
        return totalDevengado;
    }

    public void setTotalDevengado(double totalDevengado) {
        this.totalDevengado = totalDevengado;
    }

    public double getTotalDeducciones() {
        return totalDeducciones;
    }

    public void setTotalDeducciones(double totalDeducciones) {
        this.totalDeducciones = totalDeducciones;
    }

    public double getNetoPagar() {
        return netoPagar;
    }

    public void setNetoPagar(double netoPagar) {
        this.netoPagar = netoPagar;
    }
}