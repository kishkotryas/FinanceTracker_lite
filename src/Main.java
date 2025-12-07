import java.util.Scanner;
import java.util.ArrayList;
import java.util.HashMap;

class Transaction {
    String type;     // категория траты
    String item;     // конкретный товар или услуга
    double amount;   // сумма
    String date;     // дата

    Transaction(String type, String item, double amount, String date) {
        this.type = type;
        this.item = item;
        this.amount = amount;
        this.date = date;
    }

    void print() {
        String sign = type.equals("пополнение") ? "+" : "-";
        System.out.println(date + " - " + type + " (" + item + "): " + sign + amount + " руб.");
    }
}

class BankAccount {
    String accountNumber;  // номер счета
    double balance;        // баланс
    String ownerName;      // имя владельца
    ArrayList<Transaction> transactions;  // список транзакций
    HashMap<String, Double> spendingByCategory;  // статистика трат по категориям

    BankAccount(String accountNumber, double balance, String ownerName) {
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.ownerName = ownerName;
        this.transactions = new ArrayList<>();
        this.spendingByCategory = new HashMap<>();

        spendingByCategory.put("супермаркет", 0.0);
        spendingByCategory.put("здоровье", 0.0);
        spendingByCategory.put("пополнение", 0.0);

        if (balance > 0) {
            Transaction t = new Transaction("пополнение", "начальный баланс", balance, "сегодня");
            transactions.add(t);
            spendingByCategory.put("пополнение", spendingByCategory.get("пополнение") + balance);
        }
    }

    void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("✓ Успешно! Пополнено: " + amount + " руб.");
            System.out.println("  Новый баланс: " + balance + " руб.");

