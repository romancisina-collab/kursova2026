package java_src;

public class WindInstrument extends Instrument {
    private String mouthpieceType;

    public WindInstrument(String name, double price, Manufacturer manufacturer, SkillLevel skillLevel, String material, Category category, String mouthpieceType) {
        super(name, price, manufacturer, skillLevel, material, category);
        this.mouthpieceType = mouthpieceType;
    }

    @Override
    public String getDescription() {
        return "Духовий інструмент: " + name + ". Матеріал: " + material + ". Мундштук: " + mouthpieceType;
    }

    @Override
    public boolean isMatchForUser(User user) {
        if (user.getBudget() < this.price) return false;
        if (user.getSkillLevel() == SkillLevel.BEGINNER && this.skillLevel == SkillLevel.PROFESSIONAL) return false;
        return true;
    }
}
