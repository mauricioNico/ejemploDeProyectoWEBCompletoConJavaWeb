package ar.com.universitas.dao;

import ar.com.universitas.modelo.Persona;
import java.util.List;

/**
 * Interfaz DAO: define las operaciones CRUD para Persona.
 */
public interface PersonaDAO {
    void insertar(Persona p) throws Exception;
    List<Persona> listarTodos() throws Exception;
}
