package oOOO0O0O.o00Ooo;

/* renamed from: oOOO0O0O.o00Ooo.Oooo00O  reason: case insensitive filesystem */
public final class C2576Oooo00O {
    /* access modifiers changed from: private */
    public static final int Center = 0;
    /* access modifiers changed from: private */
    public static final int End = 1;
    private final int value;

    public /* synthetic */ C2576Oooo00O(int i) {
        this.value = i;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C2576Oooo00O) && this.value == ((C2576Oooo00O) obj).value;
    }

    public final int hashCode() {
        return Integer.hashCode(this.value);
    }

    public final String toString() {
        return this.value == Center ? "FabPosition.Center" : "FabPosition.End";
    }
}
