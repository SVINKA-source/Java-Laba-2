import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n=== Лабораторная работа №2 (Вариант 2) ===");
            System.out.println("1 — Задание 1.2: Человек");
            System.out.println("2 — Задание 2.2: Человек с именем");
            System.out.println("3 — Задание 3.3: Города (схема с рисунка 2)");
            System.out.println("4 — Задание 4.8: Создание городов разными конструкторами");
            System.out.println("5 — Задание 5.5: Дроби и вычисления");
            System.out.println("6 — Запустить все задания по очереди");
            System.out.println("0 — Выход");

            int choice = readIntInRange(scanner, "Выберите пункт меню: ", 0, 6);
            switch (choice) {
                case 1 -> runTask1_2();
                case 2 -> runTask2_2();
                case 3 -> runTask3_3();
                case 4 -> runTask4_8(scanner);
                case 5 -> runTask5_5(scanner);
                case 6 -> {
                    runTask1_2();
                    runTask2_2();
                    runTask3_3();
                    runTask4_8(scanner);
                    runTask5_5(scanner);
                }
                case 0 -> {
                    running = false;
                    System.out.println("Работа программы завершена.");
                }
            }
        }

        scanner.close();
    }

    private static void runTask1_2() {
        System.out.println("\n--- Задание 1.2. Человек ---");
        Person cleopatra = new Person("Клеопатра", 152);
        Person pushkin = new Person("Пушкин", 167);
        Person vladimir = new Person("Владимир", 189);

        System.out.println(cleopatra);
        System.out.println(pushkin);
        System.out.println(vladimir);
    }

    private static void runTask2_2() {
        System.out.println("\n--- Задание 2.2. Человек с именем ---");
        FullName cleopatraName = new FullName(null, "Клеопатра", null);
        FullName pushkinName = new FullName("Пушкин", "Александр", "Сергеевич");
        FullName mayakovskyName = new FullName("Маяковский", "Владимир", null);

        NamedPerson p1 = new NamedPerson(cleopatraName, 152);
        NamedPerson p2 = new NamedPerson(pushkinName, 167);
        NamedPerson p3 = new NamedPerson(mayakovskyName, 189);

        System.out.println(p1);
        System.out.println(p2);
        System.out.println(p3);
    }

    private static void runTask3_3() {
        System.out.println("\n--- Задание 3.3. Города (схема) ---");
        City a = new City("A");
        City b = new City("B");
        City c = new City("C");
        City d = new City("D");
        City e = new City("E");
        City f = new City("F");

        a.addRoute(b, 5);
        a.addRoute(f, 1);
        a.addRoute(d, 6);

        b.addRoute(a, 5);
        b.addRoute(c, 3);

        c.addRoute(b, 3);
        c.addRoute(d, 4);

        d.addRoute(a, 6);
        d.addRoute(c, 4);
        d.addRoute(e, 2);

        e.addRoute(d, 2);
        e.addRoute(f, 2);

        f.addRoute(a, 1);
        f.addRoute(b, 1);
        f.addRoute(e, 2);

        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
        System.out.println(d);
        System.out.println(e);
        System.out.println(f);
    }

    private static void runTask4_8(Scanner scanner) {
        System.out.println("\n--- Задание 4.8. Создание городов ---");
        City onlyNameCity = new City("Пермь");
        City nextCity = new City("Екатеринбург");
        Route[] routes = { new Route(nextCity, 360) };
        City withRoutesCity = new City("Казань", routes);

        System.out.println("Город только с названием: " + onlyNameCity);
        System.out.println("Город с путями: " + withRoutesCity);

        System.out.println("Создадим свой город с клавиатуры:");
        String customName = readNonEmptyString(scanner, "Введите название города: ");
        int routeCount = readIntInRange(scanner, "Сколько путей добавить (0..5)? ", 0, 5);
        City customCity = new City(customName);
        for (int i = 0; i < routeCount; i++) {
            String destName = readNonEmptyString(scanner, "Куда ведёт путь №" + (i + 1) + ": ");
            int cost = readInt(scanner, "Стоимость пути: ");
            customCity.addRoute(new City(destName), cost);
        }
        System.out.println("Итоговый город: " + customCity);
    }

    private static void runTask5_5(Scanner scanner) {
        System.out.println("\n--- Задание 5.5. Дроби ---");
        Fraction f1 = new Fraction(1, 3);
        Fraction f2 = new Fraction(2, 3);
        Fraction f3 = new Fraction(1, 2);
        Fraction f4 = new Fraction(3, 4);

        System.out.println("Созданные дроби: f1=" + f1 + ", f2=" + f2 + ", f3=" + f3 + ", f4=" + f4);
        System.out.println("<" + f1 + "*" + f2 + "=" + f1.mul(f2) + ">");
        System.out.println("<" + f1 + "+" + f2 + "=" + f1.sum(f2) + ">");
        System.out.println("<" + f4 + "-" + f3 + "=" + f4.minus(f3) + ">");
        System.out.println("<" + f2 + "/" + f3 + "=" + f2.div(f3) + ">");
        System.out.println("<" + f3 + "+2=" + f3.sum(2) + ">");

        Fraction chainResult = f1.sum(f2).div(f3).minus(5);
        System.out.println("f1.sum(f2).div(f3).minus(5) = " + chainResult);

        System.out.println("Проверка операции с вводом пользователя:");
        int numA = readInt(scanner, "Введите числитель первой дроби: ");
        int denA = readNonZeroInt(scanner, "Введите знаменатель первой дроби (не 0): ");
        int numB = readInt(scanner, "Введите числитель второй дроби: ");
        int denB = readNonZeroInt(scanner, "Введите знаменатель второй дроби (не 0): ");

        Fraction userA = new Fraction(numA, denA);
        Fraction userB = new Fraction(numB, denB);
        System.out.println("<" + userA + "+" + userB + "=" + userA.sum(userB) + ">");
        System.out.println("<" + userA + "-" + userB + "=" + userA.minus(userB) + ">");
        System.out.println("<" + userA + "*" + userB + "=" + userA.mul(userB) + ">");
        if (userB.getNumerator() != 0) {
            System.out.println("<" + userA + "/" + userB + "=" + userA.div(userB) + ">");
        } else {
            System.out.println("Деление на вторую дробь пропущено (числитель равен 0).");
        }
    }

    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNextInt()) {
                int value = scanner.nextInt();
                scanner.nextLine();
                return value;
            } else {
                System.out.println("Ошибка ввода! Введите целое число.");
                scanner.nextLine();
            }
        }
    }

    private static int readNonZeroInt(Scanner scanner, String prompt) {
        while (true) {
            int value = readInt(scanner, prompt);
            if (value != 0) {
                return value;
            }
            System.out.println("Значение не должно быть равно нулю. Попробуйте снова.");
        }
    }

    private static int readIntInRange(Scanner scanner, String prompt, int min, int max) {
        while (true) {
            int value = readInt(scanner, prompt);
            if (value >= min && value <= max) {
                return value;
            }
            System.out.println("Введите число от " + min + " до " + max + ".");
        }
    }

    private static String readNonEmptyString(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine();
            if (line != null && !line.trim().isEmpty()) {
                return line.trim();
            }
            System.out.println("Строка не должна быть пустой.");
        }
    }
}