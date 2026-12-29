package ch07;

public class SwitchTest{
    public static void main(String[] args) {
        int month=10;
        switch(month){
            case 1: case 3: case 5: case 7: case 8: case 10: case 12:
                System.out.println(month + "의 마지막날은 31일이다.");
                break;
            case 4: case 6: case 9: case 11:
                System.out.println(month+"의 마지막날은 30일이다.");
                break;
            case 2:
                System.out.println(month + "의 마지막날은 28일이다.");
                break;
            default:
                System.out.println("올바르지 않은 입력이다.");
        }
    }
}
