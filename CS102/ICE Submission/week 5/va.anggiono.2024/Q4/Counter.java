public abstract class Counter {
    protected int value;

    protected Counter(int value) {
        this.value = value;
    }

    public void decrement(){};
    public void increment(){};

    public int getValue() {
        return value;
    }

    public void setValue(int value) {
        this.value = value;
    }
}