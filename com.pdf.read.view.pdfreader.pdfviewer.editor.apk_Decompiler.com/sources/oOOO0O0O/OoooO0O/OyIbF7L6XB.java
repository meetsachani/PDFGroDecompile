package oOOO0O0O.OooOo0O;

import android.view.WindowInsets;

public final class OyIbF7L6XB {
    private final Object mInsets;

    public OyIbF7L6XB(Object obj) {
        this.mInsets = obj;
    }

    public static Object R7N8DF4OVS(OyIbF7L6XB oyIbF7L6XB) {
        if (oyIbF7L6XB == null) {
            return null;
        }
        return oyIbF7L6XB.mInsets;
    }

    public final OyIbF7L6XB BsUTWEAMAI(int i, int i2, int i3, int i4) {
        return new OyIbF7L6XB(((WindowInsets) this.mInsets).replaceSystemWindowInsets(i, i2, i3, i4));
    }

    public final int DxDJysLV5r() {
        return ((WindowInsets) this.mInsets).getSystemWindowInsetTop();
    }

    public final int HISPj7KHQ7() {
        return ((WindowInsets) this.mInsets).getSystemWindowInsetBottom();
    }

    public final int Wja3o2vx62() {
        return ((WindowInsets) this.mInsets).getSystemWindowInsetLeft();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || OyIbF7L6XB.class != obj.getClass()) {
            return false;
        }
        Object obj2 = this.mInsets;
        Object obj3 = ((OyIbF7L6XB) obj).mInsets;
        return obj2 == null ? obj3 == null : obj2.equals(obj3);
    }

    public final int eyd3OXAZgV() {
        return ((WindowInsets) this.mInsets).getSystemWindowInsetRight();
    }

    public final int hashCode() {
        Object obj = this.mInsets;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }
}
