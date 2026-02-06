package oOOO0O0O.o000oo0o;

import android.text.TextUtils;

/* renamed from: oOOO0O0O.o000oo0o.OooOOOo  reason: case insensitive filesystem */
public final class C1775OooOOOo implements OooOOOO {
    private final String mExclusion;

    public C1775OooOOOo(String str) {
        this.mExclusion = str;
    }

    public final boolean HISPj7KHQ7(CharSequence charSequence, int i, int i2, C1788OooOooo oooOooo) {
        if (!TextUtils.equals(charSequence.subSequence(i, i2), this.mExclusion)) {
            return true;
        }
        oooOooo.cWbN6pumKk();
        return false;
    }

    public final Object Wja3o2vx62() {
        return this;
    }
}
