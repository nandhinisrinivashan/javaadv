/*
public class Main {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
    }
}


import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a,b,addition;
        a=sc.nextInt();
        b=sc.nextInt();
        addition= a + b ;
        System.out.print("Enter number: " + addition);
}
}

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a,b,c;
        System.out.println("Enter value of a: ");
        a=sc.nextInt();
        System.out.println("Enter value of b: ");
        b=sc.nextInt();
        c=a;
        a=b;
        b=c;
        System.out.println("a:" +a );
        System.out.println("b:" +b);
}
}

public class Main {
    public static void main(String[] args) {
        int a=58,b=60;
        a = a + b ;
        b = a - b;
        a = a - b;
        System.out.println("a:"+a);
        System.out.println("b:"+b);
}
}

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        int celsius,fahrenheit;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter temperature in Celsius");
        celsius=sc.nextInt();
        fahrenheit=(celsius * 9/5) + 32;
        System.out.println("Fahrenheit:"+fahrenheit);
}
}

public class Main {
    public static void main(String[] args) {
        int n1 = 80;
        int n2 = 83;
        char a;
        char b;
        a = (char) n1;
        b = (char) n2;
        System.out.println("a = " + a);
        System.out.println("b = " + b);
        System.out.println("a + b = " + (a + b));
    }
}

public class Main {
    public static void main(String[] args){
        int a=5,b=10,c=15;
        if(a>b && a>c)
            System.out.println("a is greater");
        else if(b>c)
            System.out.println("b is greater");
        else
            System.out.println("c is greater");
}
}


public class Main {
    public static void main(String[] args) {
        int num = 10;
        if (num > 20) {
            System.out.println("yes");
        } else {
            System.out.println("no");
        }
    }
}

public class Main{
    public static void main(String[] args){
        int a=5,b=10,c=15;
        if(a>b && a>c)
            System.out.println("a is greater");
        else if(b>c)
            System.out.println("b is greater");
        else
            System.out.println("c is greater");
}
}

public class Main {
    public static void main(String[] args){
        int a=10,b=15,c=25;
        if(a<=b && a<=c)
            System.out.println("a is smaller");
        else if(b<=a && b<=c)
            System.out.println("b is smaller");
        else
            System.out.println("c is smaller");
}
}

public classMain {
    public static void main(String[] args) {
        char value='e';
        if(value=='a' || value=='e' || value=='i' || value=='o'|| value =='u' && value=='A' || value=='E' || value=='I' || value=='O'|| value =='U')
            System.out.println("value is vowel");
        else
            System.out.println("value is not vowel");
}
}
public class Main {
    public static void main(String[] args) {
        int num = 25;
        if (num % 4 == 0 && num % 5 == 0)
            System.out.println("num is divisible by 4 and 5");
        else
            System.out.println("num is not divisible by 4 and 5");
}
}

public class Main {
    public static void main(String[] args) {
        char value='e';
        if(value=='a' || value=='e' || value=='i' || value=='o'|| value =='u' && value=='A' || value=='E' || value=='I' || value=='O'|| value =='U')
            System.out.println("value is vowel");
        else
            System.out.println("value is not vowel");
}
}

import java.util.Scanner;
public class Main {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the character");
        char value = sc.next().toLowerCase().charAt(0);
        if (value >= 'a' && value <= 'e') {
            if (value == 'a' || value == 'e' || value == 'i' || value == 'o' || value == 'u' )
                System.out.println("value is vowel");
            else
                System.out.println("value is not consonent");
        }
        else
            System.out.println("not vowel or consonent");
}
}



import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int num ;
        Scanner sc = new Scanner(System.in);
        num = sc.nextInt();
        if (num > 0) {
            System.out.println(num + " is a positive number.");
        } else {
            System.out.println("The number is negative.");

        }
    }
}

public class Main {
    public static void main(String[] args) {
        int num = 10;
        if (num > 0) {
            System.out.println(num + " is a positive number.");
        } else if (num < 0) {
            System.out.println(num + " is a negative number.");
        } else {
            System.out.println("The number is zero.");
}
}
}



import java.util.Scanner;

public class Main{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a number");
        int a=sc.nextInt();
        System.out.println("enter a number");
        int b=sc.nextInt();
        System.out.println("enter a number");
        int c=sc.nextInt();
        if(a>b){
            if(a>c)
                System.out.println("a is greater");
            else
                System.out.println("b is greater");
        }
        else{
            if(b>c)
                System.out.println("b is greater");
            else
                System.out.println("c is greater");
        }
    }
}
*/

//public class Main {
//    public static void main(String[] args) {
//
//        int choice = 1;
//        switch (choice) {
//            case 1:
//                System.out.println("Addition ");
//                break;
//            case 2:
//                System.out.println("Subtraction ");
//                break;
//            case 3:
//                System.out.println("Multiplication ");
//                break;
//            default:
//                System.out.println("Divide by zero ");
//                break;
//        }
//    }
//}
import java.util.Scanner;

