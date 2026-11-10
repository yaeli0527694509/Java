import java.util.Scanner;

public class Lesson2 {
    static Scanner in = new Scanner(System.in);

    // 1: קליטת מחרוזת ותו והדםסת המחרוזת עד התו שנקלט
    public static void printString(){
        System.out.println("enter string");
        String str = in.next();
        System.out.println("enter char");
        char ch = in.next().charAt(0);

        int i = str.indexOf(ch), j = 0;
        while (j < i){
            System.out.print(str.charAt(j++));
        }
    }

    // 2: קליטת 3 מחרוזות והדפסתם ע"פ סדר א.ב.
    public static void threeStrings(){
        System.out.println("enter 3 strings");
        String str1 = in.next();
        String str2 = in.next();
        String str3 = in.next();

        if (str1.compareTo(str2) < 0 && str1.compareTo(str3) < 0) {
            System.out.println(str1);
            if (str2.compareTo(str3) < 0) {
                System.out.println(str2);
                System.out.println(str3);
            }
            else {
                System.out.println(str3);
                System.out.println(str2);
            }
        }
        else if (str2.compareTo(str3) < 0) {
            System.out.println(str2);
            if (str1.compareTo(str3) < 0) {
                System.out.println(str1);
                System.out.println(str3);
            }
            else {
                System.out.println(str3);
                System.out.println(str1);
            }
        }
        else {
            System.out.println(str3);
            if (str2.compareTo(str1) < 0){
                System.out.println(str2);
                System.out.println(str1);
            }
            else {
                System.out.println(str1);
                System.out.println(str2);
            }
        }
    }

    // 3: קליטת מחרוזות, שרשורם והדפסת השרשור עד לקליטת "end"
    public static void printTillEnd(){
        System.out.println("enter strings");
        String str = in.next();
        String newStr="";
        while (!(str.equals("end"))) {
            newStr += str;
            str = in.next();
        }
        System.out.println(newStr);
    }

}
