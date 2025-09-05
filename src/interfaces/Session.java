package interfaces;

public abstract class Session implements Bookable {
    private static int nextSessionId = 1;
    protected int sessionId;
    protected String sessionName;
    protected String requiredFitnessLevel;
    protected String day;
    protected String startTime;
    protected int duration; // in minutes
    protected int spacesLeft;

    public Session(String sessionName, String requiredFitnessLevel, String day, String startTime, int duration, int spacesLeft) {
        if (sessionName == null || sessionName.trim().isEmpty()) {
            throw new IllegalArgumentException("Session name cannot be empty");
        }
        this.sessionId = nextSessionId++;
        this.sessionName = sessionName;
        this.requiredFitnessLevel = requiredFitnessLevel;
        this.day = day;
        this.startTime = startTime;
        this.duration = duration;
        this.spacesLeft = spacesLeft;
    }

    public int getSessionId() { return sessionId; }
    public String getSessionName() { return sessionName; }
    public String getRequiredFitnessLevel() { return requiredFitnessLevel; }
    public String getDay() { return day; }
    public String getStartTime() { return startTime; }
    public int getDuration() { return duration; }
    public int getSpacesLeft() { return spacesLeft; }
    public abstract String getAdditionalInfo();
    public abstract void showDetails();
    public abstract void updateSpaces(Boolean isBook);
    protected void decrementSpaces() {
        if (spacesLeft <= 0) {
            throw new IllegalStateException("No spaces left");
        }
        spacesLeft--;
    }
    protected void incrementSpaces() {
        spacesLeft++;
    }
}
