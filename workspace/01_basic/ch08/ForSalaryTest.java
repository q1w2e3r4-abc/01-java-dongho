package ch08;

public class ForSalaryTest {
    public static void main(String[] args) {
        //첫달에 1원을 받고 매달 두배씩 받을 때
        // 3년 째되는 날 얼마나 받는가

        int month = 1;
        long salary = 1;
        for(int i=0;i<35;i++)
        {
            salary *=2;
            month++;
        }
        System.out.println("3년 째 되는날 돈 : "+salary+" 개월 수 : "+month);
    }
}
