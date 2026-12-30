package ch08;

public class WhileSolve {
    public static void main(String[] args) {
        System.out.println("[문제 1] while 문으로 1~10 합계 구하기");
        int i = 1;
        int sum = 0;

        while(i<=10)
        {
            sum += i;
            i++;
        }
        System.out.println(sum);
    }
}
