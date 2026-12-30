package ch08;

public class BreakContinuesQuiz {
    public static void main(String[] args) {
        System.out.println("=== [문제 1] continues로 3의 배수 건너뛰기");

        for(int i=1;i<=10;i++)
        {
            if((i&3)==0)
                continue;
            System.out.print(i+" ");
        }
        System.out.println();
        System.out.println("=== [문제 2] break로 합계가 50 넘으면 멈추기");
        int sum = 0;
        for(int i=1;i<=100;i++)
        {
            if(sum>=50)
                break;
            sum+=i;
        }
        System.out.println(sum);
        int j = 1;
        while(true)
        {
            if(sum>=50)
                break;
            sum+=j++;
        }
        System.out.println(sum);
    }
}
