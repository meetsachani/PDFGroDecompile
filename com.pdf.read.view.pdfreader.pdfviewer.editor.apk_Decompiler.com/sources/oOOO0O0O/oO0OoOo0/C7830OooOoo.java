package oOOO0O0O.oO0OOOo0;

import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;

/* renamed from: oOOO0O0O.oO0OOOo0.OooOoo  reason: case insensitive filesystem */
public abstract class C7830OooOoo {
    private final boolean isSingleton;
    final /* synthetic */ C7846OoooO0O this$0;

    public C7830OooOoo(C7846OoooO0O ooooO0O, boolean z) {
        this.this$0 = ooooO0O;
        this.isSingleton = z;
    }

    public abstract Object create();

    public final boolean isSingleton() {
        return this.isSingleton;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7830OooOoo(C7846OoooO0O ooooO0O, boolean z, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(ooooO0O, (i & 1) != 0 ? true : z);
    }
}
