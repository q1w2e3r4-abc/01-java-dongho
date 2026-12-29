package ch06;

public class OperatorPrioritySolve {
    public static void main(String[] args) {
        System.out.println("=== [문제 1] 괄호로 연산 우선순위 지정 ===");
        int result1 = (5+3)*2;
        System.out.println("result1 : " + result1);

        System.out.println("=== [문제 2] 괄호로 연산 우선순위 지정 ===");
        int score = 82;
        String grade = score>=90 ? "A" : "B";
        System.out.println("Grade : " + grade);

        System.out.println("=== [문제 3] 비교 연산자와 논리 연산자의 결합 ===");
        int age= 25;
        boolean haseTicket = true;
        boolean canEnter = age >=10 && haseTicket == true;
        System.out.println("canEnter : " + canEnter);
    }
}
