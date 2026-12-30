package ch08;

public class WhileSalaryTest {
    public static void main(String[] args) {
        //첫달에 1원을 받고 매달 두배씩 받을 때
        // 몇개월이 지나야 1억을 넘기는가

        int month = 1;
        int salary = 1;
        while (salary < 100000000) {
            salary *=2;
            month++;
        }
        System.out.println(salary+"원 까지 걸린 개월 수 : "+month);
    }
}
