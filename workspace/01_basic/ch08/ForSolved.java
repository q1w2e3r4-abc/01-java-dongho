package ch08;

public class ForSolved {
    public static void main(String[] args) {
        // 1~100 합계
        int total=0;
        for(int i=1;i<=100;i++)
        {
            total+=i;
        }
        System.out.println(total);

        // 1~100 홀수 합계
        total=0;
        for(int i=1;i<=100;i++)
        {
            if(i%2!=0) {
                total += i;
            }
        }
        System.out.println(total);

        // 1~100 홀수 합계
        total=0;
        for(int i=1;i<=100;i+=1)
        {
            if(i%2==0) {
                total += i;
            }
        }
        System.out.println(total);

    }


}
