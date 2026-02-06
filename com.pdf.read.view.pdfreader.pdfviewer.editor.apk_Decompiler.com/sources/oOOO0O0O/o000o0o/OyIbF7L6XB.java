package oOOO0O0O.o000O0o;

public final class OyIbF7L6XB {
    /* access modifiers changed from: private */
    public static final int Content = 3;
    /* access modifiers changed from: private */
    public static final int ContentOrLtr = 4;
    /* access modifiers changed from: private */
    public static final int ContentOrRtl = 5;
    /* access modifiers changed from: private */
    public static final int Ltr = 1;
    /* access modifiers changed from: private */
    public static final int Rtl = 2;
    private final int value;

    public /* synthetic */ OyIbF7L6XB(int i) {
        this.value = i;
    }

    public static final boolean R7N8DF4OVS(int i, int i2) {
        return i == i2;
    }

    public final /* synthetic */ int cWbN6pumKk() {
        return this.value;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof OyIbF7L6XB) && this.value == ((OyIbF7L6XB) obj).value;
    }

    public final int hashCode() {
        return Integer.hashCode(this.value);
    }

    public final String toString() {
        int i = this.value;
        return R7N8DF4OVS(i, Ltr) ? "Ltr" : R7N8DF4OVS(i, Rtl) ? "Rtl" : R7N8DF4OVS(i, Content) ? "Content" : R7N8DF4OVS(i, ContentOrLtr) ? "ContentOrLtr" : R7N8DF4OVS(i, ContentOrRtl) ? "ContentOrRtl" : "Invalid";
    }
}
