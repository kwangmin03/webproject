package dao;

import dto.ProductDTO;
import util.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductDAO {

    public List<ProductDTO> getAllProducts() throws Exception {
        List<ProductDTO> list = new ArrayList<>();

        Connection conn = DBUtil.getConnection();
        String sql = "SELECT * FROM product ORDER BY id DESC";

        PreparedStatement pstmt = conn.prepareStatement(sql);
        ResultSet rs = pstmt.executeQuery();

        while (rs.next()) {
            ProductDTO dto = new ProductDTO(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getInt("price"),
                    rs.getString("img")
            );
            list.add(dto);
        }

        DBUtil.close(conn, pstmt, rs);
        return list;
    }

    public int insert(ProductDTO dto) throws Exception {
        Connection conn = DBUtil.getConnection();
        String sql = "INSERT INTO product(name, price, img) VALUES(?, ?, ?)";

        PreparedStatement pstmt = conn.prepareStatement(sql);
        pstmt.setString(1, dto.getName());
        pstmt.setInt(2, dto.getPrice());
        pstmt.setString(3, dto.getImg());

        int result = pstmt.executeUpdate();

        DBUtil.close(conn, pstmt);
        return result;
    }

    public ProductDTO getProduct(int id) throws Exception {
        ProductDTO dto = null;

        Connection conn = DBUtil.getConnection();
        String sql = "SELECT * FROM product WHERE id=?";

        PreparedStatement pstmt = conn.prepareStatement(sql);
        pstmt.setInt(1, id);

        ResultSet rs = pstmt.executeQuery();

        if (rs.next()) {
            dto = new ProductDTO(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getInt("price"),
                    rs.getString("img")
            );
        }

        DBUtil.close(conn, pstmt, rs);
        return dto;
    }
}