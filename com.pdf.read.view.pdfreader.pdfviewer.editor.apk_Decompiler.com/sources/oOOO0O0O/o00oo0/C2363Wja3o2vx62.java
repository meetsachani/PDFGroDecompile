package oOOO0O0O.o00Oo0;

import androidx.core.app.NotificationCompat;
import oOOO0O0O.o00000OO.eyd3OXAZgV;
import oOOO0O0O.o0000Oo0.o00O0O;
import oOOO0O0O.o000OO.C1415OooO0oO;
import oOOO0O0O.o000OO.OooO0O0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00Oo0.Wja3o2vx62  reason: case insensitive filesystem */
public final class C2363Wja3o2vx62 {
    private int clicks;
    private C1415OooO0oO prevClick;
    private final o00O0O viewConfiguration;

    public C2363Wja3o2vx62(o00O0O o00o0o) {
        C8255OooO0o0.OooOOO0(o00o0o, "viewConfiguration");
        this.viewConfiguration = o00o0o;
    }

    public final int HISPj7KHQ7() {
        return this.clicks;
    }

    public final void Wja3o2vx62(OooO0O0 oooO0O0) {
        C8255OooO0o0.OooOOO0(oooO0O0, NotificationCompat.CATEGORY_EVENT);
        C1415OooO0oO oooO0oO = this.prevClick;
        C1415OooO0oO oooO0oO2 = (C1415OooO0oO) oooO0O0.Wja3o2vx62().get(0);
        if (oooO0oO != null) {
            C8255OooO0o0.OooOOO0(oooO0oO2, "newClick");
            if (oooO0oO2.OooO0O0() - oooO0oO.OooO0O0() < this.viewConfiguration.HISPj7KHQ7() && ((double) eyd3OXAZgV.BsUTWEAMAI(eyd3OXAZgV.SJowARcXwM(oooO0oO2.BsUTWEAMAI(), oooO0oO.BsUTWEAMAI()))) < 100.0d) {
                this.clicks++;
                this.prevClick = oooO0oO2;
            }
        }
        this.clicks = 1;
        this.prevClick = oooO0oO2;
    }
}
