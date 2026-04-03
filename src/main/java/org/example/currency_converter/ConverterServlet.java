package org.example.currency_converter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.text.DecimalFormat;

@WebServlet(name = "ConverterServlet", value = "/convert")
public class ConverterServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        request.setCharacterEncoding("UTF-8");

        float rate = Float.parseFloat(request.getParameter("rate"));
        float usd = Float.parseFloat(request.getParameter("usd"));

        float vnd = rate * usd;

        DecimalFormat formatter = new DecimalFormat("000,000.00");
        String formattedVnd = formatter.format(vnd);
        String formattedUsd = formatter.format(usd);

        PrintWriter writer = response.getWriter();
        writer.println("<html>");
        writer.println("<h1>Rate: " + rate + "</h1>");
        writer.println("<h1>USD: " + formattedUsd + "</h1>");
        writer.println("<h1>VND: " + formattedVnd + " VNĐ</h1>");
        writer.println("<h1> Số tiền của Hữu đang có trong tài khoản là: " + formattedVnd + " VND </h1>");
        writer.println("</html>");

        writer.println("<br><a href='index.jsp'><button>Back</button></a>");
        writer.println("</html>");
    }
}

