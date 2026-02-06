package oOOO0O0O.o000O0o;

public final class cWbN6pumKk {
    /* access modifiers changed from: private */
    public static final int Center = 3;
    /* access modifiers changed from: private */
    public static final int End = 6;
    /* access modifiers changed from: private */
    public static final int Justify = 4;
    /* access modifiers changed from: private */
    public static final int Left = 1;
    /* access modifiers changed from: private */
    public static final int Right = 2;
    /* access modifiers changed from: private */
    public static final int Start = 5;
    private final int value;

    public /* synthetic */ cWbN6pumKk(int i) {
        this.value = i;
    }

    public static final boolean cWbN6pumKk(int i, int i2) {
        return i == i2;
    }

    public final /* synthetic */ int SJowARcXwM() {
        return this.value;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof cWbN6pumKk) && this.value == ((cWbN6pumKk) obj).value;
    }

    public final int hashCode() {
        return Integer.hashCode(this.value);
    }

    public final String toString() {
        int i = this.value;
        return cWbN6pumKk(i, Left) ? "Left" : cWbN6pumKk(i, Right) ? "Right" : cWbN6pumKk(i, Center) ? "Center" : cWbN6pumKk(i, Justify) ? "Justify" : cWbN6pumKk(i, Start) ? "Start" : cWbN6pumKk(i, End) ? "End" : "Invalid";
    }
}
