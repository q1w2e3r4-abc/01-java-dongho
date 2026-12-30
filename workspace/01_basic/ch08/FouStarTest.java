package ch08;

public class FouStarTest {
    /*
     star1
     *****
     *****
     *****
     *****
     *****
     */
    static void star1()
    {
        System.out.println("star1");
        for(int i=0;i<5;i++)
        {
            for(int j=0;j<5;j++)
            {
                System.out.print("*");
            }
            System.out.println();
        }
        System.out.println();

    }
    /*
     *
     **
     ***
     ****
     *****
     */
    static void star2(){
        System.out.println("star2");
        for(int i=1;i<=5;i++)
        {
            for(int j=0;j<i;j++)
            {
                System.out.print("*");
            }
            System.out.println();
        }

        System.out.println();
    }
    static void star3(){
        System.out.println("star3");
        for(int i=5;i>=1;i--)
        {
            for(int j=0;j<i;j++)
            {
                System.out.print("*");
            }
            System.out.println();
        }
    }
    static void star4()
    {
        System.out.println("star4");
        for(int i=0;i<5;i++)
        {
            if(i%4==0) {
                for (int j = 0; j < 5; j++) {
                    System.out.print("*");
                }
                System.out.println();
            }
            else {
                for (int j = 0; j < 5; j++) {
                    if (j % 4 != 0)
                        System.out.print(" ");
                    else
                        System.out.print("*");
                }
                System.out.println();
            }
        }
    }
    static void star5()
    {
        System.out.println("star5");
        for(int i=4;i>=0;i--)
        {
            for(int j=0;j<5;j++){
                if(i>j) {
                    System.out.print(" ");
                }
                else {
                    System.out.print("*");
                }
            }
            System.out.println();
        }
    }
    static void star6(){
        System.out.println("star6");
        for(int i=4;i>=0;i--)
        {
            for(int j=0;j<9;j++){
                if(j>=i && j<=8-i)
                    System.out.print("*");
                else
                    System.out.print(" ");
            }
            System.out.println();
        }

    }
    static void tree(){

    }
    public static void main(String[] args) {
        star1();
        star2();
        star3();
        star4();
        star5();
        star6();
        tree();

    }
}
