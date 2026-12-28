package ch05;

public class TypeCastingSolve {
    public static void main(String[] args) {
        System.out.println("== [문제 1] 자동 형변환 ===");
        int score = 95;
        double doublescore = score;
        System.out.println("doubleScore : "+doublescore);

        System.out.println("=== [문제 2] 강제 형변환 ===");
        double avg = 87.9;
        int intAvg = (int) avg;
        System.out.println("intAvg : "+intAvg);

        System.out.println("=== [문제3] 문자와 정수의 형변환 ===");
        char ch = 'A';
        int code = ch;
        System.out.println("A의 code value : "+code);
    }
}
