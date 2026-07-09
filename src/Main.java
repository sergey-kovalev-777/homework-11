import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        System.out.println("\nHomework 11");

        // --- Задача 1 ---
        System.out.println("\nЗадача 1");
        checkLeapYear(2021);
        checkLeapYear(2000);
        checkLeapYear(1900);
        checkLeapYear(2024);

        // --- Задача 2 ---
        System.out.println("\nЗадача 2");
        suggestAppVersion(0, 2014);
        suggestAppVersion(1, 2016);
        suggestAppVersion(0, 2015);
        suggestAppVersion(1, 2010);

        // --- Задача 3 ---
        System.out.println("\nЗадача 3");
        int deliveryDistance = 95;
        int days = calculateDeliveryDays(deliveryDistance);
        System.out.println("Потребуется дней: " + days);
    }

    public static void checkLeapYear(int year) {
        boolean isLeap;

        if (year % 400 == 0) {
            isLeap = true;
        } else if (year % 100 == 0) {
            isLeap = false;
        } else if (year % 4 == 0) {
            isLeap = true;
        } else {
            isLeap = false;
        }

        if (isLeap) {
            System.out.println(year + " год — високосный год");
        } else {
            System.out.println(year + " год — невисокосный год");
        }
    }

    public static void suggestAppVersion(int osType, int clientDeviceYear) {
        int currentYear = LocalDate.now().getYear();

        if (clientDeviceYear < currentYear) {
            switch (osType) {
                case 0:
                    System.out.println("Установите облегченную версию приложения для iOS по ссылке");
                    break;
                case 1:
                    System.out.println("Установите облегченную версию приложения для Android по ссылке");
                    break;
                default:
                    System.out.println("Неизвестный тип операционной системы");
            }
        } else {
            switch (osType) {
                case 0:
                    System.out.println("Установите приложение для iOS по ссылке");
                    break;
                case 1:
                    System.out.println("Установите приложение для Android по ссылке");
                    break;
                default:
                    System.out.println("Неизвестный тип операционной системы");
            }
        }
    }

    public static int calculateDeliveryDays(int distance) {
        if (distance <= 0) {
            return 0;
        }
        if (distance > 100) {
            return -1;
        }

        int days = 1;

        if (distance > 20) {
            days += 1;
        }
        if (distance > 60) {
            days += 1;
        }

        return days;
    }
}