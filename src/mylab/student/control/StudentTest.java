package mylab.student.control;

import mylab.student.entity.Student;
import mylab.student.exception.InvalidGradeException;

public class StudentTest {
    public static void main(String[] args) {

        //try/catch 구문 선언
        try {
            //Student 객체 생성
            Student student = new Student();

            //학생 정보 설정
            student.setStudentId("20260001");
            student.setName("김민수");
            student.setMajor("컴퓨터공학");
            student.setGrade(3);

            //학생 정보 출력
            System.out.println(student.getName() + " / " +
                student.getMajor() + " / " +
                student.getGrade() + "학년");

            //학년 변경 요청
            System.out.println("5학년으로 변경");
            student.setGrade(5);

        } catch (InvalidGradeException e) {
        	System.out.println(e.getMessage());
        }

    }
}