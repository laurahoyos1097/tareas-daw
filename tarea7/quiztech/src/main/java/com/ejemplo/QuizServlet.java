package com.ejemplo;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/quiz")
public class QuizServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("text/html; charset=UTF-8");
        PrintWriter out = response.getWriter();
        out.println("<h2>¿Cuál es la función principal de un servidor DNS?</h2>");
        out.println("<form method='post'>");
        out.println("<label><input type='radio' name='respuesta' value='dns' required> "
                + "Resolver nombres de dominio a direcciones IP</label><br>");
        out.println("<label><input type='radio' name='respuesta' value='dhcp'> "
                + "Asignar direcciones IP automáticamente</label><br>");
        out.println("<button type='submit'>Enviar</button></form>");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html; charset=UTF-8");
        String respuesta = request.getParameter("respuesta");
        response.getWriter().println("dns".equals(respuesta)
                ? "<h2>Correcto</h2>"
                : "<h2>Incorrecto</h2>");
    }
}