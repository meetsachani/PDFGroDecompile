package oOOO0O0O.o00o0oOO;

import androidx.work.impl.WorkDatabase;
import java.util.Iterator;
import java.util.UUID;
import oOOO0O0O.o00o0Oo.C2808OooO0Oo;
import oOOO0O0O.o00o0Oo.OooOOO0;
import oOOO0O0O.o00o0oO.C2901OooO0oo;

/* renamed from: oOOO0O0O.o00o0oOO.Wja3o2vx62  reason: case insensitive filesystem */
public final class C2938Wja3o2vx62 extends C2916DxDJysLV5r {
    public final /* synthetic */ OooOOO0 o0000OO;
    public final /* synthetic */ int o0000OO0 = 1;
    public final /* synthetic */ Object o0000OOO;

    public C2938Wja3o2vx62(OooOOO0 oooOOO0, UUID uuid) {
        this.o0000OO = oooOOO0;
        this.o0000OOO = uuid;
    }

    /* JADX INFO: finally extract failed */
    public final void eyd3OXAZgV() {
        switch (this.o0000OO0) {
            case 0:
                OooOOO0 oooOOO0 = this.o0000OO;
                WorkDatabase o00Ooo = oooOOO0.o00Ooo();
                o00Ooo.R7N8DF4OVS();
                try {
                    C2916DxDJysLV5r.HISPj7KHQ7(oooOOO0, ((UUID) this.o0000OOO).toString());
                    o00Ooo.OooOo0();
                    o00Ooo.OooO00o();
                    C2808OooO0Oo.Wja3o2vx62(oooOOO0.OoooooO(), oooOOO0.o00Ooo(), oooOOO0.o00O0O());
                    return;
                } catch (Throwable th) {
                    o00Ooo.OooO00o();
                    throw th;
                }
            default:
                OooOOO0 oooOOO02 = this.o0000OO;
                WorkDatabase o00Ooo2 = oooOOO02.o00Ooo();
                o00Ooo2.R7N8DF4OVS();
                try {
                    Iterator it2 = ((C2901OooO0oo) o00Ooo2.OooOoo0()).OooO00o((String) this.o0000OOO).iterator();
                    while (it2.hasNext()) {
                        C2916DxDJysLV5r.HISPj7KHQ7(oooOOO02, (String) it2.next());
                    }
                    o00Ooo2.OooOo0();
                    o00Ooo2.OooO00o();
                    C2808OooO0Oo.Wja3o2vx62(oooOOO02.OoooooO(), oooOOO02.o00Ooo(), oooOOO02.o00O0O());
                    return;
                } catch (Throwable th2) {
                    o00Ooo2.OooO00o();
                    throw th2;
                }
        }
    }

    public C2938Wja3o2vx62(OooOOO0 oooOOO0) {
        this.o0000OO = oooOOO0;
        this.o0000OOO = "offline_ping_sender_work";
    }
}
