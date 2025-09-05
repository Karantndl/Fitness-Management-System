package impl;

import interfaces.Session;

public class ZumbaSession extends Session {
    private String danceStyle;
    private int energyLevel;

    public ZumbaSession(String sessionName, String requiredFitnessLevel, String day, String startTime, int duration, int spacesLeft, String danceStyle, int energyLevel) {
        super(sessionName, requiredFitnessLevel, day, startTime, duration, spacesLeft);
        this.danceStyle = danceStyle;
        this.energyLevel = energyLevel;
    }

    @Override
    public String getAdditionalInfo() {
        return String.format("Dance: %s, Energy: %d cal", danceStyle, energyLevel);
    }

    @Override
    public void showDetails() {
        System.out.printf("%-9d | %-11s | %-13s | %-9s | %-10s | %-8d | %-16d | %-33s%n",
                this.getSessionId(),
                this.getSessionName(),
                this.getRequiredFitnessLevel(),
                this.getDay(),
                this.getStartTime(),
                this.getDuration(),
                this.getSpacesLeft(),
                this.getAdditionalInfo());
    }

    /**
     * Update spaces depends on book/cancel
     * isBook defines its for booking or cancel.
     * @param isBook
     */
    @Override
    public void updateSpaces(Boolean isBook) {
        if (Boolean.TRUE.equals(isBook)) {
            decrementSpaces();
        } else {
            incrementSpaces();
        }
    }

    /**
     *
     * @param participantName
     */
    @Override
    public void book(int sessionId, String participantName) {
        updateSpaces(Boolean.TRUE);
    }

    @Override
    public void cancel(int sessionId, String participantName) {
        updateSpaces(Boolean.FALSE);
    }
}