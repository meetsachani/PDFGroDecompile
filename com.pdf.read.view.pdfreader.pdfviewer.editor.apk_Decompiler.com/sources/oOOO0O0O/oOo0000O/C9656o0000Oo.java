package oOOO0O0O.oOo0000O;

import io.grpc.internal.OooO00o;
import java.util.concurrent.Executor;
import oOOO0O0O.oO00ooOo.C7553OooO00o;
import oOOO0O0O.oO00ooOo.C7558OooO0o0;
import oOOO0O0O.oO00ooOo.C7611OyIbF7L6XB;
import oOOO0O0O.oO00ooOo.o000OOo;

/* renamed from: oOOO0O0O.oOo0000O.o0000Oo  reason: case insensitive filesystem */
public final class C9656o0000Oo extends C7553OooO00o {
    public final /* synthetic */ C9661o0000o0 HISPj7KHQ7;

    public C9656o0000Oo(C9661o0000o0 o0000o0) {
        this.HISPj7KHQ7 = o0000o0;
    }

    public final C7558OooO0o0 OyIbF7L6XB(o000OOo o000ooo, C7611OyIbF7L6XB oyIbF7L6XB) {
        C9661o0000o0 o0000o0 = this.HISPj7KHQ7;
        Executor OooO = OooO00o.OooO(o0000o0.HISPj7KHQ7, oyIbF7L6XB);
        OooO00o oooO00o = o0000o0.HISPj7KHQ7;
        C9617OooOoo oooOoo = new C9617OooOoo(o000ooo, OooO, oyIbF7L6XB, oooO00o.transportProvider, oooO00o.terminated ? null : oooO00o.transportFactory.Oooo(), oooO00o.channelCallTracer);
        oooOoo.OooOO0o(oooO00o.fullStreamDecompression);
        oooOoo.OooOO0O(oooO00o.decompressorRegistry);
        oooOoo.OooOO0(oooO00o.compressorRegistry);
        return oooOoo;
    }

    public final String SJowARcXwM() {
        return this.HISPj7KHQ7.authority;
    }
}
