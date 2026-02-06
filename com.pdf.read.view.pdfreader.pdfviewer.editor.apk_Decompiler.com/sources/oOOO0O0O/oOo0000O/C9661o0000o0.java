package oOOO0O0O.oOo0000O;

import io.grpc.internal.OooO00o;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0OOO0O0.Wja3o2vx62;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO00ooOo.C7553OooO00o;
import oOOO0O0O.oO00ooOo.C7558OooO0o0;
import oOOO0O0O.oO00ooOo.C7573OooOo00;
import oOOO0O0O.oO00ooOo.C7594OoooO00;
import oOOO0O0O.oO00ooOo.C7611OyIbF7L6XB;
import oOOO0O0O.oO00ooOo.o000OOo;

/* renamed from: oOOO0O0O.oOo0000O.o0000o0  reason: case insensitive filesystem */
public final class C9661o0000o0 extends C7553OooO00o {
    public final /* synthetic */ OooO00o HISPj7KHQ7;
    /* access modifiers changed from: private */
    public final String authority;
    private final C7553OooO00o clientCallImplChannel = new C9656o0000Oo(this);
    /* access modifiers changed from: private */
    public final AtomicReference<C7594OoooO00> configSelector = new AtomicReference<>(OooO00o.INITIAL_PENDING_SELECTOR);

    public C9661o0000o0(OooO00o oooO00o, String str) {
        this.HISPj7KHQ7 = oooO00o;
        C5505OooOOO0.OoooO0O(str, "authority");
        this.authority = str;
    }

    public final C7558OooO0o0 OooO0OO(o000OOo o000ooo, C7611OyIbF7L6XB oyIbF7L6XB) {
        C7594OoooO00 ooooO00 = this.configSelector.get();
        if (ooooO00 == null) {
            return this.clientCallImplChannel.OyIbF7L6XB(o000ooo, oyIbF7L6XB);
        }
        if (!(ooooO00 instanceof C9681o000OoO)) {
            return new o0000OO(ooooO00, this.clientCallImplChannel, this.HISPj7KHQ7.executor, o000ooo, oyIbF7L6XB);
        }
        o000O000 BsUTWEAMAI = ((C9681o000OoO) ooooO00).Wja3o2vx62.BsUTWEAMAI(o000ooo);
        if (BsUTWEAMAI != null) {
            oyIbF7L6XB = oyIbF7L6XB.OooO0OO(o000O000.cWbN6pumKk, BsUTWEAMAI);
        }
        return this.clientCallImplChannel.OyIbF7L6XB(o000ooo, oyIbF7L6XB);
    }

    public final void OooO0Oo() {
        if (this.configSelector.get() == OooO00o.INITIAL_PENDING_SELECTOR) {
            OooO0o0((C7594OoooO00) null);
        }
    }

    public final void OooO0o0(C7594OoooO00 ooooO00) {
        C7594OoooO00 ooooO002 = this.configSelector.get();
        this.configSelector.set(ooooO00);
        if (ooooO002 == OooO00o.INITIAL_PENDING_SELECTOR) {
            OooO00o oooO00o = this.HISPj7KHQ7;
            if (oooO00o.pendingCalls != null) {
                for (C9658o0000OoO OooO0OO : oooO00o.pendingCalls) {
                    OooO0OO.OooO0OO();
                }
            }
        }
    }

    public final C7558OooO0o0 OyIbF7L6XB(o000OOo o000ooo, C7611OyIbF7L6XB oyIbF7L6XB) {
        if (this.configSelector.get() != OooO00o.INITIAL_PENDING_SELECTOR) {
            return OooO0OO(o000ooo, oyIbF7L6XB);
        }
        OooO00o oooO00o = this.HISPj7KHQ7;
        oooO00o.HISPj7KHQ7.execute(new Wja3o2vx62(this, 20));
        if (this.configSelector.get() != OooO00o.INITIAL_PENDING_SELECTOR) {
            return OooO0OO(o000ooo, oyIbF7L6XB);
        }
        if (oooO00o.shutdown.get()) {
            return new C9632OoooO00(2);
        }
        C9658o0000OoO o0000ooo = new C9658o0000OoO(this, C7573OooOo00.Wja3o2vx62(), o000ooo, oyIbF7L6XB);
        oooO00o.HISPj7KHQ7.execute(new oo0o0Oo(2, this, o0000ooo));
        return o0000ooo;
    }

    public final String SJowARcXwM() {
        return this.authority;
    }
}