            Transaction t = new Transaction("пополнение", "ручное пополнение", amount, "сегодня");
            transactions.add(t);
            spendingByCategory.put("пополнение", spendingByCategory.get("пополнение") + amount);
        } else {
            System.out.println("✗ Ошибка! Сумма должна быть больше 0");
        }
    }

    void buyFood(Scanner scanner) {
        System.out.println("\n=== ВЫБОР ЕДЫ ===");
        System.out.println("1. Овощи и фрукты - 200 руб.");
        System.out.println("2. Молочные продукты - 150 руб.");
        System.out.println("3. Мясо и рыба - 400 руб.");
        System.out.println("4. Бакалея (крупы, макароны) - 100 руб.");
        System.out.println("5. Сладости и напитки - 120 руб.");
        System.out.print("Выберите категорию еды (1-5): ");

        String[] foodItems = {"овощи и фрукты", "молочные продукты", "мясо и рыба",
                "бакалея", "сладости и напитки"};
        double[] foodPrices = {200, 150, 400, 100, 120};

        try {
            int choice = Integer.parseInt(scanner.nextLine());

            if (choice < 1 || choice > 5) {
                System.out.println("✗ Ошибка! Неверный выбор");
                return;
            }

            double amount = foodPrices[choice - 1];
            String foodName = foodItems[choice - 1];

            if (amount > balance) {
                System.out.println("✗ Ошибка! Недостаточно денег");
                System.out.println("  Ваш баланс: " + balance + " руб.");
                return;
            }

            balance -= amount;
            System.out.println("✓ Успешно! Куплено: " + foodName);
            System.out.println("  Потрачено: " + amount + " руб.");
            System.out.println("  Новый баланс: " + balance + " руб.");

            Transaction t = new Transaction("супермаркет", foodName, amount, "сегодня");
            transactions.add(t);

            double currentSpending = spendingByCategory.get("супермаркет");
            spendingByCategory.put("супермаркет", currentSpending + amount);

        } catch (NumberFormatException e) {
            System.out.println("✗ Ошибка! Введите число от 1 до 5");
        }
    }

    void doctorAppointment(Scanner scanner) {
        System.out.println("\n=== ЗАПИСЬ К ВРАЧУ ===");
        System.out.println("1. Терапевт - 500 руб. (консультация)");
        System.out.println("2. Стоматолог - 1000 руб. (осмотр и чистка)");
        System.out.println("3. Офтальмолог - 700 руб. (проверка зрения)");
        System.out.println("4. Кардиолог - 1200 руб. (ЭКГ + консультация)");
        System.out.println("5. Анализы крови - 800 руб. (общий анализ)");
        System.out.print("Выберите врача или услугу (1-5): ");

        String[] doctors = {"терапевт (консультация)", "стоматолог (осмотр и чистка)",
                "офтальмолог (проверка зрения)", "кардиолог (ЭКГ + консультация)",
                "анализы крови (общий анализ)"};
        double[] doctorPrices = {500, 1000, 700, 1200, 800};

        try {
            int choice = Integer.parseInt(scanner.nextLine());

            if (choice < 1 || choice > 5) {
                System.out.println("✗ Ошибка! Неверный выбор");
                return;
            }

            double amount = doctorPrices[choice - 1];
            String doctorName = doctors[choice - 1];

            if (amount > balance) {
                System.out.println("✗ Ошибка! Недостаточно денег");
                System.out.println("  Ваш баланс: " + balance + " руб.");
                return;
            }

            balance -= amount;
            System.out.println("✓ Успешно! Запись к врачу: " + doctorName);
            System.out.println("  Стоимость: " + amount + " руб.");
            System.out.println("  Новый баланс: " + balance + " руб.");

            Transaction t = new Transaction("здоровье", doctorName, amount, "сегодня");
            transactions.add(t);

            double currentSpending = spendingByCategory.get("здоровье");
            spendingByCategory.put("здоровье", currentSpending + amount);

        } catch (NumberFormatException e) {
            System.out.println("✗ Ошибка! Введите число от 1 до 5");
        }
    }
    void showInfo() {
        System.out.println("\n=== ИНФОРМАЦИЯ О СЧЕТЕ ===");
        System.out.println("Владелец: " + ownerName);
        System.out.println("Номер счета: " + accountNumber);
        System.out.println("Баланс: " + balance + " руб.");
        System.out.println("Количество транзакций: " + transactions.size());
    }

    void showTransactions() {
        if (transactions.isEmpty()) {
            System.out.println("\nТранзакций нет");
        } else {
            System.out.println("\n=== ИСТОРИЯ ТРАНЗАКЦИЙ ===");
            for (int i = 0; i < transactions.size(); i++) {
                Transaction t = transactions.get(i);
                System.out.print((i + 1) + ". ");
                t.print();
            }
        }
    }

    void showStatistics() {
        System.out.println("\n=== СТАТИСТИКА ТРАТ ===");

        if (spendingByCategory.isEmpty()) {
            System.out.println("Транзакций для статистики нет");
            return;
        }

        double totalDeposit = spendingByCategory.getOrDefault("пополнение", 0.0);
        double supermarketSpending = spendingByCategory.getOrDefault("супермаркет", 0.0);
        double healthSpending = spendingByCategory.getOrDefault("здоровье", 0.0);
        double totalSpending = supermarketSpending + healthSpending;

        System.out.println("Всего пополнено: " + totalDeposit + " руб.");
        System.out.println("---");
        System.out.println("Потрачено в супермаркетах: " + supermarketSpending + " руб.");
        System.out.println("Потрачено на здоровье: " + healthSpending + " руб.");
        System.out.println("---");
        System.out.println("Общий расход: " + totalSpending + " руб.");

        if (totalSpending > 0) {
            System.out.println("\n=== РАСПРЕДЕЛЕНИЕ РАСХОДОВ ===");
            System.out.println("Супермаркеты: " + (supermarketSpending / totalSpending * 100) + "%");
            System.out.println("Здоровье: " + (healthSpending / totalSpending * 100) + "%");
        }

        System.out.println("\n=== ТРАТЫ ПО КАТЕГОРИЯМ ===");
        for (String category : spendingByCategory.keySet()) {
            double amount = spendingByCategory.get(category);
            if (amount > 0) {
                System.out.println(category + ": " + amount + " руб.");
            }
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<BankAccount> accounts = new ArrayList<>();

        System.out.println("=== БАНКОВСКАЯ СИСТЕМА ===");
        System.out.println("Управление личными финансами\n");

        while (true) {
            System.out.println("\n=== ГЛАВНОЕ МЕНЮ ===");
            System.out.println("1. Создать счет");
            System.out.println("2. Просмотреть все счета");
            System.out.println("3. Пополнить счет");
            System.out.println("4. Купить еду");
            System.out.println("5. Записаться к врачу");
            System.out.println("6. История транзакций");
            System.out.println("7. Статистика трат");
            System.out.println("8. Информация о счете");
            System.out.println("9. Выйти");
            System.out.print("Выберите действие (1-9): ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    createAccount(scanner, accounts);
                    break;

                case "2":
                    viewAllAccounts(accounts);
                    break;

                case "3":
                    depositToAccount(scanner, accounts);
                    break;

                case "4":
                    buyFood(scanner, accounts);
                    break;

                case "5":
                    doctorAppointment(scanner, accounts);
                    break;

                case "6":
                    showTransactions(scanner, accounts);
                    break;

                case "7":
                    showStatistics(scanner, accounts);
                    break;

                case "8":
                    showAccountInfo(scanner, accounts);
                    break;

                case "9":
                    System.out.println("\nДо свидания! Спасибо за использование нашей системы!");
                    scanner.close();
                    return;

                default:
                    System.out.println("✗ Неверный выбор. Попробуйте снова.");
            }
        }
    }

    private static void createAccount(Scanner scanner, ArrayList<BankAccount> accounts) {
        System.out.print("\nВведите номер счета: ");
        String num = scanner.nextLine();

        System.out.print("Введите имя владельца: ");
        String name = scanner.nextLine();

        System.out.print("Введите начальный баланс: ");
        try {
            double balance = Double.parseDouble(scanner.nextLine());

            BankAccount newAccount = new BankAccount(num, balance, name);
            accounts.add(newAccount);
            System.out.println("✓ Счет создан успешно!");
        } catch (NumberFormatException e) {
            System.out.println("✗ Ошибка! Введите корректную сумму");
        }
    }

    private static void viewAllAccounts(ArrayList<BankAccount> accounts) {
        if (accounts.isEmpty()) {
            System.out.println("\nСчетов нет");
        } else {
            System.out.println("\n=== ВСЕ СЧЕТА ===");
            for (int i = 0; i < accounts.size(); i++) {
                BankAccount acc = accounts.get(i);
                System.out.println((i + 1) + ". " + acc.ownerName +
                        " - Счет: " + acc.accountNumber +
                        ", Баланс: " + acc.balance + " руб.");
            }
        }
    }

    private static void depositToAccount(Scanner scanner, ArrayList<BankAccount> accounts) {
        if (accounts.isEmpty()) {
            System.out.println("\nСначала создайте счет!");
            return;
        }

        System.out.print("\nВведите номер счета: ");
        String num = scanner.nextLine();

        BankAccount found = findAccountByNumber(accounts, num);
        if (found == null) {
            System.out.println("✗ Счет не найден");
        } else {
            System.out.print("Введите сумму для пополнения: ");
            try {
                double amount = Double.parseDouble(scanner.nextLine());
                found.deposit(amount);
            } catch (NumberFormatException e) {
                System.out.println("✗ Ошибка! Введите корректную сумму");
            }
        }
    }

    private static void buyFood(Scanner scanner, ArrayList<BankAccount> accounts) {
        if (accounts.isEmpty()) {
            System.out.println("\nСначала создайте счет!");
            return;
        }

        System.out.print("\nВведите номер счета: ");
        String num = scanner.nextLine();

        BankAccount found = findAccountByNumber(accounts, num);
        if (found == null) {
            System.out.println("✗ Счет не найден");
        } else {
            found.buyFood(scanner);
        }
    }

    private static void doctorAppointment(Scanner scanner, ArrayList<BankAccount> accounts) {
        if (accounts.isEmpty()) {
            System.out.println("\nСначала создайте счет!");
            return;
        }

        System.out.print("\nВведите номер счета: ");
        String num = scanner.nextLine();

        BankAccount found = findAccountByNumber(accounts, num);
        if (found == null) {
            System.out.println("✗ Счет не найден");
        } else {
            found.doctorAppointment(scanner);
        }
    }

    private static void showTransactions(Scanner scanner, ArrayList<BankAccount> accounts) {
        if (accounts.isEmpty()) {
            System.out.println("\nСначала создайте счет!");
            return;
        }

        System.out.print("\nВведите номер счета: ");
        String num = scanner.nextLine();

        BankAccount found = findAccountByNumber(accounts, num);
        if (found == null) {
            System.out.println("✗ Счет не найден");
        } else {
            found.showTransactions();
        }
    }

    private static void showStatistics(Scanner scanner, ArrayList<BankAccount> accounts) {
        if (accounts.isEmpty()) {
            System.out.println("\nСначала создайте счет!");
            return;
        }

        System.out.print("\nВведите номер счета: ");
        String num = scanner.nextLine();

        BankAccount found = findAccountByNumber(accounts, num);
        if (found == null) {
            System.out.println("✗ Счет не найден");
        } else {
            found.showStatistics();
        }
    }

    private static void showAccountInfo(Scanner scanner, ArrayList<BankAccount> accounts) {
        if (accounts.isEmpty()) {
            System.out.println("\nСначала создайте счет!");
            return;
        }

        System.out.print("\nВведите номер счета: ");
        String num = scanner.nextLine();

        BankAccount found = findAccountByNumber(accounts, num);
        if (found == null) {
            System.out.println("✗ Счет не найден");
        } else {
            found.showInfo();
        }
    }

    private static BankAccount findAccountByNumber(ArrayList<BankAccount> accounts, String accountNumber) {
        for (BankAccount acc : accounts) {
            if (acc.accountNumber.equals(accountNumber)) {
                return acc;
            }
        }
        return null;
    }
}