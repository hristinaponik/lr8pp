package org.example;

import commands.*;
import models.*;
import services.TourService;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class lr5pp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        TourService tourService = new TourService();


        tourService.addTour(new Tour("Париж", 1200, "Екскурсійний тур до Парижа"));
        tourService.addTour(new Tour("Рим", 1000, "Тур до Риму з гідом"));
        tourService.addTour(new Tour("Лондон", 1500, "Лондон класичний"));
        tourService.addTour(new Tour("Київ", 500, "Оглядова екскурсія по Києву"));
        tourService.addTour(new Tour("Львів", 450, "Тур по історичному центру Львова"));
        tourService.addTour(new Tour("Одеса", 600, "Відпочинок на морі та екскурсії"));
        tourService.addTour(new Tour("Карпати", 550, "Гірський тур та активний відпочинок"));
        tourService.addTour(new Tour("Чернівці", 400, "Культурно-історичний тур по Чернівцях"));
        tourService.addTour(new Tour("Харків", 480, "Тур по музеях та пам’ятках Харкова"));


        tourService.addCustomer(new Customer("Дмитро Попович", "dmitripopovich@gmail.com"));
        tourService.addCustomer(new Customer("Христина Поник", "hristinaponik@gmail.com"));
        tourService.addCustomer(new Customer("Ігор Рожанський", "igorrozanskij@gmail.com"));
        tourService.addCustomer(new Customer("Марія Поник", "mariaponyk@gmail.com"));

        Map<Integer, Command> commands = new HashMap<>();
        commands.put(1, new AddTourCommand(tourService));
        commands.put(2, new ViewToursCommand(tourService));
        commands.put(3, new SortToursCommand(tourService));
        commands.put(4, new FilterToursCommand(tourService));
        commands.put(5, new AddBookingCommand(tourService));
        commands.put(6, new ExitCommand());

        while (true) {
            System.out.println("\n=== СИСТЕМА ТУРИСТИЧНИХ ПУТІВОК ===");
            System.out.println("1. Додати тур");
            System.out.println("2. Переглянути список турів");
            System.out.println("3. Сортувати тури за ціною");
            System.out.println("4. Фільтрувати тури за ціною");
            System.out.println("5. Додати бронювання");
            System.out.println("6. Вихід з програми");
            System.out.print("Оберіть пункт меню: ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Помилка: введіть число від 1 до 6.");
                continue;
            }

            Command command = commands.get(choice);
            if (command != null) {
                command.execute();
            } else {
                System.out.println("Помилка: обрано неправильний пункт меню.");
            }
        }
    }
}
