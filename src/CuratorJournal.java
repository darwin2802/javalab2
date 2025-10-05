import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

class Student {
    private String lastName;
    private String firstName;
    private LocalDate date;
    private String phone;
    private String street;
    private String house;
    private String apartment;

    public Student(String lastName, String firstName, LocalDate date,
                   String phone, String street, String house, String apartment) {
        this.lastName = lastName;
        this.firstName = firstName;
        this.date = date;
        this.phone = phone;
        this.street = street;
        this.house = house;
        this.apartment = apartment;
    }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getStreet() { return street; }
    public void setStreet(String street) { this.street = street; }

    public String getHouse() { return house; }
    public void setHouse(String house) { this.house = house; }

    public String getApartment() { return apartment; }
    public void setApartment(String apartment) { this.apartment = apartment; }
}

public class CuratorJournal {
    private static final Scanner scanner = new Scanner(System.in);
    private static final List<Student> records = new ArrayList<>();
    private static final DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");

    public static void main(String[] args) {
        while (true) {
            System.out.println();
            System.out.println("МЕНЮ");
            System.out.println("1. Додати новий запис");
            System.out.println("2. Показати всі записи");
            System.out.println("3. Редагувати запис");
            System.out.println("4. Видалити запис");
            System.out.println("5. Вийти");
            System.out.print("Оберіть опцію: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    addRecord();
                    break;
                case "2":
                    showRecords();
                    break;
                case "3":
                    editRecord();
                    break;
                case "4":
                    deleteRecord();
                    break;
                case "5":
                    System.out.println("Програму завершено.");
                    return;
                default:
                    System.out.println("Невірний вибір.");
            }
        }
    }

    private static void addRecord() {
        System.out.println();
        System.out.println("Додавання нового запису");

        String lastName = inputNonEmpty("Прізвище студента: ");
        String firstName = inputNonEmpty("Ім'я студента: ");
        LocalDate date = inputDate("Дата народження (формат dd.MM.yyyy): ");
        String phone = inputPhone("Телефон (+380xxxxxxxxx): ");
        String street = inputNonEmpty("Вулиця: ");
        String house = inputNonEmpty("Номер будинку: ");
        String apartment = inputNonEmpty("Номер квартири: ");

        Student record = new Student(lastName, firstName, date, phone, street, house, apartment);
        records.add(record);
        System.out.println("Запис успішно додано.");
    }

    private static void showRecords() {
        if (records.isEmpty()) {
            System.out.println();
            System.out.println("Журнал порожній.");
        } else {
            System.out.println();
            System.out.println("Усі записи журналу");
            for (int i = 0; i < records.size(); i++) {
                Student r = records.get(i);
                System.out.println("Студент №" + (i + 1) + ":");
                System.out.println("  Прізвище: " + r.getLastName());
                System.out.println("  Ім'я: " + r.getFirstName());
                System.out.println("  Дата народження: " + r.getDate().format(dateFormatter));
                System.out.println("  Телефон: " + r.getPhone());
                System.out.println("  Вулиця: " + r.getStreet());
                System.out.println("  Номер будинку: " + r.getHouse());
                System.out.println("  Номер квартири: " + r.getApartment());
                System.out.println();
            }
        }
    }

    private static void editRecord() {
        showRecords();
        if (records.isEmpty()) return;

        System.out.print("Введіть номер запису для редагування: ");
        int index = readIndex();
        if (index == -1) return;

        Student record = records.get(index);

        System.out.println();
        System.out.println("Редагування запису");
        System.out.println("Натисніть Enter, щоб залишити поточне значення.");

        System.out.print("Прізвище [" + record.getLastName() + "]: ");
        String input = scanner.nextLine().trim();
        if (!input.isEmpty()) record.setLastName(input);

        System.out.print("Ім'я [" + record.getFirstName() + "]: ");
        input = scanner.nextLine().trim();
        if (!input.isEmpty()) record.setFirstName(input);

        System.out.print("Дата народження (" + record.getDate().format(dateFormatter) + "): ");
        input = scanner.nextLine().trim();
        if (!input.isEmpty()) {
            try {
                record.setDate(LocalDate.parse(input, dateFormatter));
            } catch (DateTimeParseException e) {
                System.out.println("Невірний формат дати.");
            }
        }

        System.out.print("Телефон [" + record.getPhone() + "]: ");
        input = scanner.nextLine().trim();
        if (!input.isEmpty()) {
            if (input.matches("^\\+380\\d{9}$")) {
                record.setPhone(input);
            } else {
                System.out.println("Невірний формат телефону.");
            }
        }

        System.out.print("Вулиця [" + record.getStreet() + "]: ");
        input = scanner.nextLine().trim();
        if (!input.isEmpty()) record.setStreet(input);

        System.out.print("Номер будинку [" + record.getHouse() + "]: ");
        input = scanner.nextLine().trim();
        if (!input.isEmpty()) record.setHouse(input);

        System.out.print("Номер квартири [" + record.getApartment() + "]: ");
        input = scanner.nextLine().trim();
        if (!input.isEmpty()) record.setApartment(input);

        System.out.println("Запис оновлено.");
    }

    private static void deleteRecord() {
        showRecords();
        if (records.isEmpty()) return;

        System.out.print("Введіть номер запису для видалення: ");
        int index = readIndex();
        if (index == -1) return;

        System.out.print("Ви впевнені, що хочете видалити цей запис? (y/n): ");
        String confirm = scanner.nextLine().trim().toLowerCase();
        if (confirm.equals("y")) {
            records.remove(index);
            System.out.println("Запис видалено.");
        } else {
            System.out.println("Скасовано.");
        }
    }

    private static int readIndex() {
        try {
            int num = Integer.parseInt(scanner.nextLine().trim());
            if (num < 1 || num > records.size()) {
                System.out.println("Невірний номер запису.");
                return -1;
            }
            return num - 1;
        } catch (NumberFormatException e) {
            System.out.println("Невірний формат вводу.");
            return -1;
        }
    }

    private static String inputNonEmpty(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (!input.isEmpty()) return input;
            System.out.println("Поле не може бути порожнім.");
        }
    }

    private static LocalDate inputDate(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return LocalDate.parse(input, dateFormatter);
            } catch (DateTimeParseException e) {
                System.out.println("Невірний формат дати. Правильний формат: dd.MM.yyyy.");
            }
        }
    }

    private static String inputPhone(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (input.matches("^\\+380\\d{9}$")) {
                return input;
            }
            System.out.println("Невірний формат телефону. Приклад: +380501234567");
        }
    }
}
