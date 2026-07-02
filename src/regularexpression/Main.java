package regularexpression;

import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println(validDateEmail(sc.nextLine()));
    }

    static boolean  validDateEmail(String email) {
        Pattern pattern  = Pattern.compile("[a-zA-Z][a-zA-Z0-9-.]*@[a-zA-Z]+\\.[a-zA-Z]+");
        Matcher m = pattern.matcher(email);
        return m.matches();
    }
}


