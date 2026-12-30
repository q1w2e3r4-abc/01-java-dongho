package ch07;

public class SwitchQuiz {
    public static void main(String[] args) {
// 01
// admin일 경우 관리자 권한 출력, user 일경우 일반 사용자 출력
//        String role = "ADMIN"; // admin or user
//        //둘다 아닐 경우 권한 없음을 출력
//        switch (role) {
//            case "ADMIN":
//                System.out.println("관리자 권한");
//                break;
//            case "USER":
//                System.out.println("일반 사용자");
//                break;
//            default:
//                System.out.println("권한 없음");
//        }

        // switch expression
        // 01
//        //admin일 경우 관리자 권한 출력, user 일경우 일반 사용자 출력
//        String role = "ADMIN"; // admin or user
//        //둘다 아닐 경우 권한 없음을 출력
//        String answer = switch (role) {
//            case "ADMIN" -> "관리자 권한";
//            case "USER" -> "일반 사용자";
//            default -> "권한 없음";
//        };
//        System.out.println(answer);
        //02
        //sun, sat 경우 주말 출력
        // 나머지는 평일을 출력
//        String day = "MON";
//        switch (day) {
//            case "MON":
//            case "TUE":
//            case "WED":
//            case "THU":
//            case "FRI":
//                System.out.println("평일");
//                break;
//            case "SAT":
//            case "SUN":
//                System.out.println("주말");
//                break;
//            default:
//                System.out.println("알 수 없음");
//        }

//        //02 switch expression
//        //sun, sat 경우 주말 출력
//        // 나머지는 평일을 출력
//        String day = "MON";
//        switch (day) {
//            case "MON","TUE","WED","THU","FRI" -> System.out.println("평일");
//            case "SAT","SUN" -> System.out.println("주말");
//            default -> System.out.println("알 수 없음");
//        }

        //03
//        // 1이면 하나, 2이면 둘, 나머지는 기타 출력
//        int num = 2;
//        switch (num) {
//            case 1:
//                System.out.println("one");
//                break;
//            case 2:
//                System.out.println("two");
//                break;
//            default:
//                System.out.println("기타");
//        }

//        int num = 2;
//        switch (num) {
//            case 1 -> System.out.println("one");
//            case 2 -> System.out.println("two");
//            default ->  System.out.println("기타");
//        }

    }
}
