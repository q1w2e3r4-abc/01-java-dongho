package hw01;

import java.util.Scanner;

// [문제 3] 피라미드 별 찍기
public class StarPyramidSolve {
    static void star(int n){
        int wid=n*2;
        System.out.println("Star pyramid");
        for(int i=n;i>=0;i--)
        {
            for(int j=0;j<wid+1;j++){
                if(j>=i && j<=wid-i)
                    System.out.print("*");
                else
                    System.out.print(" ");
            }
            System.out.println();
        }

    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n;
        while(true)
        {
            System.out.print("피라미드 층수 입력 : ");
            n=scanner.nextInt();
            if(n<1 || n>10){
                System.out.println("1~10사이의 숫자를 입력해 주시오.");
                continue;
            }
            break;
        }
        star(n);

    }
}
