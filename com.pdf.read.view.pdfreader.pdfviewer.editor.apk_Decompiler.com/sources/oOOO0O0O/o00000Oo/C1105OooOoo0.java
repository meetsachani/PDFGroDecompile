package oOOO0O0O.o00000Oo;

/* renamed from: oOOO0O0O.o00000Oo.OooOoo0  reason: case insensitive filesystem */
public final class C1105OooOoo0 {
    /* access modifiers changed from: private */
    public static final int EvenOdd = 1;
    /* access modifiers changed from: private */
    public static final int NonZero = 0;
    private final int value;

    public /* synthetic */ C1105OooOoo0(int i) {
        this.value = i;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C1105OooOoo0) && this.value == ((C1105OooOoo0) obj).value;
    }

    public final /* synthetic */ int eyd3OXAZgV() {
        return this.value;
    }

    public final int hashCode() {
        return Integer.hashCode(this.value);
    }

    public final String toString() {
        int i = this.value;
        return i == NonZero ? "NonZero" : i == EvenOdd ? "EvenOdd" : "Unknown";
    }
}
