package com.github.not.n0w.webLab2;

import com.github.not.n0w.webLab2.model.Hit;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/area-check")
public class AreaCheckServlet extends HttpServlet {


    private Hit getHit(HttpServletRequest request) throws IllegalArgumentException{
        float startTime = LocalDateTime.now().getNano();
        BigDecimal x,y,r;
        try {
            x = new BigDecimal(request.getParameter("x"));
            y = new BigDecimal(request.getParameter("y"));
            r = new BigDecimal(request.getParameter("r"));
        }
        catch (Exception e) {
            throw new IllegalArgumentException("Invalid request parameter");
        }

        boolean isHit = AreaChecker.hit(x, y, r);

        LocalDateTime dateTime = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
        String formattedTime = dateTime.format(formatter);
        float executionTime = (LocalDateTime.now().getNano() - startTime) / 1000000f;
        return new Hit(x,y,r, isHit, executionTime,formattedTime);
    }
    private void dropError(String message, HttpServletResponse response) throws IOException {
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        response.getWriter().print(message);
    }
    private void processAJAXRequest(HttpServletRequest request, HttpServletResponse response, Hit hit) throws IOException {
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        response.getWriter().print(hit.toString());
    }

    private void processRegularRequest(HttpServletRequest request, HttpServletResponse response, Hit hit) throws ServletException, IOException {
        try {
            ParamsValidator.strictValidate(hit.getX(), hit.getY(), hit.getR());
        }
        catch (Exception e) {
            dropError(e.getMessage(), response);
            return;
        }
        request.setAttribute("hit", hit);
        request.getRequestDispatcher("/hit-page.jsp").forward(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        Hit hit;
        try {
            hit = getHit(request);
        }
        catch (IllegalArgumentException e) {
            response.setStatus(HttpServletResponse.SC_FORBIDDEN);
            response.setCharacterEncoding("UTF-8");
            response.getWriter().write(e.getMessage());
            return;
        }

        @SuppressWarnings("unchecked")
        List<Hit> hits = (List<Hit>) getServletContext().getAttribute("hits");
        hits.add(0, hit);
        getServletContext().setAttribute("hits", hits);

        String accept = request.getHeader("Accept");
        if (accept != null && accept.contains("application/json")) {
            processAJAXRequest(request, response, hit);
        }
        else {
            processRegularRequest(request, response, hit);
        }
    }
}
