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
        if (action == null || action.isBlank() || "nuevo".equals(action)) {
            req.getRequestDispatcher("/WEB-INF/jsp/form.jsp").forward(req, resp);
            return;
        }

        try {
            List<Persona> personas = dao.listarTodos();
            req.setAttribute("personas", personas);
            req.getRequestDispatcher("/WEB-INF/jsp/lista.jsp").forward(req, resp);
        } catch (Exception e) {
            throw new ServletException("Error al listar personas", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");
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
            dao.insertar(new Persona(nombre, apellido, email));
            resp.sendRedirect(req.getContextPath() + "/personas?action=listar");
        } catch (Exception e) {
            req.setAttribute("error", "Error al guardar: " + e.getMessage());
            req.getRequestDispatcher("/WEB-INF/jsp/form.jsp").forward(req, resp);
        }
    }
}
