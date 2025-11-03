package ar.com.universitas.dao;
import java.util.List;
import ar.com.universitas.modelo.Persona;

public interface PersonaDAO {
    void insertar(Persona p) throws Exception;
    List<Persona> listarTodos() throws Exception;
  void actualizar(Persona p) throws Exception;
  void eliminar(int id) throws Exception;
}

