package java_src;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;

public class Recommendation implements Serializable {
    private static final long serialVersionUID = 1L;
    private User user;
    private List<Instrument> recommendedInstruments;
    private LocalDate date;

    public Recommendation(User user, List<Instrument> recommendedInstruments) {
        this.user = user;
        this.recommendedInstruments = recommendedInstruments;
        this.date = LocalDate.now();
    }

    public User getUser() { return user; }
    public List<Instrument> getRecommendedInstruments() { return recommendedInstruments; }
    public LocalDate getDate() { return date; }

    public void printRecommendation() {
        System.out.println("=== РЕКОМЕНДАЦІЯ ДЛЯ: " + user + " ===");
        System.out.println("Дата: " + date);
        if (recommendedInstruments.isEmpty()) {
            System.out.println("На жаль, за вашими критеріями інструментів не знайдено.");
        } else {
            System.out.println("Підібрано інструментів: " + recommendedInstruments.size());
            for (Instrument i : recommendedInstruments) {
                System.out.println(" - " + i.getName() + " | Ціна: " + i.getPrice() + " грн | " + i.getDescription());
            }
        }
    }
}
