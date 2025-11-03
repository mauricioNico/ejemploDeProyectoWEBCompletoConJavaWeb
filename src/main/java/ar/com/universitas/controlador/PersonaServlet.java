package ar.com.universitas.controlador;

import ar.com.universitas.dao.PersonaDAO;
import ar.com.universitas.dao.PersonaDAOImpl;
import ar.com.universitas.modelo.Persona;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

public class PersonaServlet extends HttpServlet {
    private final PersonaDAO dao = new PersonaDAOImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String action = req.getParameter("action");
        try {
            if (action == null || action.isBlank() || "nuevo".equals(action)) {
                req.getRequestDispatcher("/WEB-INF/jsp/form.jsp").forward(req, resp);
                return;
            }
            
            if ("editar".equals(action)) {
                String idStr = req.getParameter("id");
                if (idStr != null && !idStr.isBlank()) {
                    int id = Integer.parseInt(idStr);
                    // Buscar la persona en la lista
                    for (Persona p : dao.listarTodos()) {
                        if (p.getId() != null && p.getId() == id) {
                            req.setAttribute("persona", p);
                            break;
                        }
                    }
                }
                req.getRequestDispatcher("/WEB-INF/jsp/form.jsp").forward(req, resp);
                return;
            }
            
            if ("eliminar".equals(action)) {
                String idStr = req.getParameter("id");
                if (idStr != null && !idStr.isBlank()) {
                    dao.eliminar(Integer.parseInt(idStr));
                }
                resp.sendRedirect(req.getContextPath() + "/personas?action=listar");
                return;
            }

            // Por defecto, mostrar lista
            List<Persona> personas = dao.listarTodos();
            req.setAttribute("personas", personas);
            req.getRequestDispatcher("/WEB-INF/jsp/lista.jsp").forward(req, resp);
        } catch (Exception e) {
            throw new ServletException("Error al procesar la solicitud", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");
        String idStr = req.getParameter("id");
        String nombre = req.getParameter("nombre");
        String apellido = req.getParameter("apellido");
        String email = req.getParameter("email");

        if (nombre == null || nombre.isBlank() ||
            apellido == null || apellido.isBlank() ||
            email == null || email.isBlank()) {
            req.setAttribute("error", "Todos los campos son obligatorios");
            req.getRequestDispatcher("/WEB-INF/jsp/form.jsp").forward(req, resp);
            return;
        }
        try {
            if (idStr != null && !idStr.isBlank()) {
                // Actualizar persona existente
                int id = Integer.parseInt(idStr);
                dao.actualizar(new Persona(id, nombre.trim(), apellido.trim(), email.trim()));
            } else {
                // Insertar nueva persona
                dao.insertar(new Persona(nombre.trim(), apellido.trim(), email.trim()));
            }
            resp.sendRedirect(req.getContextPath() + "/personas?action=listar"); // PRG
        } catch (Exception e) {
            req.setAttribute("error", "Error al guardar: " + e.getMessage());
            req.getRequestDispatcher("/WEB-INF/jsp/form.jsp").forward(req, resp);
        }
    }
}
