package java_src;

import java.io.Serializable;
import java.util.Objects;

/**
 * Базовий абстрактний клас музичного інструменту.
 */
public abstract class Instrument implements Serializable {
    private static final long serialVersionUID = 1L;
    protected String name;
    protected double price;
    protected Manufacturer manufacturer;
    protected SkillLevel skillLevel;
    protected double rating;
    protected String material;
    protected Category category;

    public Instrument(String name, double price, Manufacturer manufacturer, SkillLevel skillLevel, String material, Category category) {
        this.name = name;
        this.price = price;
        this.manufacturer = manufacturer;
        this.skillLevel = skillLevel;
        this.material = material;
        this.category = category;
        this.rating = 0.0;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public Manufacturer getManufacturer() { return manufacturer; }
    public SkillLevel getSkillLevel() { return skillLevel; }
    public double getRating() { return rating; }
    public void setRating(double rating) { this.rating = rating; }
    public String getMaterial() { return material; }
    public Category getCategory() { return category; }

    public abstract String getDescription();
    public abstract boolean isMatchForUser(User user);

    @Override
    public String toString() {
        return name + " | Виробник: " + manufacturer.getName() + " | Ціна: " + price + " грн | Рівень: " + skillLevel;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Instrument that = (Instrument) o;
        return name.equalsIgnoreCase(that.name) && manufacturer.getName().equalsIgnoreCase(that.manufacturer.getName());
    }

    @Override
    public int hashCode() {
        return Objects.hash(name.toLowerCase(), manufacturer.getName().toLowerCase());
    }
}
