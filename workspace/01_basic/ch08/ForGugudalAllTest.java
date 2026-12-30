package ch08;

public class ForGugudalAllTest {
    public static void main(String[] args) {
        for(int i=1;i<=9;i+=3)
        {
           for(int k=i;k<i+3;k++)
               System.out.printf("|"+k+"단        ");
            System.out.println("|");
            for(int j=1;j<=9;j++)
            {
                for(int k=i;k<i+3;k++){
                    System.out.printf("|%d * %d = %2d ",k,j,k*j);
                }
                System.out.println("|");
            }
        }
    }
}
