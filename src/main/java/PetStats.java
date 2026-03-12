public class PetStats {
// PetStats class to manage the pet's attributes
   private double hunger;
   private double mood;
   private double xp;
   private double health;

    public PetStats() {
        this.hunger = 0.0;
        this.mood = 100.0;
        this.xp = 0.0;
        this.health = 100.0;
    }
// Getters
    public double getHunger() {
        return hunger;
    }


    public double getMood() {
        return mood;
    }

    public double getXp() {
        return xp;
    }

    public double getHealth() {
        return health;
    }
// Setters with bounds checking
    public void setHunger(double hunger) {
       this.hunger = Math.min(100.0, Math.max(0.0, hunger));
    }

    public void setMood(double mood) {
        this.mood = Math.min(100.0, Math.max(0.0, mood));
    }

    public void setXp(double xp) {
        this.xp = Math.max(0.0, xp);
    }

    public void setHealth(double health) {
        this.health = Math.min(100.0, Math.max(0.0, health));
    }

    public void setStats(double hungerChange, double moodChange, double xpChange, double healthChange) {
        setHunger(this.hunger + hungerChange);
        setMood(this.mood + moodChange);
        setXp(this.xp + xpChange);
        setHealth(this.health + healthChange);
    }


    
    



    
}
