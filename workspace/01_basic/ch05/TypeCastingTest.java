package ch05;

public class TypeCastingTest {
    public static void main(String[] args) {
        int a = 2100000000;
        //double b = (double)a; // 명시적 형변환<int를 double로 변환하는거는 필요 없다.>
        double b = a;
        System.out.println(a + " -> " + b);
        double pi = 3.14;
        int p = (int)pi;
        System.out.println(pi + " -> " + p);
    }
}
