package oOOO0O0O.oO0oooOo;

/* renamed from: oOOO0O0O.oO0oooOo.SJowARcXwM  reason: case insensitive filesystem */
public final class C8875SJowARcXwM {
    private static final int DEFAULT_CAPACITY = 10;
    public static final C8877cWbN6pumKk[] HISPj7KHQ7 = new C8877cWbN6pumKk[0];
    private boolean copyOnWrite;
    private int elementCount;
    private C8877cWbN6pumKk[] elements;

    public C8875SJowARcXwM() {
        this(10);
    }

    public final C8877cWbN6pumKk[] BsUTWEAMAI() {
        int i = this.elementCount;
        if (i == 0) {
            return HISPj7KHQ7;
        }
        C8877cWbN6pumKk[] cwbn6pumkkArr = this.elements;
        if (cwbn6pumkkArr.length == i) {
            this.copyOnWrite = true;
            return cwbn6pumkkArr;
        }
        C8877cWbN6pumKk[] cwbn6pumkkArr2 = new C8877cWbN6pumKk[i];
        System.arraycopy(cwbn6pumkkArr, 0, cwbn6pumkkArr2, 0, i);
        return cwbn6pumkkArr2;
    }

    public final int DxDJysLV5r() {
        return this.elementCount;
    }

    public final void HISPj7KHQ7(C8877cWbN6pumKk cwbn6pumkk) {
        if (cwbn6pumkk != null) {
            C8877cWbN6pumKk[] cwbn6pumkkArr = this.elements;
            int length = cwbn6pumkkArr.length;
            boolean z = true;
            int i = this.elementCount + 1;
            if (i <= length) {
                z = false;
            }
            if (this.copyOnWrite || z) {
                C8877cWbN6pumKk[] cwbn6pumkkArr2 = new C8877cWbN6pumKk[Math.max(cwbn6pumkkArr.length, (i >> 1) + i)];
                System.arraycopy(this.elements, 0, cwbn6pumkkArr2, 0, this.elementCount);
                this.elements = cwbn6pumkkArr2;
                this.copyOnWrite = false;
            }
            this.elements[this.elementCount] = cwbn6pumkk;
            this.elementCount = i;
            return;
        }
        throw new NullPointerException("'element' cannot be null");
    }

    public final C8877cWbN6pumKk[] Wja3o2vx62() {
        int i = this.elementCount;
        if (i == 0) {
            return HISPj7KHQ7;
        }
        C8877cWbN6pumKk[] cwbn6pumkkArr = new C8877cWbN6pumKk[i];
        System.arraycopy(this.elements, 0, cwbn6pumkkArr, 0, i);
        return cwbn6pumkkArr;
    }

    public final C8877cWbN6pumKk eyd3OXAZgV(int i) {
        if (i < this.elementCount) {
            return this.elements[i];
        }
        throw new ArrayIndexOutOfBoundsException(i + " >= " + this.elementCount);
    }

    public C8875SJowARcXwM(int i) {
        if (i >= 0) {
            this.elements = i == 0 ? HISPj7KHQ7 : new C8877cWbN6pumKk[i];
            this.elementCount = 0;
            this.copyOnWrite = false;
            return;
        }
        throw new IllegalArgumentException("'initialCapacity' must not be negative");
    }
}
