package oOOO0O0O.oOo0000O;

import io.grpc.internal.OooO00o;
import oOOO0O0O.o0OOO0O0.Wja3o2vx62;
import oOOO0O0O.oO00ooOo.C7558OooO0o0;
import oOOO0O0O.oO00ooOo.C7562OooOO0O;
import oOOO0O0O.oO00ooOo.C7572OooOo0;
import oOOO0O0O.oO00ooOo.C7573OooOo00;
import oOOO0O0O.oO00ooOo.C7611OyIbF7L6XB;
import oOOO0O0O.oO00ooOo.C7613SJowARcXwM;
import oOOO0O0O.oO00ooOo.o000OOo;

/* renamed from: oOOO0O0O.oOo0000O.o0000OoO  reason: case insensitive filesystem */
public final class C9658o0000OoO extends C9630OoooO {
    public final /* synthetic */ C9661o0000o0 DxDJysLV5r;
    public final C7573OooOo00 HISPj7KHQ7;
    public final o000OOo Wja3o2vx62;
    private final long callCreationTime = System.nanoTime();
    public final C7611OyIbF7L6XB eyd3OXAZgV;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public C9658o0000OoO(oOOO0O0O.oOo0000O.C9661o0000o0 r4, oOOO0O0O.oO00ooOo.C7573OooOo00 r5, oOOO0O0O.oO00ooOo.o000OOo r6, oOOO0O0O.oO00ooOo.C7611OyIbF7L6XB r7) {
        /*
            r3 = this;
            r3.DxDJysLV5r = r4
            io.grpc.internal.OooO00o r0 = r4.HISPj7KHQ7
            java.util.concurrent.Executor r0 = io.grpc.internal.OooO00o.OooO(r0, r7)
            io.grpc.internal.OooO00o r4 = r4.HISPj7KHQ7
            oOOO0O0O.oOo0000O.o0000o0O r1 = r4.scheduledExecutor
            oOOO0O0O.oO00ooOo.OooOo0o r2 = r7.DxDJysLV5r()
            r3.<init>(r0, r1, r2)
            r3.HISPj7KHQ7 = r5
            r3.Wja3o2vx62 = r6
            r3.eyd3OXAZgV = r7
            oOOO0O0O.oO00ooOo.OooOo0O r4 = r4.ticker
            oOOO0O0O.oO00ooOo.OooOo0 r4 = (oOOO0O0O.oO00ooOo.C7572OooOo0) r4
            r4.getClass()
            long r4 = java.lang.System.nanoTime()
            r3.callCreationTime = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oOo0000O.C9658o0000OoO.<init>(oOOO0O0O.oOo0000O.o0000o0, oOOO0O0O.oO00ooOo.OooOo00, oOOO0O0O.oO00ooOo.o000OOo, oOOO0O0O.oO00ooOo.OyIbF7L6XB):void");
    }

    /* JADX INFO: finally extract failed */
    public final void OooO0OO() {
        C7611OyIbF7L6XB oyIbF7L6XB = this.eyd3OXAZgV;
        C9661o0000o0 o0000o0 = this.DxDJysLV5r;
        C7573OooOo00 oooOo00 = this.HISPj7KHQ7;
        C7573OooOo00 HISPj7KHQ72 = oooOo00.HISPj7KHQ7();
        try {
            C7613SJowARcXwM sJowARcXwM = C7562OooOO0O.HISPj7KHQ7;
            ((C7572OooOo0) o0000o0.HISPj7KHQ7.ticker).getClass();
            C7558OooO0o0 OooO0OO = o0000o0.OooO0OO(this.Wja3o2vx62, oyIbF7L6XB.OooO0OO(sJowARcXwM, Long.valueOf(System.nanoTime() - this.callCreationTime)));
            oooOo00.eyd3OXAZgV(HISPj7KHQ72);
            OooOo OooO0O0 = OooO0O0(OooO0OO);
            OooO00o oooO00o = o0000o0.HISPj7KHQ7;
            if (OooO0O0 == null) {
                oooO00o.HISPj7KHQ7.execute(new Wja3o2vx62(this, 21));
            } else {
                OooO00o.OooO(oooO00o, oyIbF7L6XB).execute(new oo0o0Oo(3, this, OooO0O0));
            }
        } catch (Throwable th) {
            oooOo00.eyd3OXAZgV(HISPj7KHQ72);
            throw th;
        }
    }
}
