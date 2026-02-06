package oOOO0O0O.o0000oo;

/* renamed from: oOOO0O0O.o0000oo.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C1364HISPj7KHQ7 {
    /* access modifiers changed from: private */
    public static final int Keyboard = 2;
    /* access modifiers changed from: private */
    public static final int Touch = 1;
    private final int value;

    public /* synthetic */ C1364HISPj7KHQ7(int i) {
        this.value = i;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C1364HISPj7KHQ7) && this.value == ((C1364HISPj7KHQ7) obj).value;
    }

    public final /* synthetic */ int eyd3OXAZgV() {
        return this.value;
    }

    public final int hashCode() {
        return Integer.hashCode(this.value);
    }

    public final String toString() {
        int i = this.value;
        return i == Touch ? "Touch" : i == Keyboard ? "Keyboard" : "Error";
    }
}
