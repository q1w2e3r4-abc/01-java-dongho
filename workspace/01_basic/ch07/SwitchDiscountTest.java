package ch07;
/*

 */
public class SwitchDiscountTest {
//    public static void main(String[] args) {
//        String tier = "gold";
//        int price = 10000;
//        int discount;
//        double total = price;
//        switch (tier) {
//            case "gold":
//            case "GOLD":
//                discount = 50;
//                break;
//            case "silver":
//            case "SILVER":
//                discount = 30;
//                break;
//            case "bronze":
//            case "BRONZE":
//                discount = 10;
//                break;
//           default:
//            discount = 0;
//
//        }
//        total = price * (1- (double) discount /100);
//        System.out.println("등급 : "+ tier);
//        System.out.println("할인율 : "+discount+"%");
//        System.out.println("결제 금액 " +total + "원");
//
//    }
    public static void main(String[] args) {
        int score = 90;
        if (score < 0 || score > 100) {
            System.out.println("올바르지 않은 입력");
            return;
        }
        char grade = switch (score / 10) {
            case 10, 9 -> 'A';
            case 8 -> 'B';
            case 7 -> 'C';
            case 6 -> 'D';
            default ->'F';
        };
        System.out.println("학점 : " + grade);
    }
}
