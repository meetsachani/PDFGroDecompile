package oOOO0O0O.o000Oooo;

import android.view.DisplayCutout;
import android.view.View;
import android.view.WindowInsets;
import java.util.Objects;

/* renamed from: oOOO0O0O.o000Oooo.o0ooOO0  reason: case insensitive filesystem */
public class C1572o0ooOO0 extends o00oO0O {
    public C1572o0ooOO0(oo0o0Oo oo0o0oo, WindowInsets windowInsets) {
        super(oo0o0oo, windowInsets);
    }

    public C1510OooO BsUTWEAMAI() {
        DisplayCutout displayCutout = this.eyd3OXAZgV.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new C1510OooO(displayCutout);
    }

    public oo0o0Oo HISPj7KHQ7() {
        return oo0o0Oo.OooOOO((View) null, this.eyd3OXAZgV.consumeDisplayCutout());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1572o0ooOO0)) {
            return false;
        }
        C1572o0ooOO0 o0oooo0 = (C1572o0ooOO0) obj;
        return Objects.equals(this.eyd3OXAZgV, o0oooo0.eyd3OXAZgV) && Objects.equals(this.DxDJysLV5r, o0oooo0.DxDJysLV5r);
    }

    public int hashCode() {
        return this.eyd3OXAZgV.hashCode();
    }
}
