package java_src;

public class KeyboardInstrument extends Instrument {
    private int numberOfKeys;
    private String mechanicsType;

    public KeyboardInstrument(String name, double price, Manufacturer manufacturer, SkillLevel skillLevel, String material, Category category, int numberOfKeys, String mechanicsType) {
        super(name, price, manufacturer, skillLevel, material, category);
        this.numberOfKeys = numberOfKeys;
        this.mechanicsType = mechanicsType;
    }

    @Override
    public String getDescription() {
        return "Клавішний інструмент: " + name + ". Клавіш: " + numberOfKeys + ". Механіка: " + mechanicsType;
    }

    @Override
    public boolean isMatchForUser(User user) {
        if (user.getBudget() < this.price) return false;
        if (user.getSkillLevel() == SkillLevel.BEGINNER && this.skillLevel == SkillLevel.PROFESSIONAL) return false;
        if (user.getPreferredStyle() == MusicStyle.CLASSICAL && numberOfKeys < 88) return false;
        return true;
    }
}
