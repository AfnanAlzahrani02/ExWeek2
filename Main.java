import java.util.Scanner;
/*
//Q1
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Input the first number: ");
        double a = input.nextDouble();

        System.out.print("Input the second number: ");
        double b = input.nextDouble();

        System.out.print("Input the third number: ");
        double c = input.nextDouble();
        findSmallest(a, b, c);
    }
    public static void findSmallest(double n1, double n2, double n3) {
        double smallest = n1;

        if (n2 < smallest) {
            smallest = n2;
        }

        if (n3 < smallest) {
            smallest = n3;
        }

        System.out.println("The smallest value is" + smallest);
    }

*/
//Q2
/*
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("enter number ");
        int num = input.nextInt();

        checknumer(num);
    }
       public static void checknumer(int num){
    if (num >0){
        System.out.print("the number is positve ");
       } else if (num <0) {
        System.out.print("the number is negative ");
    } else{
        System.out.print("the number is zero ");
    }
    }
}

 */
//Q3
/*
public class Main {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Input password ");
        String s = input.nextLine();

        if (isValid(s)) {
            System.out.println("Password is valid: " + s);
        } else {
            System.out.println("Invalid Password");
        }
    }

    public static boolean isValid(String s) {
        if (s.length() < 8) return false;

        int charCount = 0;
        int numCount = 0;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (ch >= '0' && ch <= '9') {
                numCount++;
            }else if ((ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z')) {
                charCount++;
            } else {
                return false;
            }
        }

        return numCount >= 2;
    }
}


 */