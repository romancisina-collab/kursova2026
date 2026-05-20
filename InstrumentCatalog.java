package java_src;

import java.io.*;
import java.util.*;
import java.util.stream.Collectors;

public class InstrumentCatalog implements Serializable {
    private static final long serialVersionUID = 1L;
    private List<Instrument> instruments;
    private List<Category> categories;
    private Map<String, Manufacturer> manufacturers;

    public InstrumentCatalog() {
        this.instruments = new ArrayList<>();
        this.categories = new ArrayList<>();
        this.manufacturers = new HashMap<>();
        
        // Ініціалізація базовими категоріями
        categories.add(new Category("Струнні", "Гітари, скрипки, віолончелі тощо"));
        categories.add(new Category("Духові", "Флейти, труби, саксофони"));
        categories.add(new Category("Клавішні", "Піаніно, синтезатори"));
        categories.add(new Category("Ударні", "Барабани, тарілки"));
    }

    // === Управління виробниками ===

    public void addManufacturer(Manufacturer m) {
        manufacturers.put(m.getName().toLowerCase(), m);
    }

    public Manufacturer getManufacturer(String name) throws InstrumentNotFoundException {
        Manufacturer m = manufacturers.get(name.toLowerCase());
        if (m == null) {
            throw new InstrumentNotFoundException("Виробника з назвою '" + name + "' не знайдено.");
        }
        return m;
    }

    public Collection<Manufacturer> getAllManufacturers() {
        return manufacturers.values();
    }

    // === Управління категоріями ===

    public Category getCategory(String name) throws InstrumentNotFoundException {
        for (Category c : categories) {
            if (c.getName().equalsIgnoreCase(name)) return c;
        }
        throw new InstrumentNotFoundException("Категорію '" + name + "' не знайдено.");
    }

    public void addCategory(Category c) {
        categories.add(c);
    }

    public List<Category> getCategories() {
        return new ArrayList<>(categories);
    }

    // === CRUD інструментів ===

    public void addInstrument(Instrument instrument) throws DuplicateInstrumentException {
        if (instruments.contains(instrument)) {
            throw new DuplicateInstrumentException("Такий інструмент вже існує в каталозі.");
        }
        instruments.add(instrument);
    }

    public void removeInstrument(String name) throws InstrumentNotFoundException {
        boolean removed = instruments.removeIf(i -> i.getName().equalsIgnoreCase(name));
        if (!removed) {
            throw new InstrumentNotFoundException("Інструмент '" + name + "' для видалення не знайдено.");
        }
    }

    public Instrument findByName(String name) throws InstrumentNotFoundException {
        for (Instrument i : instruments) {
            if (i.getName().equalsIgnoreCase(name)) return i;
        }
        throw new InstrumentNotFoundException("Інструмент '" + name + "' не знайдено.");
    }

    public void editInstrumentPrice(String name, double newPrice) throws InstrumentNotFoundException, InvalidInputException {
        if (newPrice <= 0) throw new InvalidInputException("Ціна повинна бути додатною.");
        Instrument inst = findByName(name);
        inst.setPrice(newPrice);
    }

    public void editInstrumentRating(String name, double newRating) throws InstrumentNotFoundException, InvalidInputException {
        if (newRating < 1.0 || newRating > 5.0) throw new InvalidInputException("Рейтинг повинен бути від 1.0 до 5.0.");
        Instrument inst = findByName(name);
        inst.setRating(newRating);
    }

    // === Пошук та фільтрація ===

    public List<Instrument> getAllInstruments() {
        return new ArrayList<>(instruments);
    }

    public List<Instrument> searchByName(String query) {
        return instruments.stream()
                .filter(i -> i.getName().toLowerCase().contains(query.toLowerCase()))
                .collect(Collectors.toList());
    }

    public List<Instrument> filterByCategory(String categoryName) {
        return instruments.stream()
                .filter(i -> i.getCategory().getName().equalsIgnoreCase(categoryName))
                .collect(Collectors.toList());
    }

    public List<Instrument> filterByPriceRange(double min, double max) {
        return instruments.stream()
                .filter(i -> i.getPrice() >= min && i.getPrice() <= max)
                .collect(Collectors.toList());
    }

