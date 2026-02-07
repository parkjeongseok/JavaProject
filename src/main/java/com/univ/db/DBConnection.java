package com.univ.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
  // 1. DB 서버 IP (리눅스 DB 서버 IP)
  private static final String URL = "jdbc:mysql://10.0.0.10:3306/university_db";
  // 이 문자열을 Connection String이라고 부르며, 규칙이 매우 엄격하다.
  // jdbc:mysql:// - 프로토콜이다. "지금 MySQL이랑 대화할 거야"라고 선언하는 것이다.

  // 2. DB 계정 정보
  private static final String USER = "jspark";
  private static final String PASSWORD = "jeongseok18145!";

  public static Connection getConnection() {

    Connection conn = null;

    try {
      // 3. 드라이버 로드 & 연결 시도
      Class.forName("com.mysql.cj.jdbc.Driver");

      conn = DriverManager.getConnection(URL, USER, PASSWORD);
      System.out.println("DB 연결 성공!!!");

    } catch (ClassNotFoundException e) {
      System.out.println("드라이버 로드 실패: " + e.getMessage());

    } catch (SQLException e) {
      System.out.println("DB 연결 실퍠 : " + e.getMessage());
    }
    return conn;
  }

  // 테스트용 메인 메소드
  public static void main(String[] args) {
    getConnection();
  }
}
