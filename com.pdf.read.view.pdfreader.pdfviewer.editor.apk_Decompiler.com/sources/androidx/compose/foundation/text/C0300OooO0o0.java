package androidx.compose.foundation.text;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.runtime.BsUTWEAMAI;
import androidx.compose.runtime.saveable.HISPj7KHQ7;
import com.ironsource.d9;
import oOOO0O0O.o00000OO.DxDJysLV5r;
import oOOO0O0O.o0000o0O.OooOOO0;
import oOOO0O0O.o000OOo.C1439BsUTWEAMAI;
import oOOO0O0O.o00oO0o.C3031Oooo00o;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: androidx.compose.foundation.text.OooO0o0  reason: case insensitive filesystem */
public final class C0300OooO0o0 {
    /* access modifiers changed from: private */
    public static final C1439BsUTWEAMAI Saver = HISPj7KHQ7.HISPj7KHQ7(TextFieldScrollerPosition$Companion$Saver$1.INSTANCE, TextFieldScrollerPosition$Companion$Saver$2.INSTANCE);
    private final C3036Oooo0oO maximum$delegate;
    private final C3036Oooo0oO offset$delegate;
    private final C3036Oooo0oO orientation$delegate;
    private DxDJysLV5r previousCursorRect = DxDJysLV5r.Zero;
    private long previousSelection = OooOOO0.Zero;

    public C0300OooO0o0(Orientation orientation, float f) {
        C8255OooO0o0.OooOOO0(orientation, "initialOrientation");
        Float valueOf = Float.valueOf(f);
        C3031Oooo00o oooo00o = C3031Oooo00o.o0000Oo;
        this.offset$delegate = BsUTWEAMAI.cWbN6pumKk(valueOf, oooo00o);
        this.maximum$delegate = BsUTWEAMAI.cWbN6pumKk(Float.valueOf(0.0f), oooo00o);
        this.orientation$delegate = BsUTWEAMAI.cWbN6pumKk(orientation, oooo00o);
    }

    public final Orientation BsUTWEAMAI() {
        return (Orientation) this.orientation$delegate.getValue();
    }

    public final int DxDJysLV5r(long j) {
        int i = OooOOO0.HISPj7KHQ7;
        int i2 = (int) (j >> 32);
        long j2 = this.previousSelection;
        if (i2 != ((int) (j2 >> 32))) {
            return i2;
        }
        int i3 = (int) (j & 4294967295L);
        return i3 != ((int) (4294967295L & j2)) ? i3 : OooOOO0.BsUTWEAMAI(j);
    }

    public final void R7N8DF4OVS(float f) {
        this.offset$delegate.setValue(Float.valueOf(f));
    }

    public final void SJowARcXwM(Orientation orientation, DxDJysLV5r dxDJysLV5r, int i, int i2) {
        int i3;
        C8255OooO0o0.OooOOO0(orientation, d9.h.n);
        float f = (float) (i2 - i);
        this.maximum$delegate.setValue(Float.valueOf(f));
        if (!(dxDJysLV5r.OyIbF7L6XB() == this.previousCursorRect.OyIbF7L6XB() && dxDJysLV5r.OooO0O0() == this.previousCursorRect.OooO0O0())) {
            boolean z = orientation == Orientation.Vertical;
            float OooO0O0 = z ? dxDJysLV5r.OooO0O0() : dxDJysLV5r.OyIbF7L6XB();
            float DxDJysLV5r = z ? dxDJysLV5r.DxDJysLV5r() : dxDJysLV5r.OooO00o();
            float eyd3OXAZgV = eyd3OXAZgV();
            float f2 = (float) i;
            float f3 = eyd3OXAZgV + f2;
            R7N8DF4OVS(eyd3OXAZgV() + ((DxDJysLV5r <= f3 && (OooO0O0 >= eyd3OXAZgV || DxDJysLV5r - OooO0O0 <= f2)) ? (i3 >= 0 || DxDJysLV5r - OooO0O0 > f2) ? 0.0f : OooO0O0 - eyd3OXAZgV : DxDJysLV5r - f3));
            this.previousCursorRect = dxDJysLV5r;
        }
        R7N8DF4OVS(C6676OooO0o.Oooo(eyd3OXAZgV(), 0.0f, f));
    }

    public final float Wja3o2vx62() {
        return ((Number) this.maximum$delegate.getValue()).floatValue();
    }

    public final void cWbN6pumKk(long j) {
        this.previousSelection = j;
    }

    public final float eyd3OXAZgV() {
        return ((Number) this.offset$delegate.getValue()).floatValue();
    }
}
