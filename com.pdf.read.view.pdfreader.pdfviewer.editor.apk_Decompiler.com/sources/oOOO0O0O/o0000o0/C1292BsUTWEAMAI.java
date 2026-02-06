package oOOO0O0O.o0000o0;

/* renamed from: oOOO0O0O.o0000o0.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C1292BsUTWEAMAI {
    /* access modifiers changed from: private */
    public static final int Button = 0;
    /* access modifiers changed from: private */
    public static final int Checkbox = 1;
    /* access modifiers changed from: private */
    public static final int Image = 5;
    /* access modifiers changed from: private */
    public static final int RadioButton = 3;
    /* access modifiers changed from: private */
    public static final int Switch = 2;
    /* access modifiers changed from: private */
    public static final int Tab = 4;
    private final int value;

    public /* synthetic */ C1292BsUTWEAMAI(int i) {
        this.value = i;
    }

    public static final boolean cWbN6pumKk(int i, int i2) {
        return i == i2;
    }

    public final /* synthetic */ int SJowARcXwM() {
        return this.value;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C1292BsUTWEAMAI) && this.value == ((C1292BsUTWEAMAI) obj).value;
    }

    public final int hashCode() {
        return Integer.hashCode(this.value);
    }

    public final String toString() {
        int i = this.value;
        return cWbN6pumKk(i, Button) ? "Button" : cWbN6pumKk(i, Checkbox) ? "Checkbox" : cWbN6pumKk(i, Switch) ? "Switch" : cWbN6pumKk(i, RadioButton) ? "RadioButton" : cWbN6pumKk(i, Tab) ? "Tab" : cWbN6pumKk(i, Image) ? "Image" : "Unknown";
    }
}
