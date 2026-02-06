package oOOO0O0O.o000Oooo;

import android.os.Build;
import android.view.DisplayCutout;
import java.util.Objects;
import oOOO0O0O.o000OOo0.HISPj7KHQ7;
import oOOO0O0O.o000Oo00.eyd3OXAZgV;

/* renamed from: oOOO0O0O.o000Oooo.OooO  reason: case insensitive filesystem */
public final class C1510OooO {
    private final DisplayCutout mDisplayCutout;

    public C1510OooO(DisplayCutout displayCutout) {
        this.mDisplayCutout = displayCutout;
    }

    public final eyd3OXAZgV BsUTWEAMAI() {
        return Build.VERSION.SDK_INT >= 30 ? eyd3OXAZgV.eyd3OXAZgV(HISPj7KHQ7.cWbN6pumKk(this.mDisplayCutout)) : eyd3OXAZgV.BsUTWEAMAI;
    }

    public final int DxDJysLV5r() {
        return this.mDisplayCutout.getSafeInsetTop();
    }

    public final int HISPj7KHQ7() {
        return this.mDisplayCutout.getSafeInsetBottom();
    }

    public final int Wja3o2vx62() {
        return this.mDisplayCutout.getSafeInsetLeft();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1510OooO.class != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.mDisplayCutout, ((C1510OooO) obj).mDisplayCutout);
    }

    public final int eyd3OXAZgV() {
        return this.mDisplayCutout.getSafeInsetRight();
    }

    public final int hashCode() {
        DisplayCutout displayCutout = this.mDisplayCutout;
        if (displayCutout == null) {
            return 0;
        }
        return displayCutout.hashCode();
    }

    public final String toString() {
        return "DisplayCutoutCompat{" + this.mDisplayCutout + "}";
    }
}
