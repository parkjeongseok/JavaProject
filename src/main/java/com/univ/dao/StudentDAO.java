package com.univ.dao;

import com.univ.db.DBConnection;
import com.univ.dto.StudentDTO;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

// DAO - Data Access Object
// "DB 가서 처리 해줘"라고 시키면 SQL 처리하는 역할
public class StudentDAO {
  // 1. 학생 등록 기능 (INSERT)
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
      /*try {
        if (pstmt != null) pstmt.close();
        if (conn != null) conn.close();
      } catch (SQLException e) { e.printStackTrace(); }*/

      // 자원 정리 코드를 메소드로 뺌.
      closeResources(conn, pstmt, null);

    }
  }

  // 2. 전체 학생 목록 조회 (SELECT)
  public List<StudentDTO> getAllStudents() {
    Connection conn = null;
    PreparedStatement pstmt = null;
    List<StudentDTO> studentList = new ArrayList<>();
    ResultSet rs = null; // DB에서 가져온 결과

    String sql = "SELECT * FROM students ORDER BY student_id ASC";

    try {
      conn = DBConnection.getConnection();
      pstmt = conn.prepareStatement(sql);
      rs = pstmt.executeQuery(); // 조회할 때는 executeQuery()

      // 결과표(rs)를 한 줄씩 읽으면서 자바 객체(StudentDAO)로 변환
      while (rs.next()) {
        int id = rs.getInt("student_id");
        String name = rs.getString("name");
        String major = rs.getString("major");
        String phone = rs.getString("phone");

        // 변환된 학생을 리스트에 추가
        studentList.add(new StudentDTO(id, name, major, phone));
      }
    } catch (SQLException e) {
      System.out.println("조회 실패: " + e.getMessage());
    } finally {
      // 자원 정리 (매우 중요)
      /*try {
        if (rs != null)     rs.close();
        if (pstmt != null)  pstmt.close();
        if (conn != null)   conn.close();
      } catch (SQLException e) {
        e.printStackTrace();
      }*/
      // 자원 정리 코드를 메소드로 뺌.
      closeResources(conn, pstmt, rs);
    }
    return studentList; // 학생 명단 리턴
  }

  // 3. 학생 정보 수정 (UPDATE)
  // 학번(PK)을 기준으로 전공과 전화번호를 수정합니다.
  public boolean updateStudent(StudentDTO studentDTO) {
    Connection conn = null;
    PreparedStatement pstmt = null;

    String sql = "UPDATE students SET major = ?, phone = ? WHERE student_id = ?";

    System.out.println(studentDTO.getMajor());
    System.out.println(studentDTO.getPhone());

    try {
      conn = DBConnection.getConnection();
      pstmt = conn.prepareStatement(sql);

      // 물음표 채우기

      pstmt.setString(1, studentDTO.getMajor());  // 첫 번째 ? : 전공
      pstmt.setString(2, studentDTO.getPhone());  // 두 번째 ? : 전화번호
      pstmt.setInt(3, studentDTO.getStudentId()); // 세 번째 ? : 학번 (조건)

      int result = pstmt.executeUpdate();
      return result > 0;

    } catch (SQLException e) {
      System.out.println("수정 실패: " + e.getMessage());
      return false;
    } finally {
      closeResources(conn, pstmt, null); // 자원 정리 (아래 메소드 참조)
    }
  }

  // 4. 학생 정보 삭제 (DELETE)
  // 학번을 기준으로 데이터를 날려버린다.
  public boolean deleteStudent(int studentId) {
    Connection conn = null;
    PreparedStatement pstmt = null;

    String sql = "DELETE FROM students WHERE student_id = ?";

    try {
      conn = DBConnection.getConnection();
      pstmt = conn.prepareStatement(sql);

      pstmt.setInt(1, studentId);

      int result = pstmt.executeUpdate();
      return result > 0;

    } catch (SQLException e) {
      System.out.println("삭제 실패: " + e.getMessage());
      return false;
    } finally {
      closeResources(conn, pstmt, null);
    }
  }

  // 5. 학번으로 학생 1명 찾기 (상세 조회)
  public StudentDTO getStudentById(int studentId) {
    Connection conn = null;
    PreparedStatement pstmt = null;
    ResultSet rs = null;

    String sql = "SELECT * FROM students WHERE student_id = ?";

    System.out.println("🔍 조회를 시도하는 학번: [" + studentId + "]"); // 추가

    try {
      conn = DBConnection.getConnection();
      pstmt = conn.prepareStatement(sql);

      pstmt.setInt(1, studentId);
      rs = pstmt.executeQuery();

      if(rs.next()) {
        return new StudentDTO(
            rs.getInt("student_id"),
            rs.getString("name"),
            rs.getString("major"),
            rs.getString("phone")
        );
      }
    } catch (SQLException e) {
      e.printStackTrace();
    } finally {
      closeResources(conn, pstmt, rs);
    }

    return null; // 없으면 null 리턴
  }


  /// 자원 정리 공통 메소드 (try-catch 반복 코드 간편 처리)
  private void closeResources(Connection conn, PreparedStatement pstmt, ResultSet rs) {
    try {
      if (rs != null) rs.close();
      if(pstmt != null) pstmt.close();
      if(conn != null) conn.close();
    } catch (SQLException e) {e.printStackTrace();}
  }
}