    public List<Instrument> filterBySkillLevel(SkillLevel level) {
        return instruments.stream()
                .filter(i -> i.getSkillLevel() == level)
                .collect(Collectors.toList());
    }

    // === Сортування ===

    public List<Instrument> sortByPrice(List<Instrument> list, boolean ascending) {
        List<Instrument> sorted = new ArrayList<>(list);
        if (ascending) {
            sorted.sort(Comparator.comparingDouble(Instrument::getPrice));
        } else {
            sorted.sort(Comparator.comparingDouble(Instrument::getPrice).reversed());
        }
        return sorted;
    }

    public List<Instrument> sortByRating(List<Instrument> list) {
        List<Instrument> sorted = new ArrayList<>(list);
        sorted.sort(Comparator.comparingDouble(Instrument::getRating).reversed());
        return sorted;
    }

    // === Порівняння двох інструментів ===

    public String compareInstruments(String name1, String name2) throws InstrumentNotFoundException {
        Instrument i1 = findByName(name1);
        Instrument i2 = findByName(name2);
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("%-20s | %-30s | %-30s%n", "Характеристика", i1.getName(), i2.getName()));
        sb.append("-".repeat(85)).append("\n");
        sb.append(String.format("%-20s | %-30s | %-30s%n", "Категорія", i1.getCategory(), i2.getCategory()));
        sb.append(String.format("%-20s | %-30s | %-30s%n", "Виробник", i1.getManufacturer(), i2.getManufacturer()));
        sb.append(String.format("%-20s | %-30.0f | %-30.0f%n", "Ціна (грн)", i1.getPrice(), i2.getPrice()));
        sb.append(String.format("%-20s | %-30s | %-30s%n", "Рівень", i1.getSkillLevel(), i2.getSkillLevel()));
        sb.append(String.format("%-20s | %-30s | %-30s%n", "Матеріал", i1.getMaterial(), i2.getMaterial()));
        sb.append(String.format("%-20s | %-30.1f | %-30.1f%n", "Рейтинг", i1.getRating(), i2.getRating()));
        sb.append(String.format("%-20s | %-30s | %-30s%n", "Опис", i1.getDescription(), i2.getDescription()));
        return sb.toString();
    }

    // === Рекомендації ===

    public Recommendation recommend(User user) {
        List<Instrument> matches = new ArrayList<>();
        for (Instrument i : instruments) {
            // Строга фільтрація по бюджету
            if (i.getPrice() > user.getBudget()) {
                continue;
            }
            if (i.isMatchForUser(user)) {
                matches.add(i);
            }
        }
        // Сортуємо рекомендації за ціною (від найдешевшого до найдорожчого)
        matches.sort(Comparator.comparingDouble(Instrument::getPrice));
        return new Recommendation(user, matches);
    }

    // === Статистика ===

    public void printStatistics() {
        System.out.println("=== СТАТИСТИКА КАТАЛОГУ ===");
        System.out.println("Всього інструментів: " + instruments.size());
        System.out.println("Всього виробників: " + manufacturers.size());
        System.out.println("Всього категорій: " + categories.size());
        
        for (Category c : categories) {
            List<Instrument> catInstruments = instruments.stream()
                    .filter(i -> i.getCategory().getName().equalsIgnoreCase(c.getName()))
                    .collect(Collectors.toList());
            long count = catInstruments.size();
            System.out.println("Категорія '" + c.getName() + "': " + count + " шт.");
            if (count > 0) {
                double avgPrice = catInstruments.stream()
                        .mapToDouble(Instrument::getPrice)
                        .average()
                        .orElse(0.0);
                System.out.printf("  Середня ціна: %.0f грн%n", avgPrice);
            }
        }

        if (!instruments.isEmpty()) {
            double totalAvg = instruments.stream().mapToDouble(Instrument::getPrice).average().orElse(0.0);
            System.out.printf("Загальна середня ціна: %.0f грн%n", totalAvg);
        }
    }

    // === Серіалізація ===

    public void saveToFile(String filename) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(this);
        }
    }

    public static InstrumentCatalog loadFromFile(String filename) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            return (InstrumentCatalog) ois.readObject();
        }
    }
}
