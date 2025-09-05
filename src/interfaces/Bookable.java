package interfaces;

public interface Bookable {
    void book(int sessionId, String participantName);
    void cancel(int sessionId, String participantName);
}
