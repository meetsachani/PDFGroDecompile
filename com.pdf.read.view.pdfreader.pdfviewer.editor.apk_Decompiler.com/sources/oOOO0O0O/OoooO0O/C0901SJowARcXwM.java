package oOOO0O0O.Ooooo0o;

import androidx.compose.foundation.gestures.Orientation;
import com.ironsource.d9;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o000000o.OyIbF7L6XB;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

/* renamed from: oOOO0O0O.Ooooo0o.SJowARcXwM  reason: case insensitive filesystem */
public abstract class C0901SJowARcXwM {
    private static final OooO0O0 HorizontalScrollableClipModifier;
    private static final float MaxSupportedElevation = ((float) 30);
    private static final OooO0O0 VerticalScrollableClipModifier;

    static {
        OyIbF7L6XB oyIbF7L6XB = OyIbF7L6XB.o0000OO0;
        HorizontalScrollableClipModifier = C8368OooOo0o.OooOOoo(oyIbF7L6XB, new C0893OooOO0o(1));
        VerticalScrollableClipModifier = C8368OooOo0o.OooOOoo(oyIbF7L6XB, new C0893OooOO0o(2));
    }

    public static final OooO0O0 HISPj7KHQ7(OooO0O0 oooO0O0, Orientation orientation) {
        C8255OooO0o0.OooOOO0(oooO0O0, "<this>");
        C8255OooO0o0.OooOOO0(orientation, d9.h.n);
        return oooO0O0.OoooO0O(orientation == Orientation.Vertical ? VerticalScrollableClipModifier : HorizontalScrollableClipModifier);
    }

    public static final float Wja3o2vx62() {
        return MaxSupportedElevation;
    }
}
