package impl;

import interfaces.Session;

public class PilatesSession extends Session {
    private String equipmentNeeded;
    private String coreFocusLevel;

    public PilatesSession(String sessionName, String requiredFitnessLevel, String day, String startTime, int duration, int spacesLeft, String equipmentNeeded, String coreFocusLevel) {
        super(sessionName, requiredFitnessLevel, day, startTime, duration, spacesLeft);
        this.equipmentNeeded = equipmentNeeded;
        this.coreFocusLevel = coreFocusLevel;
    }

    @Override
    public String getAdditionalInfo() {
        return String.format("Equipment: %s, Focus: %s", equipmentNeeded, coreFocusLevel);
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
    public void updateSpaces( Boolean isBook) {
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