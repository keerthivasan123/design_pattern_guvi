package behavioral.state;

// Concrete state for when the lift is moving
public class MovingState implements State {
    @Override
    public void handleRequest(Context lift) {
        System.out.println("Lift is already moving.");
        // In a real scenario, you might queue the request
        // or decide to stop at the next floor.
    }
}
