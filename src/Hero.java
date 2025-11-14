public class Hero {
    private MoveStrategy strategy;
    //variable that stores the current behavior.

    // No-argument constructor

    public void setMoveStrategy(MoveStrategy strategy) {
        this.strategy = strategy;
        // We can change how the hero moves at any time
    }

    public void move() {
        if (strategy != null)
            strategy.move(); //calls the move() method of the current strategy
        else
            System.out.println("No movement strategy selected.");
    }
}
