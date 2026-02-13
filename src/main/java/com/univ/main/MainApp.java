package com.univ.main;

import com.univ.dao.StudentDAO;
import com.univ.dto.StudentDTO;
import java.util.List;
import java.util.Scanner;

public class MainApp {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    StudentDAO dao = new StudentDAO(); // 일꾼(DAO) 고용

    while (true) {
      System.out.println("\n=== 대학교 학사 관리 시스템 ===");
      System.out.println("0. 종료");
      System.out.println("1. 학생 등록");
      System.out.println("2. 전체 학생 조회");
      System.out.println("3. 정보 수정");
      System.out.println("4. 정보 삭제");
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

      } else if (choice == 2) {
        // 2. 조회 기능
        List<StudentDTO> list = dao.getAllStudents();

        System.out.println(("\n--- 학생 목록 (" + list.size() + "명) ---"));

        if(list.isEmpty()){
          System.out.println(("등록된 학생이 없습니다."));
        } else {
          for(StudentDTO s: list){
            // 탭(\t)을 써서 줄을 맞춤
            System.out.println(s.getStudentId() + "\t" + s.getName() + "\t" + s.getMajor() + "\t" + s.getPhone());
          }
        }

      } else if(choice == 3) {
        // 3. 수정 기능
        System.out.print("수정할 학생의 학번 입력: ");

        int id = sc.nextInt();

        // 먼저 학생이 있는지 확인
        StudentDTO existingStudent = dao.getStudentById(id);
        if (existingStudent == null) {
          System.out.println("해당 학번의 학생이 없습니다.");
          continue;
        }

        System.out.println("현재 정보: " + existingStudent.getName());

        System.out.print("새로운 전공: ");
        String newMajor = sc.next();
        System.out.print("새로운 전화번호: ");
        String newPhone = sc.next();

        // 수정할 데이터를 담은 객체 생성 (이름은 그대로 둠)
        StudentDTO updateInfo = new StudentDTO(id, existingStudent.getName(), newMajor, newPhone);

        if(dao.updateStudent(updateInfo)){
          System.out.println("수정 완료!");
        }

      } else if (choice == 4) {
        // 4. 삭제 기능
        System.out.print("삭제할 학생의 학번 입력: ");

        int id = sc.nextInt();

        System.out.println("정말 삭제하시겠습니까? (1: 예 / 2: 아니오): ");

        int confirm = sc.nextInt();

        if(confirm == 1){
          if(dao.deleteStudent(id))System.out.println("삭제 완료!");
          else System.out.println("삭제 실패 (학번을 확인하세요)");
        } else System.out.println("삭제를 취소했습니다.");
      }
    }
  }
}
