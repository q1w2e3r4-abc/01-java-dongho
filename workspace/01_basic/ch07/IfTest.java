package ch07;
import java.util.Scanner;
public class IfTest {
    public static void main(String[] args) {
        // 입력한 숫자가 3의 배수인 경우 3의배수 입니다. 출력 아닐 경우 홀수나 짝수 여부를 출력
        Scanner sc = new Scanner(System.in);
        System.out.print("숫자를 입력하시오. : ");
        int insert = sc.nextInt();
//
//        if(insert %3 ==0)
//        {
//            System.out.println("3의 배수이다.");
//        }
//        else{
//            System.out.println("3의 배수가 아니다. -> ");
//            if(insert%2==0)
//            {
//                System.out.print("짝수이다.");
//            }
//            else {
//                System.out.print("홀수이다.");
//            }
//        }
        if(insert %3 ==0) {
            System.out.println(insert + "3의 배수이다.");
        }
        else if(insert %2 == 0) {
            System.out.println(insert + "는/은 짝수이다.");
        }
        else{
            System.out.println(insert + "는/은 홀수이다.");}
    }
}
