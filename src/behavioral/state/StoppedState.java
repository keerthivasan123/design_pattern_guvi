package behavioral.state;

// Concrete state for when the lift is stopped
public class StoppedState implements State {
    @Override
    public void handleRequest(Context lift) {
        System.out.println("Lift is stopped. Starting to move.");
        lift.setState(new MovingState());
    }
}
