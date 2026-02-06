package oOOO0O0O.oOOOOooO;

import java.util.List;
import oOOO0O0O.oOo000Oo.C9741cWbN6pumKk;

/* renamed from: oOOO0O0O.oOOOOooO.o0000oO  reason: case insensitive filesystem */
public final class C9533o0000oO extends o00000O0 {
    public final /* synthetic */ int HISPj7KHQ7;
    public final /* synthetic */ o0000O0 Wja3o2vx62;
    public final /* synthetic */ C9741cWbN6pumKk eyd3OXAZgV;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C9533o0000oO(o0000O0 o0000o0, C9741cWbN6pumKk cwbn6pumkk, C9741cWbN6pumKk cwbn6pumkk2, int i) {
        super(cwbn6pumkk);
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = o0000o0;
        this.eyd3OXAZgV = cwbn6pumkk2;
    }

    public final void Wja3o2vx62(Object obj) {
        switch (this.HISPj7KHQ7) {
            case 0:
                List list = (List) obj;
                ((o0000O) this.Wja3o2vx62.requestStorage).DxDJysLV5r(list);
                C9741cWbN6pumKk cwbn6pumkk = this.eyd3OXAZgV;
                if (cwbn6pumkk != null) {
                    cwbn6pumkk.Wja3o2vx62(list);
                    return;
                }
                return;
            default:
                C9538o0ooOO0 o0oooo0 = (C9538o0ooOO0) obj;
                boolean cWbN6pumKk = o0oooo0 == null ? false : o0oooo0.cWbN6pumKk();
                C9741cWbN6pumKk cwbn6pumkk2 = this.eyd3OXAZgV;
                if (cWbN6pumKk) {
                    o0000O0.Wja3o2vx62(this.Wja3o2vx62, o0oooo0.Wja3o2vx62(), cwbn6pumkk2);
                    return;
                } else {
                    o0000O0.eyd3OXAZgV(cwbn6pumkk2);
                    return;
                }
        }
    }
}
