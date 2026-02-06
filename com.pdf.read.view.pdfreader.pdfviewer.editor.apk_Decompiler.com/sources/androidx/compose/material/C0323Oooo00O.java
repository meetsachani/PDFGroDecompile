package androidx.compose.material;

import androidx.compose.foundation.C0290OooO0Oo;
import java.util.ArrayList;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.HISPj7KHQ7;
import oOOO0O0O.o000Ooo.C1491Wja3o2vx62;
import oOOO0O0O.o00Ooo.C2614o0OoOo0;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

/* renamed from: androidx.compose.material.Oooo00O  reason: case insensitive filesystem */
public final class C0323Oooo00O {
    private final C8365OooOo0 coroutineScope;
    /* access modifiers changed from: private */
    public final C0290OooO0Oo scrollState;
    private Integer selectedTab;

    public C0323Oooo00O(C0290OooO0Oo oooO0Oo, C8365OooOo0 oooOo0) {
        C8255OooO0o0.OooOOO0(oooO0Oo, "scrollState");
        C8255OooO0o0.OooOOO0(oooOo0, "coroutineScope");
        this.scrollState = oooO0Oo;
        this.coroutineScope = oooOo0;
    }

    public final void Wja3o2vx62(C1491Wja3o2vx62 wja3o2vx62, int i, ArrayList arrayList, int i2) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "density");
        Integer num = this.selectedTab;
        if (num == null || num.intValue() != i2) {
            this.selectedTab = Integer.valueOf(i2);
            C2614o0OoOo0 o0oooo0 = (C2614o0OoOo0) OooOO0.o0000O00(i2, arrayList);
            if (o0oooo0 != null) {
                int OooOo00 = wja3o2vx62.OooOo00(((C2614o0OoOo0) OooOO0.o000OO(arrayList)).Wja3o2vx62()) + i;
                int SJowARcXwM = OooOo00 - this.scrollState.SJowARcXwM();
                int OooOo002 = wja3o2vx62.OooOo00(o0oooo0.HISPj7KHQ7()) - ((SJowARcXwM / 2) - (wja3o2vx62.OooOo00(o0oooo0.eyd3OXAZgV()) / 2));
                int i3 = OooOo00 - SJowARcXwM;
                if (i3 < 0) {
                    i3 = 0;
                }
                int OoooO00 = C6676OooO0o.OoooO00(OooOo002, 0, i3);
                if (this.scrollState.OyIbF7L6XB() != OoooO00) {
                    HISPj7KHQ7.SJowARcXwM(this.coroutineScope, (C9869SJowARcXwM) null, (CoroutineStart) null, new ScrollableTabData$onLaidOut$1$1(this, OoooO00, (C9872eyd3OXAZgV<? super ScrollableTabData$onLaidOut$1$1>) null), 3);
                }
            }
        }
    }
}
