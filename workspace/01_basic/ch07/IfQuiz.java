package ch07;
import java.util.Scanner;
public class IfQuiz {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("학점을 입력하시오. : ");
        int score = sc.nextInt();
        if(score<0 || score>100){
            System.out.println("올바르지 않은 입력입니다.");
            return;
        }
        char grade;
        if(score>=90){
            grade = 'A';
        }
        else if(score>=80){
            grade = 'B';
        }
        else if(score>=70){
            grade = 'C';
        }
        else if(score>=60){
            grade = 'D';
        }
        else{
            grade = 'F';
        }
        System.out.println("학점 : " + grade);
    }
}
