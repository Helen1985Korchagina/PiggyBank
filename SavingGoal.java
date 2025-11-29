import java.util.ArrayList;
import java.util.List;

class SavingGoal {
    private String name;
    private double targetAmount;
    private double currentAmount;
    private List<HistoryEntry> history;

    public SavingGoal(String name, double targetAmount) {
        this.name = name;
        this.targetAmount = targetAmount;
        this.currentAmount = 0.0;
        this.history = new ArrayList<>();
        history.add(new HistoryEntry("Цель создана. Целевая сумма: " + targetAmount));
    }

    // Getters
    public String getName() { return name; }
    public double getTargetAmount() { return targetAmount; }
    public double getCurrentAmount() { return currentAmount; }
    public List<HistoryEntry> getHistory() { return new ArrayList<>(history); }

    // Setters
    public void setName(String name) {
        String oldName = this.name;
        this.name = name;
        history.add(new HistoryEntry("Название изменено с '" + oldName + "' на '" + name + "'"));
    }

    public void setTargetAmount(double targetAmount) {
        double oldTarget = this.targetAmount;
        this.targetAmount = targetAmount;
        history.add(new HistoryEntry("Целевая сумма изменена с " + oldTarget + " на " + targetAmount));
    }
    public void addAmount(double amount) {
        if (amount <= 0) {
            history.add(new HistoryEntry("Попытка добавить сумму ≤ 0 (" + amount + ") — отклонена"));
            return;
        }
        this.currentAmount += amount;
        history.add(new HistoryEntry("Добавлено " + amount + ". Текущая сумма: " + currentAmount));
    }

    public double getProgressPercent() {
        if (targetAmount == 0) return currentAmount == 0 ? 100.0 : 0.0;
        return Math.min(100.0, (currentAmount / targetAmount) * 100);
    }

    @Override
    public String toString() {
        return String.format("🎯 %s | Текущее: %.2f / %.2f (%.1f%%)", name, currentAmount, targetAmount, getProgressPercent());
    }
}




