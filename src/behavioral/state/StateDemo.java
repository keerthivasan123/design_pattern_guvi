package behavioral.state;

public class StateDemo {
    public static void main(String[] args) {
        Context lift = new Context();

        // First button press: Lift starts moving
        lift.pressButton();

        // Second button press: Lift is already moving
        lift.pressButton();

        // To demonstrate state change, we can manually set the state back to stopped
        System.out.println("Lift has reached a floor and stopped.");
        lift.setState(new StoppedState());

        // Third button press: Lift starts moving again
        lift.pressButton();
    }
}
