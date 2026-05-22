package modelo;

public class Empleado extends Persona {
    private static final long serialVersionUID = 1L;

    private double salarioBasico;
    private int diasTrabajados;
    private double porcentajeAbono; // Tu variable de adelanto/abono

    // Constructores
    public Empleado() {
        super();
        this.salarioBasico = 0.0;
        this.diasTrabajados = 0;
        this.porcentajeAbono = 0.0;
    }

    public Empleado(String nombre, String id, double salarioBasico, int diasTrabajados, double porcentajeAbono) {
        super(nombre, id);
        this.salarioBasico = salarioBasico;
        this.diasTrabajados = diasTrabajados;
        this.porcentajeAbono = porcentajeAbono;
    }

    // Getters y Setters
    public double getSalarioBasico() {
        return salarioBasico;
    }

    public void setSalarioBasico(double salarioBasico) {
        this.salarioBasico = salarioBasico;
    }

    public int getDiasTrabajados() {
        return diasTrabajados;
    }

    public void setDiasTrabajados(int diasTrabajados) {
        this.diasTrabajados = diasTrabajados;
    }

    public double getPorcentajeAbono() {
        return porcentajeAbono;
    }

    public void setPorcentajeAbono(double porcentajeAbono) {
        this.porcentajeAbono = porcentajeAbono;
    }
}