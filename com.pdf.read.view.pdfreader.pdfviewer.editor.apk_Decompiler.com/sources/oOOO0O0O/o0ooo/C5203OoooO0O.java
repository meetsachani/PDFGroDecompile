package oOOO0O0O.o0Ooo;

import java.util.Iterator;

/* renamed from: oOOO0O0O.o0Ooo.OoooO0O  reason: case insensitive filesystem */
public final class C5203OoooO0O extends C5200OoooO {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ int o0000OO0 = 0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C5203OoooO0O(Iterable iterable, Iterable iterable2) {
        super(iterable);
        this.o0000OO = iterable2;
    }

    public final Iterator iterator() {
        switch (this.o0000OO0) {
            case 0:
                return ((Iterable) this.o0000OO).iterator();
            default:
                return new o00000(new C5176OooOO0o(this, ((Iterable[]) this.o0000OO).length, 1));
        }
    }

    public C5203OoooO0O(Iterable[] iterableArr) {
        this.o0000OO = iterableArr;
    }
}
