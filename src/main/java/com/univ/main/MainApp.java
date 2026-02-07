package com.univ.main;

import com.univ.dao.StudentDAO;
import com.univ.dto.StudentDTO;
import java.util.Scanner;

public class MainApp {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    StudentDAO dao = new StudentDAO(); // 일꾼(DAO) 고용

    while (true) {
      System.out.println("\n=== 대학교 학사 관리 시스템 ===");
      System.out.println("1. 학생 등록");
      System.out.println("");
      System.out.println("0. 종료");
      System.out.print("선택 >> ");

      int choice = sc.nextInt();

      if (choice == 0) {
        System.out.println("시스템을 종료합니다.");
        break;
      } else if (choice == 1) {
        // 입력 받기
        System.out.print("학번 입력: ");
        int id = sc.nextInt();
        System.out.print("이름 입력: ");
        String name = sc.next();
        System.out.print("전공 입력: ");
        String major = sc.next();
        System.out.print("연락처 입력: ");
        String phone = sc.next();

        // 데이터 뭉치기 (DTO 생성)
        StudentDTO newStudent = new StudentDTO(id, name, major, phone);

        // 일꾼에게 시키기 (DAO 호출)
        boolean isSuccess = dao.insertStudent(newStudent);

        if (isSuccess) {
          System.out.println("학생 등록 성공!");
        } else {
          System.out.println("학생 등록 실패!");
        }
      }
    }
  }
}
