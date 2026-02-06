package com.lpu.testt;
import java.util.Scanner;
public class StringManipulation {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        String str = sc.nextLine();

        String result = " ";

        for(int i = 0;i<n;i++){
            result += str;
        }

        result = result.toUpperCase();
        System.out.println(result);
        System.out.println("Length: "+result.length());


    }
}
