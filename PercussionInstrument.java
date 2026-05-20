package java_src;

public class PercussionInstrument extends Instrument {
    private String strikeType;
    private int numberOfElements;

    public PercussionInstrument(String name, double price, Manufacturer manufacturer, SkillLevel skillLevel, String material, Category category, String strikeType, int numberOfElements) {
        super(name, price, manufacturer, skillLevel, material, category);
        this.strikeType = strikeType;
        this.numberOfElements = numberOfElements;
    }

    @Override
    public String getDescription() {
        return "Ударний інструмент: " + name + ". Тип удару: " + strikeType + ". Елементів: " + numberOfElements;
    }

    @Override
    public boolean isMatchForUser(User user) {
        if (user.getBudget() < this.price) return false;
        if (user.getSkillLevel() == SkillLevel.BEGINNER && this.skillLevel == SkillLevel.PROFESSIONAL) return false;
        if (user.getPreferredStyle() == MusicStyle.CLASSICAL && this.strikeType.toLowerCase().contains("електронн")) return false;
        return true;
    }
}
