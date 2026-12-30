package ch08;
import java.util.*;
public class ForGugudanTest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("구구단 단을 입력하시오 : ");
        int start = sc.nextInt();
        for(int i=1;i<=start;i++) {
            System.out.println(i+" * "+start+" = "+(i*start));
        }
    }
}
