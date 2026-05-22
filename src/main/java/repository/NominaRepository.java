package repository;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import modelo.NominaDTO;

import java.io.*;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class NominaRepository implements Serializable {
    private static final long serialVersionUID = 1L;
    
    // El archivo se creará en la raíz de tu proyecto o donde corre el servidor
    private final String RUTA_ARCHIVO = "nominas.json";
    private final Gson gson;

    public NominaRepository() {
        // El GsonBuilder con setPrettyPrinting hace que el JSON se escriba ordenado y legible
        this.gson = new GsonBuilder().setPrettyPrinting().create();
    }

    /**
     * Guarda una nueva liquidación de nómina agregándola al archivo JSON existente.
     */
    public synchronized void guardar(NominaDTO nuevaNomina) {
        List<NominaDTO> listaActual = obtenerTodas();
        listaActual.add(nuevaNomina);
        
        try (Writer writer = new FileWriter(RUTA_ARCHIVO)) {
            gson.toJson(listaActual, writer);
        } catch (IOException e) {
            System.err.println("Error al escribir en el archivo JSON: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Lee el archivo JSON y retorna la lista completa de nóminas registradas.
     */
    public synchronized List<NominaDTO> obtenerTodas() {
        File archivo = new File(RUTA_ARCHIVO);
        
        // Si el archivo aún no existe, retornamos una lista vacía para empezar
        if (!archivo.exists()) {
            return new ArrayList<>();
        }

        try (Reader reader = new FileReader(archivo)) {
            Type tipoLista = new TypeToken<ArrayList<NominaDTO>>() {}.getType();
            List<NominaDTO> resultado = gson.fromJson(reader, tipoLista);
            return resultado != null ? resultado : new ArrayList<>();
        } catch (IOException e) {
            System.err.println("Error al leer el archivo JSON: " + e.getMessage());
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
}