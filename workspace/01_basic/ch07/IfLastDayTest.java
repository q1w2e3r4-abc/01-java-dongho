package ch07;

public class IfLastDayTest {
    public static void main(String[] args) {
        // 입력받은 월의 마지막 날짜를 출력하시오.
        int month = 9;
        //ver01
//        if(month <= 8){
//            if(month == 8 || month == 7){
//                System.out.println(month + "월의 마지막 날짜는 31일이다.");
//            }
//            else if(month==2)
//            {
//                System.out.println(month+"월의 마지막 날짜는 28일이다.");
//            }
//            else if(month%3==0){
//                System.out.println(month+"월의 마지막 날짜는 31일이다.");
//            }
//            else {
//                System.out.println(month+"월의 마지막 날짜는 30일이다.");
//            }
//        }
//        else {
//            if(month%3==0){
//                System.out.println(month+"월의 마지막 날짜는 30일이다.");
//            }
//            else{
//                System.out.println(month+"월의 마지막 날짜는 31일이다.");
//            }
//        }
        //ver 02
//        if(month ==1 || month ==3 || month == 5 || month == 7 || month ==8 || month ==10 || month ==12) {
//            System.out.println(month+"월은 31일이다.");
//        }
//        else if(month == 2)
//        {
//            System.out.println(month +"월은 28일이다.");
//        }
//        else {
//            System.out.println(month+"월은 30일이다.");
//        }
        //ver03
        if(month == 2){
            System.out.println(month + "월은 28일이다.");
        }
        else if(month == 4 || month == 6 || month == 9 || month == 11){
            System.out.println(month + "월은 30일이다.");
        }
        else {
            System.out.println(month+"월은 31일이다.");
        }
    }


}
