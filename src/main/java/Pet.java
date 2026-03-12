

public class Pet {

    private PetStats stats;
    private String name;

/// Constructors
    public Pet(String name) {
        this.stats = new PetStats();
        this.name = name;
    }
// Getters and Setters
    public PetStats getStats() {
        return stats;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

// Methods to modify stats
    public void lowerMood(double amount) {
        stats.setMood(stats.getMood() - amount);
    }
    public void raiseMood(double amount) {
        stats.setMood(stats.getMood() + amount);
    }
    public void lowerHealth(double amount) {
        stats.setHealth(stats.getHealth() - amount);
    }

    public void raiseHealth(double amount) {
        stats.setHealth(stats.getHealth() + amount);
    }

    public void gainXp(double amount) {
        stats.setXp(stats.getXp() + amount);
    }
    public void lowerHunger(double amount) {
        stats.setHunger(stats.getHunger() - amount);
    }
    public void raiseHunger(double amount) {
        stats.setHunger(stats.getHunger() + amount);
    }
}

 



