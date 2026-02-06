package oantutiiii;

import java.util.Random;
import java.util.Scanner;

public class abc {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random rd = new Random();

        String ban, may;
        String[] luaChon = {"keo", "bua", "bao"};

        for (int i = 0; i < 10000; i++) {

            
            System.out.print("\nBan ra gi? (keo / bua / bao): ");
            ban = sc.nextLine().toLowerCase();

            //an0bject = equals()
            while (!ban.equals("keo") && !ban.equals("bua") && !ban.equals("bao")) {
                System.out.print("Nhap sai! Nhap lai (keo / bua / bao): ");
                ban = sc.nextLine().toLowerCase();
            }

            System.out.println("Ban ra: " + ban);

            
            may = luaChon[rd.nextInt(3)]; // bound gioi han tren
            System.out.println("May ra: " + may);

            
            if (ban.equals(may)) {
                System.out.println("HOA!");
            } 
            else if (
                (ban.equals("keo") && may.equals("bao")) ||
                (ban.equals("bua") && may.equals("keo")) ||
                (ban.equals("bao") && may.equals("bua"))
            ) {
                System.out.println("Ban THANG!");
            } 
            else {
                System.out.println("May THANG!");
            }
        }

        sc.close();
    }
}
