package Amount;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int totalAmount = 0;
        int totalPoint = 0;

        while (true) {

            System.out.println("주문 수량을 입력하세요!");
            int num = sc.nextInt();

            if (num < 0) {
                System.out.println("잘못된 입력입니다.");
                continue;
            }

            if (num == 0) {
                System.out.println("totalAmount = " + totalAmount);
                System.out.println("totalPoint = " + totalPoint);
                break;
            }

            int payment = num * 4000;
            totalAmount += payment;

            int point = payment * 5 / 100;
            totalPoint += point;

            System.out.println("이번 결제 금액: " + payment);
            System.out.println("이번 적립 포인트: " + point);
            System.out.println("totalAmount = " + totalAmount);
            System.out.println("totalPoint = " + totalPoint);
        }

        sc.close();
    }
}
