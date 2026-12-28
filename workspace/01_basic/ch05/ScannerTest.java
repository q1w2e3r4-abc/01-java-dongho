package ch05;

import java.util.*;

public class ScannerTest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("이름를 입력하시오 : ");
        String name = sc.next();
        System.out.print("나이를 입력하시오 : ");
        int age = sc.nextInt();
        System.out.print("키를 입력하시오 : ");
        double hight = sc.nextDouble();

        System.out.println("입력 결과 - 이름 : "+name+" 나이 : "+age+" 키 : "+hight);
    }
}
