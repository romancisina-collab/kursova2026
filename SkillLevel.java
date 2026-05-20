package java_src;

public enum SkillLevel {
    BEGINNER("Початківець"),
    AMATEUR("Аматор"),
    INTERMEDIATE("Середній"),
    PROFESSIONAL("Професіонал");

    private final String displayName;

    SkillLevel(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    @Override
    public String toString() {
        return displayName;
    }
}
