package shurmanov.main;


import shurmanov.box.Box;
import shurmanov.storage.Storage;
import shurmanov.point.BoxUtil;
import shurmanov.func.func;
import shurmanov.func.ListFilter;
import shurmanov.func.Socr;
import shurmanov.func.Collection;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("=== Меню ===");
            System.out.println("1 — Задание 1 (Обобщенная коробка)");
            System.out.println("2 — Задание 2 (Без null)");
            System.out.println("3 — Задание 3 (Начало отсчета)");
            System.out.println("4 — Задание 4 ( 1.Функция)");
            System.out.println("5 — Задание 5 (2.Фильтр)");
            System.out.println("6 — Задание 6 (3.Сокращение)");
            System.out.println("7 — Задание 7 (3.Коллекционирование)");

            System.out.println("0 — Выход");
            System.out.print("Выберите пункт: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> Box.test();
                case 2 -> Storage.test();
                case 3 -> BoxUtil.test();
                case 4 -> func.test();
                case 5 -> ListFilter.test();
                case 6 -> Socr.test();
                case 7 -> Collection.test();
                case 0 -> System.out.println("Выход...");
                default -> System.out.println("Неверный ввод!");
            }
        } while (choice != 0);
    }
}