package oOOO0O0O.o000Ooo0;

public abstract class OyIbF7L6XB implements C1497R7N8DF4OVS {
    private final SJowARcXwM mAlgorithm;

    public OyIbF7L6XB(SJowARcXwM sJowARcXwM) {
        this.mAlgorithm = sJowARcXwM;
    }

    public abstract boolean HISPj7KHQ7();

    public final boolean Wja3o2vx62(CharSequence charSequence, int i) {
        if (charSequence == null || i < 0 || charSequence.length() - i < 0) {
            throw new IllegalArgumentException();
        }
        SJowARcXwM sJowARcXwM = this.mAlgorithm;
        if (sJowARcXwM == null) {
            return HISPj7KHQ7();
        }
        int HISPj7KHQ7 = sJowARcXwM.HISPj7KHQ7(charSequence, i);
        if (HISPj7KHQ7 == 0) {
            return true;
        }
        if (HISPj7KHQ7 != 1) {
            return HISPj7KHQ7();
        }
        return false;
    }
}
