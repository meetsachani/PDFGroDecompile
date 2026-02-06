package oOOO0O0O.o0000oo0;

/* renamed from: oOOO0O0O.o0000oo0.OyIbF7L6XB  reason: case insensitive filesystem */
public final class C1388OyIbF7L6XB {
    /* access modifiers changed from: private */
    public static final int Default = 1;
    /* access modifiers changed from: private */
    public static final int Done = 7;
    /* access modifiers changed from: private */
    public static final int Go = 2;
    /* access modifiers changed from: private */
    public static final int Next = 6;
    /* access modifiers changed from: private */
    public static final int None = 0;
    /* access modifiers changed from: private */
    public static final int Previous = 5;
    /* access modifiers changed from: private */
    public static final int Search = 3;
    /* access modifiers changed from: private */
    public static final int Send = 4;
    private final int value;

    public /* synthetic */ C1388OyIbF7L6XB(int i) {
        this.value = i;
    }

    public static String OooO00o(int i) {
        return OyIbF7L6XB(i, None) ? "None" : OyIbF7L6XB(i, Default) ? "Default" : OyIbF7L6XB(i, Go) ? "Go" : OyIbF7L6XB(i, Search) ? "Search" : OyIbF7L6XB(i, Send) ? "Send" : OyIbF7L6XB(i, Previous) ? "Previous" : OyIbF7L6XB(i, Next) ? "Next" : OyIbF7L6XB(i, Done) ? "Done" : "Invalid";
    }

    public static final boolean OyIbF7L6XB(int i, int i2) {
        return i == i2;
    }

    public final /* synthetic */ int OooO0O0() {
        return this.value;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C1388OyIbF7L6XB) && this.value == ((C1388OyIbF7L6XB) obj).value;
    }

    public final int hashCode() {
        return Integer.hashCode(this.value);
    }

    public final String toString() {
        return OooO00o(this.value);
    }
}
