package ch08;

public class ForBreakContinuesTest {
    public static void main(String[] args) {
        int sum = 0;
        for(int i=1;i<=100;i++)
        {
            if(i%2==0) {
                continue;
            }
            sum += i;
        }
        System.out.println("Total salary is: "+sum);

        sum=0;
        int num = 1;
        while(true)
        {
            sum+=num;
            num++;
            if(num>100)
                break;
        }
        System.out.println("Total salary is: "+sum);
    }
}
