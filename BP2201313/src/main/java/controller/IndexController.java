package controller;

import dao.ProductDAO;
import dto.ProductDTO;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/index.do")
public class IndexController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        try {
            ProductDAO dao = new ProductDAO();
            List<ProductDTO> list = dao.getAllProducts();

            req.setAttribute("products", list);
            req.getRequestDispatcher("/views/index.jsp").forward(req, resp);

        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
