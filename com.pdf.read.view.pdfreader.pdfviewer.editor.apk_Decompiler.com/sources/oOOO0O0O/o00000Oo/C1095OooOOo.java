package oOOO0O0O.o00000Oo;

/* renamed from: oOOO0O0O.o00000Oo.OooOOo  reason: case insensitive filesystem */
public final class C1095OooOOo {
    /* access modifiers changed from: private */
    public static final int Alpha8 = 1;
    /* access modifiers changed from: private */
    public static final int Argb8888 = 0;
    /* access modifiers changed from: private */
    public static final int F16 = 3;
    /* access modifiers changed from: private */
    public static final int Gpu = 4;
    /* access modifiers changed from: private */
    public static final int Rgb565 = 2;
    private final int value;

    public /* synthetic */ C1095OooOOo(int i) {
        this.value = i;
    }

    public static boolean R7N8DF4OVS(int i, Object obj) {
        return (obj instanceof C1095OooOOo) && i == ((C1095OooOOo) obj).value;
    }

    public static final boolean cWbN6pumKk(int i, int i2) {
        return i == i2;
    }

    public final /* synthetic */ int SJowARcXwM() {
        return this.value;
    }

    public final boolean equals(Object obj) {
        return R7N8DF4OVS(this.value, obj);
    }

    public final int hashCode() {
        return Integer.hashCode(this.value);
    }

    public final String toString() {
        int i = this.value;
        return cWbN6pumKk(i, Argb8888) ? "Argb8888" : cWbN6pumKk(i, Alpha8) ? "Alpha8" : cWbN6pumKk(i, Rgb565) ? "Rgb565" : cWbN6pumKk(i, F16) ? "F16" : cWbN6pumKk(i, Gpu) ? "Gpu" : "Unknown";
    }
}
