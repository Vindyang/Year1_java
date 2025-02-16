public class CircularCounter extends Counter {
    private int limit;

    public CircularCounter(int limit) {
        // set value to 0
        super(0);
        this.limit = limit;
    }

    @Override
    public void increment() {
        int value = getValue();
        // if value is less than limit then increment by 1
        if (value < limit) {
            setValue(value + 1);
        } else {
            setValue(0);
        }
    }

    @Override
    public void decrement() {
        int value = getValue();
        // if value is greater than 0 then decrement by 1
        if (value > 0) {
            setValue(value - 1);
        } else {
            setValue(limit);
        }
    }
}