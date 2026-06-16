package Day2;

import java.util.Scanner;

public class LargestNumb {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int o=sc.nextInt();

        if(n>o){
            System.out.println("Largest: "+n);
        }
        else if(o>n){
            System.out.println("Largest: "+o);
        }
        else{
            System.out.println("Both are equal");
        }
        sc.close();
    }
}
