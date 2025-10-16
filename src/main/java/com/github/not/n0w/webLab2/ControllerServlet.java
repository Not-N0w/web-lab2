package com.github.not.n0w.webLab2;

import java.io.*;
import java.util.ArrayList;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

@WebServlet("/controller")
public class ControllerServlet extends HttpServlet {
    @Override
    public void init(ServletConfig config) throws ServletException {
        super.init(config);
        getServletContext().setAttribute("hits", new ArrayList<>());
    }

    @Override
    protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String method = request.getMethod();
        String radius = request.getParameter("r");
        String x = request.getParameter("x");
        String y = request.getParameter("y");
        String clearHistory = request.getParameter("clearHistory");

        if("POST".equalsIgnoreCase(method) && clearHistory != null && clearHistory.equals("true")) {
            getServletContext().setAttribute("hits", new ArrayList<>());
            response.setStatus(HttpServletResponse.SC_OK);
            return;
        }
        else if (!"GET".equalsIgnoreCase(method) || radius == null || x == null || y == null) {
            request.getRequestDispatcher("/index.jsp").forward(request, response);
            return;
        }
        request.getRequestDispatcher("/area-check").forward(request, response);
    }
}