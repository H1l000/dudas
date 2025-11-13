import java.util.Scanner;

public class Utils {
    static Scanner sc = new Scanner(System.in);

    public static int validaInt(String s) {
        System.out.print(s);
        while(!sc.hasNextInt()) {
            System.out.println("Por favor, introduce un número entero");
            sc.nextLine();
        }
        return sc.nextInt();
    }

    public static String validaString(String s) {
        String inputStr = "";
        System.out.print(s);

        do {
            inputStr = sc.nextLine();
            if (inputStr.length() == 0) System.out.println("Error." + s);
        } while (inputStr.length() == 0);
        return inputStr;
    }


  /*  public static char validaChar(char c) {
        char inputStr =  " ";
        System.out.print(c);

        do {
            inputStr = sc.nextLine();
            if (inputStr.length() == 0) System.out.println("Error." + c);
        } while (inputStr.length() == 0);

        return inputStr;
    }*/



    public static double validaDouble(String s) {
        System.out.print(s);
        while(!sc.hasNextDouble()) {
            System.out.println("Por favor, introduce un número entero");
            sc.nextLine();
        }
        return sc.nextDouble();
    }
}
