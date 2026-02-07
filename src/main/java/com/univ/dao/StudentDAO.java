package com.univ.dao;

import com.univ.db.DBConnection;
import com.univ.dto.StudentDTO;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class StudentDAO {
  // 학생 등록 기능 (INSERT)
  public boolean insertStudent(StudentDTO studentDTO) {
    Connection conn = null;
    PreparedStatement pstmt = null;
    // SQL 템플릿 (?는 나중에 채워넣을 빈칸입니다)
    String sql = "INSERT INTO students (student_id, name, major, phone) VALUES (?, ?, ?, ?)";

    try {
      conn = DBConnection.getConnection(); // 1. 연결 가져오기
      pstmt = conn.prepareStatement(sql);  // 2. SQL 준비

      // 3. 빈칸(?) 채우기
      pstmt.setInt(1, studentDTO.getStudentId());
      pstmt.setString(2, studentDTO.getName());
      pstmt.setString(3, studentDTO.getMajor());
      pstmt.setString(4, studentDTO.getPhone());

      // 4. 실행 (executeUpdate는 영향받은 행의 개수를 리턴함)
      int result = pstmt.executeUpdate();

      return result > 0; // 1개 이상 등록되면 true

    } catch (SQLException e) {
      System.out.println("등록 실패: " + e.getMessage());
      return false;
    } finally {
      // 5. 자원 정리 (매우 중요! 안 하면 서버 터짐)
      try {
        if (pstmt != null) pstmt.close();
        if (conn != null) conn.close();
      } catch (SQLException e) { e.printStackTrace(); }
    }
  }
}
