package dao;

import dto.MemberDTO;
import util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class MemberDAO {

    // 회원가입
    public int insert(MemberDTO dto) throws Exception {
        Connection conn = DBUtil.getConnection();

        String sql = "INSERT INTO member(userid, userpw, username, email, role) VALUES (?, ?, ?, ?, ?)";

        PreparedStatement pstmt = conn.prepareStatement(sql);
        pstmt.setString(1, dto.getUserId());
        pstmt.setString(2, dto.getUserPw());
        pstmt.setString(3, dto.getUserName());
        pstmt.setString(4, dto.getEmail());
        pstmt.setString(5, dto.getRole());

        int result = pstmt.executeUpdate();

        DBUtil.close(conn, pstmt);
        return result;
    }

    // 로그인
    public MemberDTO login(String id, String pw) throws Exception {
        Connection conn = DBUtil.getConnection();

        String sql = "SELECT * FROM member WHERE userid=? AND userpw=?";
        PreparedStatement pstmt = conn.prepareStatement(sql);

        pstmt.setString(1, id);
        pstmt.setString(2, pw);

        ResultSet rs = pstmt.executeQuery();

        MemberDTO dto = null;

        if (rs.next()) {
            dto = new MemberDTO(
                    rs.getString("userid"),
                    rs.getString("userpw"),
                    rs.getString("username"),
                    rs.getString("email"),
                    rs.getString("role")
            );
        }

        DBUtil.close(conn, pstmt, rs);
        return dto;
    }

    // 마이페이지 및 세션 정보 불러오기
    public MemberDTO findByUserId(String userId) throws Exception {
        Connection conn = DBUtil.getConnection();

        String sql = "SELECT * FROM member WHERE userid=?";
        PreparedStatement pstmt = conn.prepareStatement(sql);
        pstmt.setString(1, userId);

        ResultSet rs = pstmt.executeQuery();

        MemberDTO dto = null;

        if (rs.next()) {
            dto = new MemberDTO(
                    rs.getString("userid"),
                    rs.getString("userpw"),
                    rs.getString("username"),
                    rs.getString("email"),
                    rs.getString("role")
            );
        }

        DBUtil.close(conn, pstmt, rs);
        return dto;
    }
}
