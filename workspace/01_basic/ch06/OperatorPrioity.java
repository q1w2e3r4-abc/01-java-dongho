package ch06;

public class OperatorPrioity {
    public static void main(String[] args) {
        //1. 산술 연산자 우선순위 : 곱셈이 덧셈보다 우선이다
        int result1 = 5 + 3 * 10; // 35
        System.out.println("result1 = " + result1);
        // 2. 괄호를 사용하면 우선순위가 높아진다
        int result2 = (5 + 3) * 10; // 25
        System.out.println("result2 = " + result2);
        //3. 비교연산자와 논리연산자의 우선순위
        boolean result3 = 10 > 4 && 3 < 1; // true and false so false
        System.out.println("result3 = " + result3);

    }
}
