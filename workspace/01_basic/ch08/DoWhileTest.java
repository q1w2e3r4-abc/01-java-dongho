package ch08;
import java.util.*;
public class DoWhileTest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int menu;
        do{
            System.out.println("=== 메뉴 ===");
            System.out.println("1. 아메리카노");
            System.out.println("2. 카페라떼");
            System.out.println("0. 종료");
            menu = sc.nextInt();

            switch(menu){
                case 1-> System.out.println("아메리카노 주문");
                case 2-> System.out.println("카페라떼 주문");
                case 3 -> {
                    System.out.println("종료 되었음");
                }
                default-> System.out.println("잘못된 입력");
            }
        }while(menu!=0);
    }
}
