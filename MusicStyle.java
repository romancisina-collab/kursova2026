package java_src;

public enum MusicStyle {
    CLASSICAL("Класика"),
    ROCK("Рок"),
    JAZZ("Джаз"),
    POP("Поп"),
    FOLK("Фолк"),
    ELECTRONIC("Електронна");

    private final String displayName;

    MusicStyle(String displayName) {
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
