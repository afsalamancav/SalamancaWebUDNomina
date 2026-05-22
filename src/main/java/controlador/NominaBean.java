package controlador;

import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.List;

import modelo.Empleado;
import modelo.NominaDTO;
import repository.NominaRepository;
import service.NominaService;

@Named("nominaBean") // Este es el nombre con el que llamarás al bean desde el archivo .xhtml
@SessionScoped       // Mantiene los datos vivos durante la sesión del usuario
public class NominaBean implements Serializable {
    private static final long serialVersionUID = 1L;

    // 1. Objetos para capturar datos de la vista
    private Empleado nuevoEmpleado;
    private List<NominaDTO> listaNominas;

    // 2. Inyección/Instancia de las capas de negocio y persistencia
    private final NominaService nominaService;
    private final NominaRepository nominaRepository;

    // Constructor donde inicializamos los servicios
    public NominaBean() {
        this.nominaService = new NominaService();
        this.nominaRepository = new NominaRepository();
    }

    // @PostConstruct ejecuta este método automáticamente apenas el Bean se crea
    @PostConstruct
    public void init() {
        this.nuevoEmpleado = new Empleado(); // Objeto limpio para el formulario
        this.listaNominas = nominaRepository.obtenerTodas(); // Carga el historial del JSON si existe
    }

    /**
     * Acción que se ejecuta al presionar el botón "Calcular Nómina" en la vista.
     */
    public String procesarLiquidacion() {
        // A. Enviamos el empleado con los datos capturados al servicio para calcular la matemática
        NominaDTO resultadoCalculado = nominaService.calcularNomina(this.nuevoEmpleado);

        // B. Guardamos el resultado de forma persistente en el archivo JSON (¡Tu Bono Extra!)
        nominaRepository.guardar(resultadoCalculado);

        // C. Actualizamos la lista en memoria para que la tabla web muestre el nuevo registro de inmediato
        this.listaNominas = nominaRepository.obtenerTodas();

        // D. Limpiamos el objeto empleado para dejar el formulario vacío para el siguiente registro
        this.nuevoEmpleado = new Empleado();

        // Retornamos null para que la aplicación permanezca en la misma página y refresque los datos
        return null;
    }

    // --- GETTERS Y SETTERS (Obligatorios para que JSF lea y escriba en la pantalla) ---

    public Empleado getNuevoEmpleado() {
        return nuevoEmpleado;
    }

    public void setNuevoEmpleado(Empleado nuevoEmpleado) {
        this.nuevoEmpleado = nuevoEmpleado;
    }

    public List<NominaDTO> getListaNominas() {
        return listaNominas;
    }

    public void setListaNominas(List<NominaDTO> listaNominas) {
        this.listaNominas = listaNominas;
    }
}