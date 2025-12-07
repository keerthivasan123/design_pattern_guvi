package behavioral.state;

// Represents the state of the lift
public interface State {
    void handleRequest(Context lift);
}
