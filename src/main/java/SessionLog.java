

public class SessionLog {

    private int session;
    private int breaks;
    private double studyHours;
    private int days;

    public SessionLog() {
        this.session = 0;
        this.breaks = 0;
        this.studyHours = 0.0;
        this.days = 0;
    }
// Getters and Setters
    public int getSession() {
        return session;
    }
    public int getBreaks() {
        return breaks;
    }
    public double getStudyHours() {
        return studyHours;
    }
    public int getDays() {
        return days;
    }



    public void incrementSession() {
        this.session++;
    }

    public void incrementBreaks() {
        this.breaks++;
    }

    public void addStudyHours(double hours) {
        this.studyHours += hours;
    }

    public void incrementDays() {
        this.days++;
    }

    //reset log
    public void resetSessionLog() {
        this.session = 0;
        this.breaks = 0;
        this.studyHours = 0.0;
        this.days = 0;
    }


    
}
