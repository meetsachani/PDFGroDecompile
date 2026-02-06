package oOOO0O0O.oOOOOooO;

import java.io.Serializable;
import java.util.Locale;
import oOOO0O0O.oOo000Oo.C9741cWbN6pumKk;
import zendesk.support.Article;
import zendesk.support.AttachmentType;

/* renamed from: oOOO0O0O.oOOOOooO.o00000Oo  reason: case insensitive filesystem */
public final class C9524o00000Oo extends o00000O0 {
    public final /* synthetic */ Serializable BsUTWEAMAI;
    public final /* synthetic */ Serializable DxDJysLV5r;
    public final /* synthetic */ int HISPj7KHQ7;
    public final /* synthetic */ C9526o00000oO Wja3o2vx62;
    public final /* synthetic */ C9741cWbN6pumKk eyd3OXAZgV;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C9524o00000Oo(C9526o00000oO o00000oo, C9741cWbN6pumKk cwbn6pumkk, C9741cWbN6pumKk cwbn6pumkk2, Serializable serializable, Serializable serializable2, int i) {
        super(cwbn6pumkk);
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = o00000oo;
        this.eyd3OXAZgV = cwbn6pumkk2;
        this.DxDJysLV5r = serializable;
        this.BsUTWEAMAI = serializable2;
    }

    public final void Wja3o2vx62(Object obj) {
        C9538o0ooOO0 o0oooo0 = (C9538o0ooOO0) obj;
        switch (this.HISPj7KHQ7) {
            case 0:
                C9526o00000oO o00000oo = this.Wja3o2vx62;
                o00000oo.getClass();
                C9741cWbN6pumKk cwbn6pumkk = this.eyd3OXAZgV;
                if (!C9526o00000oO.cWbN6pumKk(cwbn6pumkk, o0oooo0)) {
                    o00000oo.helpCenterService.Wja3o2vx62(C9526o00000oO.BsUTWEAMAI(o0oooo0), (Long) this.DxDJysLV5r, (AttachmentType) this.BsUTWEAMAI, cwbn6pumkk);
                    return;
                }
                return;
            default:
                C9526o00000oO o00000oo2 = this.Wja3o2vx62;
                o00000oo2.getClass();
                C9741cWbN6pumKk cwbn6pumkk2 = this.eyd3OXAZgV;
                if (!C9526o00000oO.cWbN6pumKk(cwbn6pumkk2, o0oooo0)) {
                    C9483OooOoO0 oooOoO0 = new C9483OooOoO0(((o0000) o00000oo2.helpCenterSessionCache).HISPj7KHQ7(), ((o0000) o00000oo2.helpCenterSessionCache).Wja3o2vx62());
                    o00000oo2.helpCenterService.eyd3OXAZgV(((Article) this.DxDJysLV5r).getId(), (Locale) this.BsUTWEAMAI, oooOoO0, new C9525o00000o0(this, cwbn6pumkk2, 0));
                    return;
                }
                return;
        }
    }
}
