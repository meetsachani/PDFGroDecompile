package oOOO0O0O.oO00ooo0;

import io.grpc.internal.OooO00o;
import oOOO0O0O.oO00ooOo.C7593OoooO0;
import oOOO0O0O.oOo0000O.C9663o0000o0o;
import oOOO0O0O.oOo0000O.o00000O;
import oOOO0O0O.oOo0000O.o0OOO0o;

/* renamed from: oOOO0O0O.oO00ooo0.OooO0Oo  reason: case insensitive filesystem */
public final class C7647OooO0Oo extends o0OOO0o {
    public final /* synthetic */ int HISPj7KHQ7;
    public final /* synthetic */ C7593OoooO0 Wja3o2vx62;

    public /* synthetic */ C7647OooO0Oo(C7593OoooO0 ooooO0, int i) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = ooooO0;
    }

    public final void Wja3o2vx62() {
        switch (this.HISPj7KHQ7) {
            case 0:
                ((OooO0o) this.Wja3o2vx62).listener.SJowARcXwM(true);
                return;
            case 1:
                o00000O o00000o = (o00000O) this.Wja3o2vx62;
                ((C9663o0000o0o) o00000o.callback).Wja3o2vx62.OooO00o.Wja3o2vx62.BsUTWEAMAI(o00000o, true);
                return;
            default:
                ((OooO00o) this.Wja3o2vx62).OooooO0();
                return;
        }
    }

    public final void eyd3OXAZgV() {
        switch (this.HISPj7KHQ7) {
            case 0:
                ((OooO0o) this.Wja3o2vx62).listener.SJowARcXwM(false);
                return;
            case 1:
                o00000O o00000o = (o00000O) this.Wja3o2vx62;
                ((C9663o0000o0o) o00000o.callback).Wja3o2vx62.OooO00o.Wja3o2vx62.BsUTWEAMAI(o00000o, false);
                return;
            default:
                OooO00o oooO00o = (OooO00o) this.Wja3o2vx62;
                if (!oooO00o.shutdown.get()) {
                    oooO00o.Oooooo0();
                    return;
                }
                return;
        }
    }
}
