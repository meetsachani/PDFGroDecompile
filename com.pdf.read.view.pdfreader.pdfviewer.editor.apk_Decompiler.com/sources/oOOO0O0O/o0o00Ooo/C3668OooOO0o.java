package oOOO0O0O.o0O00Ooo;

import android.content.Context;
import android.content.res.Resources;
import oOOO0O0O.o0O00oO0.cWbN6pumKk;
import oOOO0O0O.o0O0OO0.DxDJysLV5r;
import oOOO0O0O.o0OoO00O.C4731SJowARcXwM;

/* renamed from: oOOO0O0O.o0O00Ooo.OooOO0o  reason: case insensitive filesystem */
public final class C3668OooOO0o implements C3681OooOooO {
    private final Context context;
    private final OooOO0O resourceOpener;

    public C3668OooOO0o(Context context2, OooOO0O oooOO0O) {
        this.context = context2.getApplicationContext();
        this.resourceOpener = oooOO0O;
    }

    public final /* bridge */ /* synthetic */ boolean HISPj7KHQ7(Object obj) {
        Integer num = (Integer) obj;
        return true;
    }

    public final C3679OooOoo Wja3o2vx62(Object obj, int i, int i2, C4731SJowARcXwM sJowARcXwM) {
        Integer num = (Integer) obj;
        Resources.Theme theme = (Resources.Theme) sJowARcXwM.eyd3OXAZgV(cWbN6pumKk.HISPj7KHQ7);
        return new C3679OooOoo(new DxDJysLV5r(num), new C3667OooOO0(theme, theme != null ? theme.getResources() : this.context.getResources(), this.resourceOpener, num.intValue()));
    }
}
