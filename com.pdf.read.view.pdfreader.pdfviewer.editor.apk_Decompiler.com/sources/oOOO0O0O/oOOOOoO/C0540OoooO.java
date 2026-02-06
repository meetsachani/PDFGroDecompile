package oOOO0O0O.OooOooo;

import android.database.DataSetObserver;
import com.google.android.material.tabs.TabLayout;
import oOOO0O0O.OoooO0.C0738o00oO0o;

/* renamed from: oOOO0O0O.OooOooo.OoooO  reason: case insensitive filesystem */
public final class C0540OoooO extends DataSetObserver {
    public final /* synthetic */ int HISPj7KHQ7;
    public final /* synthetic */ Object Wja3o2vx62;

    public /* synthetic */ C0540OoooO(Object obj, int i) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = obj;
    }

    public final void onChanged() {
        switch (this.HISPj7KHQ7) {
            case 0:
                C0545OoooOOO ooooOOO = (C0545OoooOOO) this.Wja3o2vx62;
                if (ooooOOO.DxDJysLV5r.isShowing()) {
                    ooooOOO.OooOO0();
                    return;
                }
                return;
            case 1:
                C0738o00oO0o o00oo0o = (C0738o00oO0o) this.Wja3o2vx62;
                if (o00oo0o.o0000Oo0.isShowing()) {
                    o00oo0o.show();
                    return;
                }
                return;
            default:
                ((TabLayout) this.Wja3o2vx62).OooO0oO();
                return;
        }
    }

    public final void onInvalidated() {
        switch (this.HISPj7KHQ7) {
            case 0:
                ((C0545OoooOOO) this.Wja3o2vx62).dismiss();
                return;
            case 1:
                ((C0738o00oO0o) this.Wja3o2vx62).dismiss();
                return;
            default:
                ((TabLayout) this.Wja3o2vx62).OooO0oO();
                return;
        }
    }
}
