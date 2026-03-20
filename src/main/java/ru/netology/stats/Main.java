package ru.netology.stats;

public class Main {
    public static void main(String[] args) {
        StatsService service = new StatsService();
        long[] sales = {8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18};

        System.out.println("СТАТИСТИКА ПРОДАЖ ПО МЕСЯЦАМ");
        System.out.println("Данные по продажам: ");

        long totalSales = service.calculateSum(sales);
        System.out.println("1. Сумма всех продаж: " + totalSales + " ед.");

        long averageSales = service.calculateAverage(sales);
        System.out.println("2. Средняя сумма продаж в месяц: " + averageSales + " ед.");

        int maxSalesMonth = service.findMaxSalesMonth(sales);
        System.out.println("3. Месяц с пиком продаж: " + maxSalesMonth +
                " (продажи: " + sales[maxSalesMonth - 1] + " ед.)");

        int minSalesMonth = service.findMinSalesMonth(sales);
        System.out.println("4. Месяц с минимальными продажами: " + minSalesMonth +
                " (продажи: " + sales[minSalesMonth - 1] + " ед.)");

        int monthsBelowAverage = service.countMonthsBelowAverage(sales);
        System.out.println("5. Месяцев с продажами ниже среднего: " + monthsBelowAverage);

        int monthsAboveAverage = service.countMonthsAboveAverage(sales);
        System.out.println("6. Месяцев с продажами выше среднего: " + monthsAboveAverage);
    }
}