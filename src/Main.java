public class Main {
    public static void main(String[] args) {
        //task 1
        int firstFriday = 1;
        for (int i = 1; i <= 31; i++) {
            int diff = i - firstFriday;
            if (diff % 7 == 0) {
                System.out.println("Сегодня пятница, " + i + "-е число. Необходимо подготовить отчёт");
            }
        }
        //task 2.1
        int distance = 0;
        int marathon = 42195;
        do {
            distance += 500;
            System.out.println("Держитесь! Осталось " + (marathon - distance) + " метров");
        }
        while (distance <= marathon);
        //task 2.2
        int distance2 = 0;
        for (; distance2 <= marathon; distance2 += 500) {
            System.out.println("Держитесь! Осталось " + (marathon - distance2) + " метров");
        }
        //task 3.1
        int amount = 1010;
        int days = 1;
        while (amount >= 0) {
            if (days % 5 == 0) {
                days++;
                continue;
            }
            if (amount - 100 < 0) {
                break;
            }
            days++;
            amount -= 100;
        }
        System.out.println("Вы можете оставить автомобиль на парковке на " + days + " дней.");
        //task 3.2
        int amount2 = 1010;
        int days2 = 1;
        for (; amount2 >= 0; days2 += 1) {
            if (days2 % 5 == 0) {
                continue;
            }
            if (amount2 - 100 < 0) {
                break;
            }
            amount2 -= 100;
        }
        System.out.println("Вы можете оставить автомобиль на парковке на " + days2 + " дней.");
        //task 4
        int month = 0;
        double total = 0;
        while (true) {
            month++;
            total += 15000;
            if (month % 6 == 0) {
                total *= 1.07;
            }
            System.out.println("Месяц " + month + ". Текущая сумма: " + total + " рублей.");
            if (total >= 12_000_000) {
                break;
            }
        }
        //task 5
        int charge = 20;
        int minute = 0;
        int overheats = 0;
        while (charge < 100 && overheats <= 3) {
            if (minute % 10 == 0) {
                overheats++;
                System.out.println("Зарядка прекращена. Текущий процент: " + charge);
                minute += 2;
                continue;
            } else {
                minute++;
                charge += 2;
            }
        }
        System.out.println("Время зарядки составило " + minute + " минут");
    }
}