package Day2;

import java.util.Scanner;

public class LargestOfThreeNumbers {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c=sc.nextInt();
        int lar=a;
        if(b>lar)
            lar=b;

        if(c>lar)
            lar=c;

        System.out.println("Largest: "+lar);
        sc.close();
    }
}
