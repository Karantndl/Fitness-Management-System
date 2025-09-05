package impl;

import interfaces.Session;

public class YogaSession extends Session {
    private String yogaStyle;
    private int meditationTime;

    public YogaSession(String sessionName, String requiredFitnessLevel, String day, String startTime, int duration, int spacesLeft, String yogaStyle, int meditationTime) {
        super(sessionName, requiredFitnessLevel, day, startTime, duration, spacesLeft);
        this.yogaStyle = yogaStyle;
        this.meditationTime = meditationTime;
    }

    @Override
    public String getAdditionalInfo() {
        return String.format("Style: %s, Meditation: %d min", yogaStyle, meditationTime);
    }

    @Override
    public void showDetails() {
        System.out.printf("%-9d | %-11s | %-13s | %-9s | %-10s | %-8d | %-16d | %-33s %n",
                this.getSessionId(),
                this.getSessionName(),
                this.getRequiredFitnessLevel(),
                this.getDay(),
                this.getStartTime(),
                this.getDuration(),
                this.getSpacesLeft(),
                this.getAdditionalInfo());
    }

    @Override
    public void updateSpaces(Boolean isBook) {
        if (Boolean.TRUE.equals(isBook)) {
            decrementSpaces();
        } else {
            incrementSpaces();
        }
    }

    @Override
    public void book(int sessionId, String participantName) {
        updateSpaces(Boolean.TRUE);
    }

    @Override
    public void cancel(int sessionId, String participantName) {
        updateSpaces(Boolean.FALSE);
    }
}
