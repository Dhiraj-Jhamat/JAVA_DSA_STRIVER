package Learn_the_baiscs.Things_to_know_in_Java;

import java.util.Scanner;
public class UserInputOutput {

        public static void main(String[] args){
            Scanner sc = new Scanner(System.in);
            int num = sc.nextInt();
            System.out.println("Number is"+num);

//            char ch = sc.next();
//            System.out.println("Character is"+ch);
            //There is no direct way to input character, we can only input string

            String s = sc.next();
            System.out.println("String is: "+ s);

            float f = sc.nextFloat();
            System.out.println("Float is:"+f);

            int[] arr = new int[]{sc.nextInt()};
            System.out.println("Array is: "+ arr[0] );
        }
    }

