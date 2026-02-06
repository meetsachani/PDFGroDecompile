package oOOO0O0O.oOOOOoo;

import java.io.IOException;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO00ooO.C7543eyd3OXAZgV;
import oOOO0O0O.oO00ooOO.C7545DxDJysLV5r;
import oOOO0O0O.oOOOOo0o.C9290Oooo0oO;

/* renamed from: oOOO0O0O.oOOOOoo.o00Oo0  reason: case insensitive filesystem */
public final class C9447o00Oo0 implements C9385eyd3OXAZgV {
    private final C9317DxDJysLV5r accessService;
    private final C9354Oooo00o identityManager;

    public C9447o00Oo0(C9354Oooo00o oooo00o, C9317DxDJysLV5r dxDJysLV5r) {
        this.identityManager = oooo00o;
        this.accessService = dxDJysLV5r;
    }

    /* JADX WARNING: type inference failed for: r2v2, types: [oOOO0O0O.oOOOOoo.OooO0Oo, java.lang.Object] */
    public final void HISPj7KHQ7(C9380OyIbF7L6XB oyIbF7L6XB) {
        C9290Oooo0oO oooo0oO;
        C7543eyd3OXAZgV.Wja3o2vx62("ZendeskAccessProvider", "Requesting an access token for anonymous identity.", new Object[0]);
        try {
            ? obj = new Object();
            obj.HISPj7KHQ7(new C9320OooO00o(oyIbF7L6XB, ((C9388o00000o0) this.identityManager).eyd3OXAZgV()));
            oooo0oO = this.accessService.HISPj7KHQ7(obj).execute();
        } catch (IOException e) {
            C7543eyd3OXAZgV.eyd3OXAZgV("ZendeskAccessProvider", e.getMessage(), e, new Object[0]);
            oooo0oO = null;
        }
        if (oooo0oO != null && oooo0oO.HISPj7KHQ7() != null) {
            C2371HISPj7KHQ7.OooOo00(oooo0oO.HISPj7KHQ7());
            throw null;
        }
    }

    /* JADX WARNING: type inference failed for: r2v2, types: [oOOO0O0O.oOOOOoo.OooO0Oo, java.lang.Object] */
    public final void Wja3o2vx62(C9355Oooo0O0 oooo0O0) {
        C9290Oooo0oO oooo0oO;
        C7543eyd3OXAZgV.Wja3o2vx62("ZendeskAccessProvider", "Requesting an access token for jwt identity.", new Object[0]);
        if (C7545DxDJysLV5r.eyd3OXAZgV(oooo0O0.HISPj7KHQ7())) {
            C7543eyd3OXAZgV.DxDJysLV5r("ZendeskAccessProvider", "The jwt user identifier is null or empty. We cannot proceed to get an access token", new Object[0]);
            return;
        }
        try {
            ? obj = new Object();
            obj.HISPj7KHQ7(oooo0O0);
            oooo0oO = this.accessService.Wja3o2vx62(obj).execute();
        } catch (IOException e) {
            C7543eyd3OXAZgV.eyd3OXAZgV("ZendeskAccessProvider", e.getMessage(), e, new Object[0]);
            oooo0oO = null;
        }
        if (oooo0oO != null && oooo0oO.HISPj7KHQ7() != null) {
            C2371HISPj7KHQ7.OooOo00(oooo0oO.HISPj7KHQ7());
            throw null;
        }
    }
}
