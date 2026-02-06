package oOOO0O0O.oOo00Oo0;

import com.ping.comed.collect.ImmutableList;

/* renamed from: oOOO0O0O.oOo00Oo0.OooO0oO  reason: case insensitive filesystem */
public final class C9769OooO0oO extends C9814Wja3o2vx62 {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ int o0000OO0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C9769OooO0oO(ImmutableList immutableList, int i, int i2) {
        super(i, i2);
        this.o0000OO0 = 2;
        this.o0000OO = immutableList;
    }

    public final Object HISPj7KHQ7(int i) {
        switch (this.o0000OO0) {
            case 0:
                return new OooO0o(this, i);
            case 1:
                return new C9770OooO0oo(this, i);
            default:
                return ((ImmutableList) this.o0000OO).get(i);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C9769OooO0oO(Object obj, int i, int i2) {
        super(i, 0);
        this.o0000OO0 = i2;
        this.o0000OO = obj;
    }
}
