package ch08;
import java.util.Random;
public class WhileDiceTest {
    public static void main(String[] args) {
        int num = 0;
        int count = 0;
        Random rand = new Random();
        while (num != 6) {
         num = rand.nextInt(6) + 1;
            System.out.println(num);
         count++;
        }
        System.out.println(count+" 6이 나오기 까지 던진 횟수");
    }
}
