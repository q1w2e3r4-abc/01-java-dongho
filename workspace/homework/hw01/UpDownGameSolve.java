package hw01;

import java.util.*;

// [문제 3] 숫자 맞히기 게임
public class UpDownGameSolve {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random rand = new Random();
        int num = 32;
        int count = 0;
        while (true){
        System.out.print("1~50 사이 숫자 입력 : ");
        int answer = scanner.nextInt();
        if (answer<1 || answer>50){
            System.out.println("1부터 50사이의 숫자를 입력해 주세요");
            continue;
        }
        count++;
        if(answer > num)
        {
            System.out.println("Down");
        }
        else if(answer < num)
        {
            System.out.println("Up");
        }
        else
        {
            break;
        }
    }
        System.out.println("정답입니다. "+ count + "번만에 맞혔습니다.");

    }
}
