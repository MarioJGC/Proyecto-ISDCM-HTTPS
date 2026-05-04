package controlador;

import dao.UsuarioDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import modelo.Usuario;

import java.io.IOException;

@WebServlet(name = "ServletRegistro", urlPatterns = {"/ServletRegistro"})
public class ServletRegistro extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("registro.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String name           = param(request, "name");
        String lastname       = param(request, "lastname");
        String email          = param(request, "email");
        String username       = param(request, "username");
        String password       = param(request, "password");
        String repeatPassword = param(request, "repeatPassword");

        if (name.isEmpty() || lastname.isEmpty() || email.isEmpty()
                || username.isEmpty() || password.isEmpty()) {
            request.setAttribute("error", "Todos los campos son obligatorios.");
            request.getRequestDispatcher("registro.jsp").forward(request, response);
            return;
        }

        if (!password.equals(repeatPassword)) {
            request.setAttribute("error", "Las contraseñas no coinciden.");
            request.getRequestDispatcher("registro.jsp").forward(request, response);
            return;
        }

        UsuarioDAO dao = new UsuarioDAO();
        String validacion = dao.validarCampos(email, username);

        if ("email".equals(validacion)) {
            request.setAttribute("error", "El email ya está en uso.");
            request.getRequestDispatcher("registro.jsp").forward(request, response);
            return;
        }
        if ("username".equals(validacion)) {
            request.setAttribute("error", "El nombre de usuario ya está en uso.");
            request.getRequestDispatcher("registro.jsp").forward(request, response);
            return;
        }
        if ("error_db".equals(validacion)) {
            request.setAttribute("error", "Error al conectar con la base de datos.");
            request.getRequestDispatcher("registro.jsp").forward(request, response);
            return;
        }

        Usuario u = new Usuario();
        u.setName(name);
        u.setLastName(lastname);
        u.setEmail(email);
        u.setUserName(username);
        u.setPassword(password);

        if (dao.insertarUsuario(u)) {
            response.sendRedirect("registroExitoso.jsp");
        } else {
            request.setAttribute("error", "Error al registrar el usuario. Inténtalo de nuevo.");
            request.getRequestDispatcher("registro.jsp").forward(request, response);
        }
    }

    private String param(HttpServletRequest req, String name) {
        String v = req.getParameter(name);
        return v != null ? v.trim() : "";
    }
}
