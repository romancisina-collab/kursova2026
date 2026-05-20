package java_src;

import java.io.IOException;
import java.util.Collection;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static InstrumentCatalog catalog;
    private static final String DATA_FILE = "catalog_data.dat";
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        initCatalog();
        
        boolean running = true;
        while (running) {
            printMainMenu();
            try {
                System.out.print("Оберіть пункт меню: ");
                int choice = Integer.parseInt(scanner.nextLine().trim());
                
                switch (choice) {
                    case 1: handleCatalogMenu(); break;
                    case 2: handleManageMenu(); break;
                    case 3: handleRecommendationMenu(); break;
                    case 4: handleManufacturerMenu(); break;
                    case 5: handleCategoryMenu(); break;
                    case 6: catalog.printStatistics(); break;
                    case 7: saveData(); break;
                    case 0:
                        saveData();
                        running = false;
                        System.out.println("Роботу завершено. Дякуємо!");
                        break;
                    default:
                        System.out.println("Невірний пункт меню.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Помилка: введіть число.");
            }
        }
    }

    private static void initCatalog() {
        try {
            catalog = InstrumentCatalog.loadFromFile(DATA_FILE);
            System.out.println("Дані успішно завантажено.");
        } catch (Exception e) {
            System.out.println("Створюється новий каталог (дані не знайдено).");
            catalog = new InstrumentCatalog();
            
            // Додаємо тестових виробників
            catalog.addManufacturer(new Manufacturer("Yamaha", "Японія", "Широкий профіль"));
            catalog.addManufacturer(new Manufacturer("Fender", "США", "Гітари"));
            catalog.addManufacturer(new Manufacturer("Casio", "Японія", "Синтезатори"));
            
            try {
                Manufacturer yamaha = catalog.getManufacturer("Yamaha");
                Manufacturer fender = catalog.getManufacturer("Fender");
                Manufacturer casio = catalog.getManufacturer("Casio");
                
                Category strings = catalog.getCategory("Струнні");
                Category keys = catalog.getCategory("Клавішні");
                Category wind = catalog.getCategory("Духові");
                Category percussion = catalog.getCategory("Ударні");
                
                catalog.addInstrument(new StringInstrument("Yamaha C40", 4500, yamaha, SkillLevel.BEGINNER, "Дерево", strings, 6, "Акустичний"));
                catalog.addInstrument(new StringInstrument("Fender Stratocaster", 28000, fender, SkillLevel.INTERMEDIATE, "Вільха", strings, 6, "Електро"));
                catalog.addInstrument(new KeyboardInstrument("Casio CT-S200", 5800, casio, SkillLevel.BEGINNER, "Пластик", keys, 61, "Синтезаторна"));
                catalog.addInstrument(new WindInstrument("Yamaha YFL-222", 12000, yamaha, SkillLevel.AMATEUR, "Нейзильбер", wind, "Стандартний"));
                catalog.addInstrument(new PercussionInstrument("Yamaha DTX402K", 15000, yamaha, SkillLevel.BEGINNER, "Пластик/Гума", percussion, "Палички", 5));
            } catch (Exception ex) {
                System.out.println("Помилка ініціалізації: " + ex.getMessage());
            }
        }
    }

    private static void printMainMenu() {
        System.out.println("\n=== ВИБЕРИ СВІЙ МУЗИЧНИЙ ІНСТРУМЕНТ ===");
        System.out.println("1. Перегляд та пошук у каталозі");
        System.out.println("2. Управління каталогом (додати/редагувати/видалити)");
        System.out.println("3. Підбір інструменту та порівняння");
        System.out.println("4. Управління виробниками");
        System.out.println("5. Управління категоріями");
        System.out.println("6. Звіти та статистика");
        System.out.println("7. Зберегти дані");
        System.out.println("0. Вихід");
    }

    // ==================== КАТАЛОГ ====================

    private static void handleCatalogMenu() {
        System.out.println("\n--- КАТАЛОГ ---");
        System.out.println("1. Усі інструменти");
        System.out.println("2. Пошук за назвою");
        System.out.println("3. Фільтр за категорією");
        System.out.println("4. Фільтр за ціновим діапазоном");
        System.out.println("5. Фільтр за рівнем гравця");
        
        try {
            System.out.print("Вибір: ");
            int choice = Integer.parseInt(scanner.nextLine().trim());
            List<Instrument> results = null;
            
            switch (choice) {
                case 1:
                    results = catalog.getAllInstruments();
                    break;
                case 2:
                    System.out.print("Введіть назву: ");
                    String query = scanner.nextLine();
                    results = catalog.searchByName(query);
                    break;
                case 3:
                    printCategories();
                    System.out.print("Введіть категорію: ");
                    String cat = scanner.nextLine();
                    results = catalog.filterByCategory(cat);
                    break;
                case 4:
                    System.out.print("Мінімальна ціна (грн): ");
                    double min = Double.parseDouble(scanner.nextLine().trim());
                    System.out.print("Максимальна ціна (грн): ");
                    double max = Double.parseDouble(scanner.nextLine().trim());
                    results = catalog.filterByPriceRange(min, max);
                    break;
                case 5:
                    SkillLevel level = askSkillLevel();
                    results = catalog.filterBySkillLevel(level);
                    break;
                default:
                    System.out.println("Невірний вибір.");
                    return;
            }
            
            if (results != null && !results.isEmpty()) {
                printList(results);
                offerSorting(results);
            } else {
                System.out.println("Нічого не знайдено.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Помилка: введіть коректне число.");
        }
    }

    private static void offerSorting(List<Instrument> results) {
        System.out.println("\nСортувати? (1 - за ціною ↑, 2 - за ціною ↓, 3 - за рейтингом ↓, 0 - ні)");
        try {
            System.out.print("Вибір: ");
            int sortChoice = Integer.parseInt(scanner.nextLine().trim());
            switch (sortChoice) {
                case 1: printList(catalog.sortByPrice(results, true)); break;
                case 2: printList(catalog.sortByPrice(results, false)); break;
                case 3: printList(catalog.sortByRating(results)); break;
                case 0: break;
                default: System.out.println("Невірний вибір.");
            }
        } catch (NumberFormatException e) {
            // Ігноруємо — просто не сортуємо
        }
    }

    // ==================== УПРАВЛІННЯ КАТАЛОГОМ ====================

    private static void handleManageMenu() {
        System.out.println("\n--- УПРАВЛІННЯ КАТАЛОГОМ ---");
        System.out.println("1. Додати інструмент");
        System.out.println("2. Редагувати інструмент");
        System.out.println("3. Видалити інструмент");
        
        try {
            System.out.print("Вибір: ");
            int choice = Integer.parseInt(scanner.nextLine().trim());
            switch (choice) {
                case 1: handleAddInstrument(); break;
                case 2: handleEditInstrument(); break;
                case 3: handleDeleteInstrument(); break;
                default: System.out.println("Невірний вибір.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Помилка вводу.");
        }
    }

    private static void handleAddInstrument() {
        try {
            System.out.println("\n--- ДОДАВАННЯ ІНСТРУМЕНТУ ---");
            System.out.print("Введіть назву: ");
            String name = scanner.nextLine();
            
            System.out.print("Ціна (грн): ");
            double price = Double.parseDouble(scanner.nextLine().trim());
            if (price <= 0) {
                System.out.println("Помилка: ціна повинна бути додатною.");
                return;
            }
            
            System.out.println("Наявні виробники:");
            for (Manufacturer m : catalog.getAllManufacturers()) {
                System.out.println("  - " + m.getName());
            }
            System.out.print("Виробник: ");
            String mfgName = scanner.nextLine();
            Manufacturer mfg = catalog.getManufacturer(mfgName);
            
            printCategories();
            System.out.print("Категорія: ");
            String catName = scanner.nextLine();
            Category cat = catalog.getCategory(catName);
            
            SkillLevel skill = askSkillLevel();
            
            System.out.print("Матеріал: ");
            String material = scanner.nextLine();
            
            Instrument inst;
            String catLower = catName.toLowerCase();
            if (catLower.contains("струн")) {
                System.out.print("Кількість струн: ");
                int strings = Integer.parseInt(scanner.nextLine().trim());
                System.out.print("Тип звукознімача (Акустичний/Електро): ");
                String pickup = scanner.nextLine();
                inst = new StringInstrument(name, price, mfg, skill, material, cat, strings, pickup);
            } else if (catLower.contains("духов")) {
                System.out.print("Тип мундштука: ");
                String mouthpiece = scanner.nextLine();
                inst = new WindInstrument(name, price, mfg, skill, material, cat, mouthpiece);
            } else if (catLower.contains("клавіш")) {
                System.out.print("Кількість клавіш: ");
                int keys = Integer.parseInt(scanner.nextLine().trim());
                System.out.print("Тип механіки (Молоточкова/Напівзважена/Синтезаторна): ");
                String mechanics = scanner.nextLine();
                inst = new KeyboardInstrument(name, price, mfg, skill, material, cat, keys, mechanics);
            } else if (catLower.contains("ударн")) {
                System.out.print("Тип звуковидобування (Палички/Педаль): ");
                String strike = scanner.nextLine();
                System.out.print("Кількість елементів: ");
                int elements = Integer.parseInt(scanner.nextLine().trim());
                inst = new PercussionInstrument(name, price, mfg, skill, material, cat, strike, elements);
            } else {
                System.out.println("Невідома категорія. Створюємо як струнний за замовчуванням.");
                inst = new StringInstrument(name, price, mfg, skill, material, cat, 6, "Акустичний");
            }
            
            catalog.addInstrument(inst);
            System.out.println("Інструмент '" + name + "' успішно додано до каталогу!");
            
        } catch (InstrumentException e) {
            System.out.println("Помилка: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Помилка: введіть коректне числове значення.");
        }
    }

    private static void handleEditInstrument() {
        try {
            System.out.println("\n--- РЕДАГУВАННЯ ІНСТРУМЕНТУ ---");
            List<Instrument> all = catalog.getAllInstruments();
            if (all.isEmpty()) {
                System.out.println("Каталог порожній.");
                return;
            }
            printList(all);
            
            System.out.print("Введіть назву інструменту для редагування: ");
            String name = scanner.nextLine();
            
            System.out.println("Що змінити?");
            System.out.println("1. Ціну");
            System.out.println("2. Рейтинг");
            System.out.print("Вибір: ");
            int field = Integer.parseInt(scanner.nextLine().trim());
            
            if (field == 1) {
                System.out.print("Нова ціна (грн): ");
                double newPrice = Double.parseDouble(scanner.nextLine().trim());
                catalog.editInstrumentPrice(name, newPrice);
                System.out.println("Ціну успішно оновлено.");
            } else if (field == 2) {
                System.out.print("Новий рейтинг (1.0 - 5.0): ");
                double newRating = Double.parseDouble(scanner.nextLine().trim());
                catalog.editInstrumentRating(name, newRating);
                System.out.println("Рейтинг успішно оновлено.");
            } else {
                System.out.println("Невірний вибір.");
            }
        } catch (InstrumentException e) {
            System.out.println("Помилка: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Помилка: введіть коректне число.");
        }
    }

    private static void handleDeleteInstrument() {
        try {
            List<Instrument> all = catalog.getAllInstruments();
            if (all.isEmpty()) {
                System.out.println("Каталог порожній.");
                return;
            }
            printList(all);
            
            System.out.print("Введіть точну назву для видалення: ");
            String name = scanner.nextLine();
            System.out.print("Підтвердити видалення '" + name + "'? (так/ні): ");
            String confirm = scanner.nextLine();
            if (confirm.equalsIgnoreCase("так")) {
                catalog.removeInstrument(name);
                System.out.println("Інструмент видалено.");
            } else {
                System.out.println("Видалення скасовано.");
            }
        } catch (InstrumentException e) {
            System.out.println("Помилка: " + e.getMessage());
        }
    }

    // ==================== ПІДБІР ТА ПОРІВНЯННЯ ====================

    private static void handleRecommendationMenu() {
        System.out.println("\n--- ПІДБІР ІНСТРУМЕНТУ ---");
        System.out.println("1. Отримати рекомендацію");
        System.out.println("2. Порівняти два інструменти");
        
        try {
            System.out.print("Вибір: ");
            int choice = Integer.parseInt(scanner.nextLine().trim());
            if (choice == 1) {
                handleRecommendation();
            } else if (choice == 2) {
                handleComparison();
            } else {
                System.out.println("Невірний вибір.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Помилка вводу.");
        }
    }

    private static void handleRecommendation() {
        try {
            System.out.print("Введіть ваше ім'я: ");
            String name = scanner.nextLine();
            
            System.out.print("Ваш бюджет (грн): ");
            double budget = Double.parseDouble(scanner.nextLine().trim());
            if (budget <= 0) {
                System.out.println("Помилка: бюджет повинен бути додатним.");
                return;
            }
            
            SkillLevel skill = askSkillLevel();
            MusicStyle style = askMusicStyle();
            
            User user = new User(name, skill, budget, style);
            Recommendation rec = catalog.recommend(user);
            rec.printRecommendation();
            
        } catch (NumberFormatException e) {
            System.out.println("Помилка: введено некоректне число.");
        }
    }

    private static void handleComparison() {
        try {
            List<Instrument> all = catalog.getAllInstruments();
            if (all.size() < 2) {
                System.out.println("Для порівняння потрібно щонайменше 2 інструменти в каталозі.");
                return;
            }
            printList(all);
            
            System.out.print("Введіть назву першого інструменту: ");
            String name1 = scanner.nextLine();
            System.out.print("Введіть назву другого інструменту: ");
            String name2 = scanner.nextLine();
            
            System.out.println("\n--- ПОРІВНЯННЯ ---");
            System.out.println(catalog.compareInstruments(name1, name2));
        } catch (InstrumentException e) {
            System.out.println("Помилка: " + e.getMessage());
        }
    }

    // ==================== УПРАВЛІННЯ ВИРОБНИКАМИ ====================

    private static void handleManufacturerMenu() {
        System.out.println("\n--- УПРАВЛІННЯ ВИРОБНИКАМИ ---");
        Collection<Manufacturer> mfgs = catalog.getAllManufacturers();
        if (mfgs.isEmpty()) {
            System.out.println("Виробників ще немає.");
        } else {
            System.out.println("Наявні виробники:");
            for (Manufacturer m : mfgs) {
                System.out.println("  - " + m.getName() + " (" + m.getCountry() + ") — " + m.getSpecialization());
            }
        }
        
        System.out.println("\n1. Додати виробника");
        System.out.println("0. Повернутися");
        
        try {
            System.out.print("Вибір: ");
            int choice = Integer.parseInt(scanner.nextLine().trim());
            if (choice == 1) {
                System.out.print("Назва компанії: ");
                String mName = scanner.nextLine();
                System.out.print("Країна: ");
                String country = scanner.nextLine();
                System.out.print("Спеціалізація: ");
                String spec = scanner.nextLine();
                catalog.addManufacturer(new Manufacturer(mName, country, spec));
                System.out.println("Виробника '" + mName + "' успішно додано.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Помилка вводу.");
        }
    }

    // ==================== УПРАВЛІННЯ КАТЕГОРІЯМИ ====================

    private static void handleCategoryMenu() {
        System.out.println("\n--- УПРАВЛІННЯ КАТЕГОРІЯМИ ---");
        printCategories();
        
        System.out.println("\n1. Додати категорію");
        System.out.println("0. Повернутися");
        
        try {
            System.out.print("Вибір: ");
            int choice = Integer.parseInt(scanner.nextLine().trim());
            if (choice == 1) {
                System.out.print("Назва нової категорії: ");
                String cName = scanner.nextLine();
                System.out.print("Опис категорії: ");
                String cDesc = scanner.nextLine();
                catalog.addCategory(new Category(cName, cDesc));
                System.out.println("Категорію '" + cName + "' успішно додано.");
            }
        } catch (NumberFormatException e) {
            System.out.println("Помилка вводу.");
        }
    }

    // ==================== ДОПОМІЖНІ МЕТОДИ ====================

    private static SkillLevel askSkillLevel() {
        System.out.println("Оберіть рівень (1 - Початківець, 2 - Аматор, 3 - Середній, 4 - Професіонал):");
        System.out.print("Вибір: ");
        int lvl = Integer.parseInt(scanner.nextLine().trim());
        switch (lvl) {
            case 2: return SkillLevel.AMATEUR;
            case 3: return SkillLevel.INTERMEDIATE;
            case 4: return SkillLevel.PROFESSIONAL;
            default: return SkillLevel.BEGINNER;
        }
    }

    private static MusicStyle askMusicStyle() {
        System.out.println("Оберіть стиль музики:");
        System.out.println("1 - Класика, 2 - Рок, 3 - Джаз, 4 - Поп, 5 - Фолк, 6 - Електронна");
        System.out.print("Вибір: ");
        int st = Integer.parseInt(scanner.nextLine().trim());
        switch (st) {
            case 2: return MusicStyle.ROCK;
            case 3: return MusicStyle.JAZZ;
            case 4: return MusicStyle.POP;
            case 5: return MusicStyle.FOLK;
            case 6: return MusicStyle.ELECTRONIC;
            default: return MusicStyle.CLASSICAL;
        }
    }

    private static void printCategories() {
        System.out.println("Наявні категорії:");
        for (Category c : catalog.getCategories()) {
            System.out.println("  - " + c.getName() + " (" + c.getDescription() + ")");
        }
    }

    private static void printList(List<Instrument> list) {
        if (list.isEmpty()) {
            System.out.println("Нічого не знайдено.");
            return;
        }
        System.out.println("------");
        for (int idx = 0; idx < list.size(); idx++) {
            Instrument i = list.get(idx);
            System.out.printf("%d. %s | Рейтинг: %.1f%n", idx + 1, i.toString(), i.getRating());
        }
        System.out.println("------");
    }

    private static void saveData() {
        try {
            catalog.saveToFile(DATA_FILE);
            System.out.println("Дані збережено у файл.");
        } catch (IOException e) {
            System.out.println("Помилка збереження: " + e.getMessage());
        }
    }
}
