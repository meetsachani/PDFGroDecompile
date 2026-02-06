package oOOO0O0O.oOo000Oo;

import oOOO0O0O.oOO0OO0O.Wja3o2vx62;
import oOOO0O0O.oOOOOo0o.C9290Oooo0oO;
import oOOO0O0O.oOOOOo0o.C9300eyd3OXAZgV;
import oOOO0O0O.oOOOOo0o.R7N8DF4OVS;

/* renamed from: oOOO0O0O.oOo000Oo.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C9736BsUTWEAMAI implements R7N8DF4OVS {
    public static final Wja3o2vx62 o0000OO0 = new Wja3o2vx62(17);
    private final C9741cWbN6pumKk mCallback;
    private final C9737DxDJysLV5r mExtractor;

    public C9736BsUTWEAMAI(C9741cWbN6pumKk cwbn6pumkk) {
        this(cwbn6pumkk, o0000OO0);
    }

    public final void OooO0o0(C9300eyd3OXAZgV eyd3oxazgv, C9290Oooo0oO oooo0oO) {
        if (this.mCallback == null) {
            return;
        }
        if (oooo0oO.eyd3OXAZgV()) {
            this.mCallback.Wja3o2vx62(this.mExtractor.extract(oooo0oO.HISPj7KHQ7()));
        } else {
            this.mCallback.HISPj7KHQ7(C9742eyd3OXAZgV.Wja3o2vx62(oooo0oO));
        }
    }

    public final void OooO0oO(C9300eyd3OXAZgV eyd3oxazgv, Throwable th) {
        C9741cWbN6pumKk cwbn6pumkk = this.mCallback;
        if (cwbn6pumkk != null) {
            cwbn6pumkk.HISPj7KHQ7(C9742eyd3OXAZgV.eyd3OXAZgV(th));
        }
    }

    public C9736BsUTWEAMAI(C9741cWbN6pumKk cwbn6pumkk, C9737DxDJysLV5r dxDJysLV5r) {
        this.mCallback = cwbn6pumkk;
        this.mExtractor = dxDJysLV5r;
    }
}
