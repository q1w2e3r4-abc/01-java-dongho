package ch05;
import java.util.Scanner;
import java.util.zip.GZIPInputStream;

public class ScannerSolve {
    public static void main(String[] args) {
        System.out.println("=== [문제 1] Scanner로 두 수의 합계와 평균 출력 ===");
        Scanner sc = new Scanner(System.in);
        System.out.print("이름을 작성 : ");
        String name = sc.next();
        System.out.print("국어 점수(정수) : ");
        int kor = sc.nextInt();
        System.out.print("영어 점수(정수) : ");
        int eng = sc.nextInt();
        int sum = kor + eng;
        double avg = (double)sum/2;
        System.out.println(name + "님의 총점 : " +sum+" 평균 : "+  avg);
    }
}
