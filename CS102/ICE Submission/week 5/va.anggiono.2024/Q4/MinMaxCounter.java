public class MinMaxCounter extends Counter {
    private int min;
    private int max;

    public MinMaxCounter(int min, int max) {
        super(min);
        this.min = min;
        this.max = max;
    }

    @Override
    public void increment() {
        //retrieve current value using super
        int value = super.getValue();
        //if value less than max it increment by 1
        if (value < max) {
            value ++;
        }
        //sets the new value using setValue
        setValue(value);
    }

    @Override
    public void decrement() {
        //retrieve current value using super
        int value = super.getValue();
        //if value greater than min it decrement by 1
        if (value > min) {
            value --;
        }
        //sets the new value using setValue
        setValue(value);
    }
}