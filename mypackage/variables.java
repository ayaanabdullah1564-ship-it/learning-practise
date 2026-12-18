// package mypackage;

// import java.util.*;

// public class variables {
//   public static void main(String[] args) {
//     //Input
//     Scanner sc = new Scanner(System.in);
//     String name = sc.nextLine();
//     //nextInt() age ya something user se krane ke liye
//     //nextfloat() koi bhi float(25.52) user se lene ke liye
//     System.out.println(name);
//   }
// }

// package mypackage;

// import java.util.*;

// public class variables {
//   public static void main(String[] args) {
//     //Input
//     Scanner sc = new Scanner(System.in);
//       int a = sc.nextInt();
//       int b = sc.nextInt();
//       int sum = a + b;
//       //  Str sum = sc.nextLine();
//       //  String sum = sc.nextLine();
//     //nextInt() age ya something user se krane ke liye
//     //nextfloat() koi bhi float(25.52) user se lene ke liye
//     System.out.println(sum);
//   }
// }


package mypackage;

import java.util.*;

public class variables {

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter Radius");
    double r = sc.nextDouble();
    double area = Math.PI * r * r;
        System.out.println("area = " + area);

  }
}

