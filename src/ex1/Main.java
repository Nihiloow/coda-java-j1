package ex1;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Give me");
        int money = scanner.nextInt();

        List<Integer> billList = new ArrayList<>();

        if (money % 2 == 1 && money <= 4 || money < 0) {
            System.out.println("ERROR");
            return;
        }

        while (money > 0) {
            if (money % 2 == 1 && money >= 5) {
                money -= 5;
                billList.add(5);
            }
            else {
                if (money >= 10) {
                    money -= 10;
                    billList.add(10);
                }
                else {
                    money -= 2;
                    billList.add(2);
                }
            }
        }

        System.out.println(billList);
    }
}