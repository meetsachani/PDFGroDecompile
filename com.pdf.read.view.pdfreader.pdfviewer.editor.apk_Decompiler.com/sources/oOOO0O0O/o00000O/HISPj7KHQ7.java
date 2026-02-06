package oOOO0O0O.o00000O;

public final class HISPj7KHQ7 {
    /* access modifiers changed from: private */
    public static final int Down = 6;
    /* access modifiers changed from: private */
    public static final int In = 7;
    /* access modifiers changed from: private */
    public static final int Left = 3;
    /* access modifiers changed from: private */
    public static final int Next = 1;
    /* access modifiers changed from: private */
    public static final int Out = 8;
    /* access modifiers changed from: private */
    public static final int Previous = 2;
    /* access modifiers changed from: private */
    public static final int Right = 4;
    /* access modifiers changed from: private */
    public static final int Up = 5;
    private final int value;

    public /* synthetic */ HISPj7KHQ7(int i) {
        this.value = i;
    }

    public static final boolean OyIbF7L6XB(int i, int i2) {
        return i == i2;
    }

    public final /* synthetic */ int OooO00o() {
        return this.value;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof HISPj7KHQ7) && this.value == ((HISPj7KHQ7) obj).value;
    }

    public final int hashCode() {
        return Integer.hashCode(this.value);
    }

    public final String toString() {
        int i = this.value;
        return OyIbF7L6XB(i, Next) ? "Next" : OyIbF7L6XB(i, Previous) ? "Previous" : OyIbF7L6XB(i, Left) ? "Left" : OyIbF7L6XB(i, Right) ? "Right" : OyIbF7L6XB(i, Up) ? "Up" : OyIbF7L6XB(i, Down) ? "Down" : OyIbF7L6XB(i, In) ? "In" : OyIbF7L6XB(i, Out) ? "Out" : "Invalid FocusDirection";
    }
}
