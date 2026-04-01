package org.example;
import service.PrimeService;
import java.util.Scanner;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PrimeService service = new PrimeService();

        try {
            System.out.print("Nhập một số nguyên: ");
            int number = Integer.parseInt(sc.nextLine());

            // Validate
            service.validate(number);

            // Kiểm tra số nguyên tố
            if (service.isPrime(number)) {
                System.out.println(number + " là số nguyên tố.");
            } else {
                System.out.println(number + " không phải là số nguyên tố.");
            }

        } catch (NumberFormatException e) {
            System.out.println("Lỗi: Nhập không phải số nguyên!");
        } catch (Exception e) {
            System.out.println("Lỗi: " + e.getMessage());
        }

        sc.close();
    }
}