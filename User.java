package java_src;

import java.io.Serializable;

public class User implements Serializable {
    private static final long serialVersionUID = 1L;
    private String fullName;
    private SkillLevel skillLevel;
    private double budget;
    private MusicStyle preferredStyle;

    public User(String fullName, SkillLevel skillLevel, double budget, MusicStyle preferredStyle) {
        this.fullName = fullName;
        this.skillLevel = skillLevel;
        this.budget = budget;
        this.preferredStyle = preferredStyle;
    }

    public String getFullName() { return fullName; }
    public SkillLevel getSkillLevel() { return skillLevel; }
    public double getBudget() { return budget; }
    public MusicStyle getPreferredStyle() { return preferredStyle; }

    @Override
    public String toString() {
        return fullName + " (Бюджет: " + budget + " грн, Стиль: " + preferredStyle + ")";
    }
}
