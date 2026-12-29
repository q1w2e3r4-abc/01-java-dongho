package ch06;

public class OperatorTest {
 public static void main(String[] args) {
     int num1 = 10;
     int num2 = 20;
     int num3;
     int num4;
     double num5;

     num3 = num2 * num1 ;
     num4 = num2 % num1 ;
     num5 = num2 / (double)num1 ;
     System.out.println(num2 + " * " + num1 + " =" + num3);
     System.out.println(num2 + " % " + num1 + " = " + num4);
     System.out.println(num2 + " / " + num1 + " = " + num5);

     System.out.println("++" + num1 + " = " + ++num1);
     System.out.print(num1 + "++ = " + num1++ + " -> ");
     System.out.println(num1);
 }
}
