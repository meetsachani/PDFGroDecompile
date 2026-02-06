package oOOO0O0O.o0000o0;

/* renamed from: oOOO0O0O.o0000o0.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C1297eyd3OXAZgV {
    /* access modifiers changed from: private */
    public static final int Assertive = 1;
    /* access modifiers changed from: private */
    public static final int Polite = 0;
    private final int value;

    public /* synthetic */ C1297eyd3OXAZgV(int i) {
        this.value = i;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C1297eyd3OXAZgV) && this.value == ((C1297eyd3OXAZgV) obj).value;
    }

    public final /* synthetic */ int eyd3OXAZgV() {
        return this.value;
    }

    public final int hashCode() {
        return Integer.hashCode(this.value);
    }

    public final String toString() {
        int i = this.value;
        return i == Polite ? "Polite" : i == Assertive ? "Assertive" : "Unknown";
    }
}
