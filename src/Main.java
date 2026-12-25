public class Main {
    public static void main(String[] args) {

        IO.println("Задача 1");

        int wholeInt = 1674000;
        IO.println("Значение переменной wholeInt с типом int равно"+wholeInt);
        byte wholeByte = 88;
        IO.println("Значение переменной wholeByte с типом byte равно"+wholeByte);
        short wholeShort = 32767;
        IO.println("Значение переменной wholeShort с типом short равно"+wholeShort);
        long wholeLong = 65535;
        IO.println("Значение переменной wholeLong с типом long равно"+wholeLong);
        float fractionalFloat = 3.14f;
        IO.println("Значение переменной fractionalFloat с типом float равно"+fractionalFloat);
        double fractionalDouble = 3.14;
        IO.println("Значение переменной fractionalDouble с типом double равно"+fractionalDouble);

        IO.println("Задача 2");

        float a = 27.12F;
        IO.println(a);
        long b = 987678965549L;
        IO.println(b);
        float c = 2.786F;
        IO.println(c);
        short d = 569;
        IO.println(d);
        short e = -159;
        IO.println(e);
        short f = 27897;
        IO.println(f);
        byte g = 67;
        IO.println(g);

        IO.println("Задача 3");

        short lyudmilaPavlovnaStudents = 23;
        IO.println(lyudmilaPavlovnaStudents);
        short annaSergeevnaStudents = 27;
        IO.println(annaSergeevnaStudents);
        short ekaterinaAndreevnaStudents = 30;
        IO.println(ekaterinaAndreevnaStudents);
        short sheets = 480;
        IO.println(sheets);
        short totalStudents = (short) (lyudmilaPavlovnaStudents+annaSergeevnaStudents+ekaterinaAndreevnaStudents);
        IO.println(totalStudents);
        short sheetsPerPerson = (short) (sheets/totalStudents);
        IO.println("На каждого ученика рассчитано"+ sheetsPerPerson +"листов бумаги");

        IO.println("Задача 4");

        int bottlesInTwoMinutes = 16;
        int minutes = 2;
        int bottlesPerMinute = bottlesInTwoMinutes / minutes;
        IO.println("За 1 минут машина произвела " + bottlesPerMinute + " штук бутылок");
        int minutes20 = 20;
        int bottlesIn20Minutes = bottlesPerMinute * minutes20;
        IO.println("За " + minutes20 + " минут машина произвела " + bottlesIn20Minutes + " штук бутылок");
        int minutesInDay = 24 * 60;
        int bottlesInDay = bottlesPerMinute * minutesInDay;
        IO.println("За сутки машина произвела " + bottlesInDay + " штук бутылок");
        int days = 3;
        int bottlesIn3Days = bottlesInDay * days;
        IO.println("За " + days + " дня машина произвела " + bottlesIn3Days + " штук бутылок");
        int daysInMonth = 30;
        int bottlesInMonth = bottlesInDay * daysInMonth;
        IO.println("За 1 месяц машина произвела " + bottlesInMonth + " штук бутылок");

        IO.println("Задача 5");

        int totalCans = 120;
        int whitePerClass = 2;
        int brownPerClass = 4;
        int totalPerClass = whitePerClass + brownPerClass;
        int totalClasses = totalCans / totalPerClass;
        int totalWhite = totalClasses * whitePerClass;
        int totalBrown = totalClasses * brownPerClass;

        IO.println("В школе, где " + totalClasses + " классов, нужно " + totalWhite +
                " банок белой краски и " + totalBrown + " банок коричневой краски");


        IO.println("Задача 6");

        int bananasWeight = 5 * 80;
        int milkWeight = (200 / 100) * 105;
        int iceCreamWeight = 2 * 100;
        int eggsWeight = 4 * 70;
        int totalWeightGrams = bananasWeight + milkWeight + iceCreamWeight + eggsWeight;
        double totalWeightKg = totalWeightGrams / 1000.0;
        IO.println("Вес спортзавтрака в граммах: " + totalWeightGrams + " г");
        IO.println("Вес спортзавтрака в килограммах: " + totalWeightKg + " кг");

        IO.println("Задача 7");

        int targetWeightKg = 7;
        int targetWeightGrams = targetWeightKg * 1000;
        int minLossPerDay = 250;
        int maxLossPerDay = 500;
        int daysIfMinLoss = targetWeightGrams / minLossPerDay;
        int daysIfMaxLoss = targetWeightGrams / maxLossPerDay;
        int averageDays = (daysIfMinLoss + daysIfMaxLoss) / 2;
        IO.println("Если худеть на 250 г в день, потребуется: " + daysIfMinLoss + " дней");
        IO.println("Если худеть на 500 г в день, потребуется: " + daysIfMaxLoss + " дней");
        IO.println("В среднем может потребоваться: " + averageDays + " дней");

        IO.println("Задача 8");

        double mashaSalary = 67760;
        double denisSalary = 83690;
        double kristinaSalary = 76230;
        double raiseMultiplier = 1.1; // +10%
        int monthsInYear = 12;
        double mashaNewSalary = mashaSalary * raiseMultiplier;
        double denisNewSalary = denisSalary * raiseMultiplier;
        double kristinaNewSalary = kristinaSalary * raiseMultiplier;
        double mashaAnnualDiff = (mashaNewSalary - mashaSalary) * monthsInYear;
        double denisAnnualDiff = (denisNewSalary - denisSalary) * monthsInYear;
        double kristinaAnnualDiff = (kristinaNewSalary - kristinaSalary) * monthsInYear;
        IO.println("Маша теперь получает " + mashaNewSalary +
                " рублей. Годовой доход вырос на " + mashaAnnualDiff + " рублей");
        IO.println("Денис теперь получает " + denisNewSalary + " рублей." +
                " Годовой доход вырос на " + denisAnnualDiff + " рублей");
        IO.println("Кристина теперь получает " + kristinaNewSalary + " рублей." +
                " Годовой доход вырос на " + kristinaAnnualDiff + " рублей");



    }
}
