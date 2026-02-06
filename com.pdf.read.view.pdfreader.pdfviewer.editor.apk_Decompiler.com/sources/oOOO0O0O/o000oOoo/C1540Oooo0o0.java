package oOOO0O0O.o000Oooo;

import android.text.TextUtils;
import android.view.View;

/* renamed from: oOOO0O0O.o000Oooo.Oooo0o0  reason: case insensitive filesystem */
public final class C1540Oooo0o0 extends C1541Oooo0oO {
    public final /* synthetic */ int HISPj7KHQ7;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1540Oooo0o0(int i, Class cls, int i2, int i3, int i4) {
        super(i, cls, i2, i3);
        this.HISPj7KHQ7 = i4;
    }

    public final boolean BsUTWEAMAI(Object obj, Object obj2) {
        switch (this.HISPj7KHQ7) {
            case 0:
                Boolean bool = (Boolean) obj;
                Boolean bool2 = (Boolean) obj2;
                boolean z = false;
                if ((bool != null && bool.booleanValue()) == (bool2 != null && bool2.booleanValue())) {
                    z = true;
                }
                return !z;
            case 1:
                return !TextUtils.equals((CharSequence) obj, (CharSequence) obj2);
            case 2:
                return !TextUtils.equals((CharSequence) obj, (CharSequence) obj2);
            default:
                Boolean bool3 = (Boolean) obj;
                Boolean bool4 = (Boolean) obj2;
                boolean z2 = false;
                if ((bool3 != null && bool3.booleanValue()) == (bool4 != null && bool4.booleanValue())) {
                    z2 = true;
                }
                return !z2;
        }
    }

    public final Object HISPj7KHQ7(View view) {
        switch (this.HISPj7KHQ7) {
            case 0:
                return Boolean.valueOf(C1547OoooOO0.eyd3OXAZgV(view));
            case 1:
                return C1547OoooOO0.HISPj7KHQ7(view);
            case 2:
                return C1548OoooOOO.HISPj7KHQ7(view);
            default:
                return Boolean.valueOf(C1547OoooOO0.Wja3o2vx62(view));
        }
    }

    public final void Wja3o2vx62(View view, Object obj) {
        switch (this.HISPj7KHQ7) {
            case 0:
                C1547OoooOO0.R7N8DF4OVS(view, ((Boolean) obj).booleanValue());
                return;
            case 1:
                C1547OoooOO0.BsUTWEAMAI(view, (CharSequence) obj);
                return;
            case 2:
                C1548OoooOOO.eyd3OXAZgV(view, (CharSequence) obj);
                return;
            default:
                C1547OoooOO0.DxDJysLV5r(view, ((Boolean) obj).booleanValue());
                return;
        }
    }
}
