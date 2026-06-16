package Day2;

import java.util.Scanner;

public class Results{
    public static void main(String args[]){
        int sum=0;
        float avg=0;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Marks: ");
        int s1=sc.nextInt();
        int s2=sc.nextInt();
        int s3=sc.nextInt();
        int s4=sc.nextInt();
        int s5=sc.nextInt();
        int s6=sc.nextInt();
        sc.close();

        if(s1<35||s2<35||s3<35||s4<35||s5<35||s6<35){
            System.out.println("Fail");
            return;
        }
        
            sum=s1+s2+s3+s4+s5+s6;
            avg=sum/6;
            System.out.println("Total Marks: "+sum);
            System.out.println("Average Marks: "+avg);

            if(avg>=75&&avg<=100){
                System.out.println("Distinction");
            }
            else if(avg<75&&avg>=60){
                System.out.println("First Class");
            }
            else if(avg<60&&avg>=50){
                System.out.println("Second Class");
            }
            
            else if(avg<50 && avg>35){
                System.out.println("First Class");
            }
            else{
                System.out.println("Pail");
            }
        }
    }