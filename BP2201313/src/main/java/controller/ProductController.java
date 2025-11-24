package controller;

import dao.ProductDAO;
import dto.ProductDTO;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("*.do")
public class ProductController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String uri = req.getRequestURI();

        try {
            if (uri.endsWith("list.do")) {

                ProductDAO dao = new ProductDAO();
                List<ProductDTO> list = dao.getAllProducts();

                req.setAttribute("products", list);
                req.getRequestDispatcher("/views/product/list.jsp").forward(req, resp);

            } else if (uri.endsWith("detail.do")) {

                int id = Integer.parseInt(req.getParameter("id"));
                ProductDAO dao = new ProductDAO();
                ProductDTO dto = dao.getProduct(id);

                req.setAttribute("product", dto);
                req.getRequestDispatcher("/views/product/detail.jsp").forward(req, resp);

            } else if (uri.endsWith("form.do")) {

                req.getRequestDispatcher("/views/product/form.jsp").forward(req, resp);
            }

        } catch (Exception e) {
            throw new ServletException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String uri = req.getRequestURI();

        try {
            if (uri.endsWith("insert.do")) {
                req.setCharacterEncoding("UTF-8");

                String name = req.getParameter("name");
                int price = Integer.parseInt(req.getParameter("price"));
                String img = req.getParameter("img");

                ProductDTO dto = new ProductDTO(0, name, price, img);

                ProductDAO dao = new ProductDAO();
                dao.insert(dto);

                resp.sendRedirect("list.do");
            }

        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}