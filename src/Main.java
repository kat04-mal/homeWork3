//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //Задача 1
        //Инициализация переменных
        int i = 50000;
        byte b = 126;
        short s = 25000;
        long l = 1000L;
        float f = 0.777777F;
        double d = 32.99999999999;

        //Вывод
        System.out.println("\nЗадача 1");
        System.out.println("Значение переменной i с типом int равно " + i);
        System.out.println("Значение переменной b с типом byte равно " + b);
        System.out.println("Значение переменной s с типом short равно " + s);
        System.out.println("Значение переменной l с типом long равно " + l);
        System.out.println("Значение переменной f с типом float равно " + f);
        System.out.println("Значение переменной d с типом double равно " + d);

        //Задача 2
        //Инициализация переменных
        double one = 27.12;
        long two = 987678965549L;
        double three = 2.786;
        short four = 569;
        short five = -159;
        short six = 27897;
        byte seven = 67;

        //Вывод
        System.out.println("\nЗадача 2");
        System.out.println("Значение переменной one с типом double равно " + one);
        System.out.println("Значение переменной two с типом long равно " + two);
        System.out.println("Значение переменной three с типом double равно " + three);
        System.out.println("Значение переменной four с типом short равно " + four);
        System.out.println("Значение переменной five с типом short равно " + five);
        System.out.println("Значение переменной six с типом short равно " + six);
        System.out.println("Значение переменной seven с типом byte равно " + seven);

        //Задача 3
        //Инициализация переменных
        byte studentLP = 23;
        byte studentAS = 27;
        byte studentEA = 30;
        short paper = 480;

        //Расчеты
        int allStudent = studentLP + studentAS + studentEA;
        int paperForStudent = paper / allStudent;

        //Вывод
        System.out.println("\nЗадача 3");
        System.out.println("На каждого ученика рассчитано " + paperForStudent + " листов бумаги");

        //Задача 4
        //Инициализация переменных
        byte oneMinute = 1;
        int oneHour = 60 * oneMinute;
        int oneDay = 24 * oneHour;
        int threeDay = 3 * oneDay;
        int oneMonth = 30 * oneDay;
        byte bottleForTwoMinutes = 16;

        //Расчеты
        int bottleForOneMinute = bottleForTwoMinutes / 2;
        int bottleForTwentyMinutes = 20 * bottleForOneMinute;
        int bottleForOneDay = oneDay * bottleForOneMinute;
        int bottleForThreeDay = threeDay * bottleForOneMinute;
        int bottleForOneMonth = oneMonth * bottleForOneMinute;

        //Вывод
        System.out.println("\nЗадача 4");
        System.out.println("За 20 минут машина произвела " + bottleForTwentyMinutes + " штук");
        System.out.println("За 1 день машина произвела " + bottleForOneDay + " штук");
        System.out.println("За 3 дня машина произвела " + bottleForThreeDay + " штук");
        System.out.println("За 1 месяц машина произвела " + bottleForOneMonth + " штук");

        //Задача 5
        //Инициализация переменных
        byte totalCansOfPaints = 120;
        byte whitePaintClass = 2;
        byte brownPaintClass = 4;

        //Расчеты
        int paintClass = whitePaintClass + brownPaintClass;
        int numberOfClass = totalCansOfPaints / paintClass;
        int whitePaints = whitePaintClass * numberOfClass;
        int brownPaints = brownPaintClass * numberOfClass;

        //Вывод
        System.out.println("\nЗадача 5");
        System.out.println("В школе, где " + numberOfClass + " классов, нужно " + whitePaints + " банок белой краски и " + brownPaints + " банок коричневой краски" );

        //Задача 6
        //Инициализация переменных
        int weightOfBananas = 5 * 80;
        int weightMilk = 2 * 105;
        int weightIceCream = 2 * 100;
        int weightOfEggs = 4 * 70;

        //Расчеты
        int weightSportBreakfast = weightOfBananas + weightMilk + weightIceCream + weightOfEggs;
        double weightInKilogram = weightSportBreakfast / 1000.0;

        //Вывод
        System.out.println("\nЗадача 6");
        System.out.println("Вес спортивного завтрака " + weightSportBreakfast + " г или " + weightInKilogram + " кг");

        //Задача 7
        //Инициализация переменных
        int weight = 7;
        int loseWeight1 = 250;
        int loseWeight2 = 500;

        //Расчеты
        int dayLoseWeight1 = weight * 1000 /loseWeight1;
        int dayLoseWeight2 = weight * 1000 /loseWeight2;
        int averageDay = (dayLoseWeight1 + dayLoseWeight2) / 2;

        //Вывод
        System.out.println("\nЗадача 7");
        System.out.println("Если спортсмен будет терять каждый день по 250 грамм, тогда на похудение уйдет " + dayLoseWeight1 + " дней, а если по 500 грамм, то " + dayLoseWeight2 + " дней");
        System.out.println("В среднем на похудение может уйти " + averageDay + " день");

        //Задача 8
        //Инициализация переменных
        int salaryMasha = 67760;
        int salaryDenis = 83690;
        int salaryKristina = 76230;
        double percent = 0.10;

        //Расчеты
        int newSalaryMasha = (int) (salaryMasha * (1 + percent));
        int newSalaryDenis = (int) (salaryDenis * (1 + percent));
        int newSalaryKristina = (int) (salaryKristina * (1 + percent));
        int revenueMasha = 12 * newSalaryMasha - 12 * salaryMasha;
        int revenueDenis = 12 * newSalaryDenis - 12 * salaryDenis;
        int revenueKristina = 12 * newSalaryKristina - 12 * salaryKristina;

        //Вывод
        System.out.println("\nЗадача 8");
        System.out.println("Маша теперь получает " + newSalaryMasha + " рублей. Годовой доход вырос на " + revenueMasha + " рублей");
        System.out.println("Денис теперь получает " + newSalaryDenis + " рублей. Годовой доход вырос на " + revenueDenis + " рублей");
        System.out.println("Кристина теперь получает " + newSalaryKristina + " рублей. Годовой доход вырос на " + revenueKristina + " рублей");
    }
}