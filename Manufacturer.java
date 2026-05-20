package java_src;

import java.io.Serializable;

public class Manufacturer implements Serializable {
    private static final long serialVersionUID = 1L;
    private String name;
    private String country;
    private String specialization;

    public Manufacturer(String name, String country, String specialization) {
        this.name = name;
        this.country = country;
        this.specialization = specialization;
    }

    public String getName() { return name; }
    public String getCountry() { return country; }
    public String getSpecialization() { return specialization; }

    @Override
    public String toString() {
        return name + " (" + country + ")";
    }
}