//public class Main {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.print("Enter first number: ");
//        int num1 = sc.nextInt();
//        System.out.print("Enter second number: ");
//        int num2 = sc.nextInt();
//        System.out.print("Enter operator:");
//        char op = sc.next().charAt(0);
//
//        int result = 0;
//
//        switch(op) {
//            case '+': result = num1 + num2; break;
//            case '-': result = num1 - num2; break;
//            case '*': result = num1 * num2; break;
//            case '/': result = num2 != 0 ? num1/num2 : 0; break;
//            default: System.out.println("Invalid operator!"); return;
//        }
//
//        System.out.println(num1 + " " + op + " " + num2 + " = " + result);
//    }
//}
//public class Main {
//    enum Day {
//        MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY, SUNDAY
//    }
//
//    public static void main(String[] args) {
//        Day today = Day.MONDAY;
//
//        switch (today) {
//            case MONDAY:
//                System.out.println("MONDAY");
//                break;
//            case TUESDAY:
//                System.out.println("TUESDAY");
//                break;
//            case WEDNESDAY:
//                System.out.println("WEDNESDAY");
//                break;
//            case THURSDAY:
//                System.out.println("THURSDAY");
//                break;
//            case FRIDAY:
//                System.out.println("FRIDAY");
//                break;
//            case SATURDAY:
//                System.out.println("SATURDAY");
//                break;
//            case SUNDAY:
//                System.out.println("SUNDAY");
//                break;
//            default:
//                System.out.println("Not a day of the week...");
//        }
//    }
//}
//public class Main{
//    public static void main(String args[])
//    {
//        int day=1;
//        switch(day)
//        {
//                 case 1:
//                 System.out.println("Monday");
//                 break;
//                 case 2:
//                 System.out.println("Tuesday");
//                 break;
//                 case 3:
//                 System.out.println("Wednesday");
//                 break;
//                 case 4: System.out.println("Thursday");
//                 break;
//                 case 5: System.out.println("Friday");
//                 break;
//                case 6: System.out.println("Saturday");
//                break;
//                case 7: System.out.println("Sunday");
//                break;
//                default: System.out.println("Not a day of the week...");
//        }
//    }
//}


//
//public class Main {
//    public static void main(String[] args) {
//        char c = 'E';
//        c = Character.toLowerCase(c);
//
//        switch (c) {
//            case 'a':
//            case 'e':
//            case 'i':
//            case 'o':
//            case 'u':
//                System.out.println(c + " is a vowel");
//                break;
//            default:
//                System.out.println(c + " is not a vowel");
//        }
//    }
//}
//public class Main {
//    public static void main(String[] args) {
//        String role = "admin";
//
//        switch (role) {
//            case "admin":
//                System.out.println("Welcome Administrator");
//                break;
//            case "user":
//                System.out.println("Welcome User");
//                break;
//            case "editor":
//                System.out.println("Welcome Editor");
//                break;
//            case "content writer":
//                System.out.println("Welcome Content Writer");
//                break;
//            default:
//                System.out.println("Invalid role");
//        }
//    }
//}
//looping
import java.util.Scanner;

//public class Main {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.print("Enter a number: ");
//        int n = sc.nextInt(); // added parentheses
//        int fact = 1; // use long for larger factorials
//
//        for (int i = n; i >= 1; i--) {
//            fact = fact * i;
//        }
//
//        System.out.println("Factorial of " + n + " is: " + fact);
//    }
//}

//        int num = 5;
//        for (int i = 1; i <= 10; i++) {
//            System.out.println(num + " x " + i + " = " + (num * i));
//
//        }
//    }
//}


import java.util.Scanner;

//public class Main {
//    public static void main(String[] args) {
////        int s = 2;
////        int e = 5;
////
////        for (int i = s; i <= e; i++) {
////            for (int j = 1; j <= 10; j++) {
////                System.out.println(i + " x " + j + " = " + (i * j));
////            }
////            System.out.println();
////        }
////    }
////}
//
////        Scanner sc = new Scanner(System.in);
////        System.out.print("Enter a number: ");
////        int num = sc.nextInt();
////
////        long fact = 1;
////
////        for(int i = 1; i <= num; i++) {
////            fact *= i;
////        }
////
////        System.out.println("Factorial of " + num + " is: " + fact);
////    }
////}
//
//        for (int i = 1; i <= 4; i++) {
//            for (int j = 1; j <= 4; j++) {
//                System.out.print("*");
//            }
//            System.out.println();
//
//        }
//
//        for (int i = 1; i <= 5; i++) {
//            for (int j = 1; j <= i; j++) {
//                System.out.print("*");
//            }
//            System.out.println();
//
//        }
//    }
//}
//public class Main {
//    public static void main(String[] args) {
//        int rows = 5;
//
//        for (int i = rows; i >= 1; i--)
//        {
//            for (int j = 1; j <= i; j++)
//            {
//                System.out.print("* ");
//            }
//            System.out.println();
//        }
//
//    }
//}


//        class Main {
//            public static void main(String[] args) {
//                Scanner sc = new Scanner(System.in);
//                System.out.print("Enter number of rows: ");
//                int rows = sc.nextInt();
//
//                for (int i = 1; i <= rows; i++) {
//                    for (int j = 1; j <= i; j++) {
//                        System.out.print(j);
//                    }
//                    System.out.println();
//                }
//
//                for (int i = 1; i <= rows; i++) {
//                    for (int j = 1; j <= i; j++) {
//                        System.out.print(i);
//                    }
//                    System.out.println();
//                }
//
//                sc.close();
//            }
//        }
//    }
//public class Main {
//    public static void main(String[] args) {
//        int summ = 0;
//        int counter = 0;
//        while (counter <= 10) {
//            summ += counter;
//            counter++;
//        }
//        System.out.println(summ);
//    }
//}
public class Main {
    public static void main(String[] args) {
        int num = 0;

        while (num <= 10) {
            System.out.print(num + " ");
            num += 2;
        }
    }
}



