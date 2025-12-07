package behavioral.state;

// The context class that holds the current state of the lift
public class Context {
    private State currentState;

    public Context() {
        // The lift starts in a stopped state
        currentState = new StoppedState();
    }

    public void setState(State state) {
        this.currentState = state;
    }

    public void pressButton() {
        currentState.handleRequest(this);
    }
}
