package java_src;

public class StringInstrument extends Instrument {
    private int numberOfStrings;
    private String pickupType;

    public StringInstrument(String name, double price, Manufacturer manufacturer, SkillLevel skillLevel, String material, Category category, int numberOfStrings, String pickupType) {
        super(name, price, manufacturer, skillLevel, material, category);
        this.numberOfStrings = numberOfStrings;
        this.pickupType = pickupType;
    }

    @Override
    public String getDescription() {
        return "Струнний інструмент: " + name + ". Кількість струн: " + numberOfStrings + ". Звукознімач: " + pickupType;
    }

    @Override
    public boolean isMatchForUser(User user) {
        if (user.getBudget() < this.price) return false;
        if (user.getSkillLevel() == SkillLevel.BEGINNER && this.skillLevel == SkillLevel.PROFESSIONAL) return false;
        if (user.getPreferredStyle() == MusicStyle.ROCK && !this.pickupType.equalsIgnoreCase("електро")) return false;
        return true;
    }
}
