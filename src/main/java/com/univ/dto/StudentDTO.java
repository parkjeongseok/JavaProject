package com.univ.dto;

// DTO - Data Transfer Object
// DB의 테이블과 1:1로 매칭되는 자바 객체
public class StudentDTO {
  private int studentId;
  private String name;
  private String major;
  private String phone;

  // 생성자 (Constructor)
  public StudentDTO(int studentId, String name, String major, String phone) {
    this.studentId = studentId;
    this.name = name;
    this.major = major;
    this.phone = phone;
  }

  // Getter 메소드 (데이터 꺼낼 때 사용)
  public int getStudentId() { return studentId; }
  public String getName() { return name; }
  public String getMajor() { return major; }
  public String getPhone() { return phone; }
}
