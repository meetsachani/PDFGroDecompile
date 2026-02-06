package oOOO0O0O.oOo0000O;

import oOOO0O0O.o0oo0OoO.C6600OooOo00;
import oOOO0O0O.oO00ooOo.C7551HISPj7KHQ7;
import oOOO0O0O.oO00ooOo.C7614Wja3o2vx62;
import oOOO0O0O.oO00ooOo.C7616eyd3OXAZgV;
import oOOO0O0O.oO00ooOo.C7622o0000oO;
import oOOO0O0O.oO00ooOo.o00000O;
import oOOO0O0O.oO00ooOo.o00000O0;
import oOOO0O0O.oO00ooOo.o00000OO;

public final class o00O00 extends o00000O0 {
    public final /* synthetic */ o00O00O HISPj7KHQ7;
    private o00000O0 delegateListener;

    public o00O00(o00O00O o00o00o, o00000O0 o00000o0) {
        this.HISPj7KHQ7 = o00o00o;
        this.delegateListener = o00000o0;
    }

    public final void HISPj7KHQ7(C7622o0000oO o0000oo) {
        this.delegateListener.HISPj7KHQ7(o0000oo);
        this.HISPj7KHQ7.syncContext.execute(new C6600OooOo00((Object) this, 25));
    }

    public final void Wja3o2vx62(o00000OO o00000oo) {
        C7616eyd3OXAZgV Wja3o2vx62 = o00000oo.Wja3o2vx62();
        C7614Wja3o2vx62 wja3o2vx62 = o00O00O.HISPj7KHQ7;
        if (Wja3o2vx62.Wja3o2vx62(wja3o2vx62) == null) {
            o00000O0 o00000o0 = this.delegateListener;
            o00000O DxDJysLV5r = o00000oo.DxDJysLV5r();
            C7616eyd3OXAZgV Wja3o2vx622 = o00000oo.Wja3o2vx62();
            Wja3o2vx622.getClass();
            C7551HISPj7KHQ7 hISPj7KHQ7 = new C7551HISPj7KHQ7(Wja3o2vx622);
            hISPj7KHQ7.eyd3OXAZgV(wja3o2vx62, new o00O000o(this.HISPj7KHQ7));
            DxDJysLV5r.eyd3OXAZgV(hISPj7KHQ7.HISPj7KHQ7());
            o00000o0.Wja3o2vx62(DxDJysLV5r.HISPj7KHQ7());
            return;
        }
        throw new IllegalStateException("RetryingNameResolver can only be used once to wrap a NameResolver");
    }
}
