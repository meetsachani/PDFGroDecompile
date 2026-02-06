package oOOO0O0O.oO0Oo0o0;

import oOOO0O0O.oO0OOo0.C7865OyIbF7L6XB;
import oOOO0O0O.oO0OOo0.C7867SJowARcXwM;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;
import oOOO0O0O.oO0Oo00.C7895DxDJysLV5r;
import oOOO0O0O.oO0Oo00.C7896HISPj7KHQ7;
import oOOO0O0O.oO0Ooo.C7984HISPj7KHQ7;

/* renamed from: oOOO0O0O.oO0Oo0o0.OooO0o0  reason: case insensitive filesystem */
public final class C7926OooO0o0 extends C7984HISPj7KHQ7 {
    public final /* synthetic */ int o0000Oo;
    public final Object o0000OoO;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7926OooO0o0(C7896HISPj7KHQ7 hISPj7KHQ7, Object obj, int i) {
        super(hISPj7KHQ7);
        this.o0000Oo = i;
        this.o0000OoO = obj;
    }

    public final void onNext(Object obj) {
        switch (this.o0000Oo) {
            case 0:
                if (!tryOnNext(obj)) {
                    this.o0000OO.request(1);
                    return;
                }
                return;
            default:
                if (!this.o0000OOo) {
                    int i = this.o0000Oo0;
                    C7896HISPj7KHQ7 hISPj7KHQ7 = this.o0000OO0;
                    if (i != 0) {
                        hISPj7KHQ7.onNext((Object) null);
                        return;
                    }
                    try {
                        Object apply = ((C7867SJowARcXwM) this.o0000OoO).apply(obj);
                        C7880Wja3o2vx62.Wja3o2vx62(apply, "The mapper function returned a null value.");
                        hISPj7KHQ7.onNext(apply);
                        return;
                    } catch (Throwable th) {
                        HISPj7KHQ7(th);
                        return;
                    }
                } else {
                    return;
                }
        }
    }

    public final Object poll() {
        switch (this.o0000Oo) {
            case 0:
                C7895DxDJysLV5r dxDJysLV5r = this.o0000OOO;
                while (true) {
                    Object poll = dxDJysLV5r.poll();
                    if (poll == null) {
                        return null;
                    }
                    if (((C7865OyIbF7L6XB) this.o0000OoO).test(poll)) {
                        return poll;
                    }
                    if (this.o0000Oo0 == 2) {
                        dxDJysLV5r.request(1);
                    }
                }
            default:
                Object poll2 = this.o0000OOO.poll();
                if (poll2 == null) {
                    return null;
                }
                Object apply = ((C7867SJowARcXwM) this.o0000OoO).apply(poll2);
                C7880Wja3o2vx62.Wja3o2vx62(apply, "The mapper function returned a null value.");
                return apply;
        }
    }

    public final boolean tryOnNext(Object obj) {
        switch (this.o0000Oo) {
            case 0:
                if (this.o0000OOo) {
                    return false;
                }
                int i = this.o0000Oo0;
                C7896HISPj7KHQ7 hISPj7KHQ7 = this.o0000OO0;
                if (i != 0) {
                    return hISPj7KHQ7.tryOnNext((Object) null);
                }
                try {
                    if (!((C7865OyIbF7L6XB) this.o0000OoO).test(obj) || !hISPj7KHQ7.tryOnNext(obj)) {
                        return false;
                    }
                } catch (Throwable th) {
                    HISPj7KHQ7(th);
                }
                return true;
            default:
                if (this.o0000OOo) {
                    return false;
                }
                try {
                    Object apply = ((C7867SJowARcXwM) this.o0000OoO).apply(obj);
                    C7880Wja3o2vx62.Wja3o2vx62(apply, "The mapper function returned a null value.");
                    return this.o0000OO0.tryOnNext(apply);
                } catch (Throwable th2) {
                    HISPj7KHQ7(th2);
                    return true;
                }
        }
    }
}
