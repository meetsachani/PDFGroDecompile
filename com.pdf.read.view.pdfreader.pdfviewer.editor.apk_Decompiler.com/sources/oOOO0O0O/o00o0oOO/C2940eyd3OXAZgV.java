package oOOO0O0O.o00o0oOO;

import androidx.work.impl.WorkDatabase;
import java.util.Iterator;
import oOOO0O0O.o00o0Oo.C2808OooO0Oo;
import oOOO0O0O.o00o0Oo.OooOOO0;
import oOOO0O0O.o00o0oO.C2901OooO0oo;

/* renamed from: oOOO0O0O.o00o0oOO.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C2940eyd3OXAZgV extends C2916DxDJysLV5r {
    public final /* synthetic */ String o0000OO;
    public final /* synthetic */ OooOOO0 o0000OO0;
    public final /* synthetic */ boolean o0000OOO = false;

    public C2940eyd3OXAZgV(OooOOO0 oooOOO0, String str) {
        this.o0000OO0 = oooOOO0;
        this.o0000OO = str;
    }

    public final void eyd3OXAZgV() {
        OooOOO0 oooOOO0 = this.o0000OO0;
        WorkDatabase o00Ooo = oooOOO0.o00Ooo();
        o00Ooo.R7N8DF4OVS();
        try {
            Iterator it2 = ((C2901OooO0oo) o00Ooo.OooOoo0()).OyIbF7L6XB(this.o0000OO).iterator();
            while (it2.hasNext()) {
                C2916DxDJysLV5r.HISPj7KHQ7(oooOOO0, (String) it2.next());
            }
            o00Ooo.OooOo0();
            o00Ooo.OooO00o();
            if (this.o0000OOO) {
                C2808OooO0Oo.Wja3o2vx62(oooOOO0.OoooooO(), oooOOO0.o00Ooo(), oooOOO0.o00O0O());
            }
        } catch (Throwable th) {
            o00Ooo.OooO00o();
            throw th;
        }
    }
}
