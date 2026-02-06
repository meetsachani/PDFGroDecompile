package oOOO0O0O.oOo0000O;

import io.grpc.internal.OooO00o;
import java.util.concurrent.Executor;
import oOOO0O0O.oO0.BsUTWEAMAI;
import oOOO0O0O.oO0.DxDJysLV5r;
import oOOO0O0O.oO00ooOo.C7553OooO00o;
import oOOO0O0O.oO00ooOo.C7556OooO0Oo;
import oOOO0O0O.oO00ooOo.C7557OooO0o;
import oOOO0O0O.oO00ooOo.C7558OooO0o0;
import oOOO0O0O.oO00ooOo.C7573OooOo00;
import oOOO0O0O.oO00ooOo.C7581OooOooO;
import oOOO0O0O.oO00ooOo.C7583Oooo;
import oOOO0O0O.oO00ooOo.C7594OoooO00;
import oOOO0O0O.oO00ooOo.C7611OyIbF7L6XB;
import oOOO0O0O.oO00ooOo.C7615cWbN6pumKk;
import oOOO0O0O.oO00ooOo.C7622o0000oO;
import oOOO0O0O.oO00ooOo.o000OOo;
import oOOO0O0O.oO00ooOo.o0OO00O;

public final class o0000OO extends C7581OooOooO {
    private final Executor callExecutor;
    private C7611OyIbF7L6XB callOptions;
    private final C7553OooO00o channel;
    private final C7594OoooO00 configSelector;
    /* access modifiers changed from: private */
    public final C7573OooOo00 context;
    private C7558OooO0o0 delegate;
    private final o000OOo method;

    public o0000OO(C7594OoooO00 ooooO00, C7553OooO00o oooO00o, Executor executor, o000OOo o000ooo, C7611OyIbF7L6XB oyIbF7L6XB) {
        this.configSelector = ooooO00;
        this.channel = oooO00o;
        this.method = o000ooo;
        executor = oyIbF7L6XB.BsUTWEAMAI() != null ? oyIbF7L6XB.BsUTWEAMAI() : executor;
        this.callExecutor = executor;
        C7615cWbN6pumKk OooO0O0 = C7611OyIbF7L6XB.OooO0O0(oyIbF7L6XB);
        OooO0O0.Wja3o2vx62 = executor;
        this.callOptions = new C7611OyIbF7L6XB(OooO0O0);
        this.context = C7573OooOo00.Wja3o2vx62();
    }

    public final void BsUTWEAMAI(C7556OooO0Oo oooO0Oo, o0OO00O o0oo00o) {
        new C9687o000Oooo(this.method, o0oo00o, this.callOptions);
        C7583Oooo HISPj7KHQ7 = this.configSelector.HISPj7KHQ7();
        C7622o0000oO Wja3o2vx62 = HISPj7KHQ7.Wja3o2vx62();
        if (!Wja3o2vx62.OooO00o()) {
            this.callExecutor.execute(new C9631OoooO0(this, oooO0Oo, oo000o.OyIbF7L6XB(Wja3o2vx62)));
            this.delegate = OooO00o.NOOP_CALL;
            return;
        }
        o000O000 BsUTWEAMAI = ((C9671o000O0o) HISPj7KHQ7.HISPj7KHQ7()).BsUTWEAMAI(this.method);
        if (BsUTWEAMAI != null) {
            this.callOptions = this.callOptions.OooO0OO(o000O000.cWbN6pumKk, BsUTWEAMAI);
        }
        C7557OooO0o oooO0o = HISPj7KHQ7.HISPj7KHQ7;
        if (oooO0o != null) {
            this.delegate = new DxDJysLV5r((BsUTWEAMAI) oooO0o, this.channel.OyIbF7L6XB(this.method, this.callOptions));
        } else {
            this.delegate = this.channel.OyIbF7L6XB(this.method, this.callOptions);
        }
        this.delegate.BsUTWEAMAI(oooO0Oo, o0oo00o);
    }

    public final void HISPj7KHQ7(String str, Throwable th) {
        C7558OooO0o0 oooO0o0 = this.delegate;
        if (oooO0o0 != null) {
            oooO0o0.HISPj7KHQ7(str, th);
        }
    }

    public final C7558OooO0o0 R7N8DF4OVS() {
        return this.delegate;
    }
}
