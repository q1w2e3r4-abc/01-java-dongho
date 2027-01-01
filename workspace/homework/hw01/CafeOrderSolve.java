package hw01;

import java.util.Scanner;

// [문제 1] 카페 음료 주문 계산기
public class CafeOrderSolve {

    static int price = 0;
    static int pay=0;
    static int get_order(){
        Scanner sc=new Scanner(System.in);
        System.out.println("1. 아메리카노(3000) | 2. 라페라떼(3500) | 3. 바닐라라떼(4000) | 0. 주문 종료");
        System.out.print("메뉴 번호 입력 : ");
        return sc.nextInt();
    }
    static void get_price(int n){
        Scanner sc=new Scanner(System.in);
        System.out.print("메뉴의 수량을 입력 : ");
        int total = sc.nextInt();
        price += total*n;

    }
    public static void main(String[] args) {
        int menu =0;
        while(true){
            menu=get_order();
            switch(menu){
                case 1:{
                    get_price(3000);
                    break;
                }
                case 2:{
                    get_price(3500);
                    break;
                }
                case 3:{
                    get_price(4000);
                    break;
                }
                case 0:{
                    int dc=0;
                    if(price>=15000){
                        dc =price / 10;
                        pay = price-(int)dc;
                    }


                    System.out.println("총 주문 금액 : "+price+"원");
                    System.out.println("할인 금액 : "+(int)dc);
                    System.out.println("최종 결제 금액 : "+pay);

                    return;

                }
                default:{
                    System.out.println("잘못된 입력입니다. ");
                }
                }
            }
        }
}
