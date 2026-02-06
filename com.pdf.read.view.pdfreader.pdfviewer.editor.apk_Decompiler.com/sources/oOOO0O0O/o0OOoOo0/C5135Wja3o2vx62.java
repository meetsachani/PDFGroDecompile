package oOOO0O0O.o0OoOoO0;

import android.graphics.Typeface;
import com.google.android.material.internal.Wja3o2vx62;
import oOOO0O0O.o0OO.SJowARcXwM;

/* renamed from: oOOO0O0O.o0OoOoO0.Wja3o2vx62  reason: case insensitive filesystem */
public final class C5135Wja3o2vx62 extends C5134SJowARcXwM {
    private final C5132HISPj7KHQ7 applyFont;
    private boolean cancelled;
    private final Typeface fallbackFont;

    public C5135Wja3o2vx62(SJowARcXwM sJowARcXwM, Typeface typeface) {
        this.fallbackFont = typeface;
        this.applyFont = sJowARcXwM;
    }

    public final void HISPj7KHQ7(int i) {
        Typeface typeface = this.fallbackFont;
        if (!this.cancelled) {
            Wja3o2vx62 wja3o2vx62 = (Wja3o2vx62) ((SJowARcXwM) this.applyFont).o0000OO;
            if (wja3o2vx62.OooOO0o(typeface)) {
                wja3o2vx62.OooO0o(false);
            }
        }
    }

    public final void Wja3o2vx62(Typeface typeface, boolean z) {
        if (!this.cancelled) {
            Wja3o2vx62 wja3o2vx62 = (Wja3o2vx62) ((SJowARcXwM) this.applyFont).o0000OO;
            if (wja3o2vx62.OooOO0o(typeface)) {
                wja3o2vx62.OooO0o(false);
            }
        }
    }

    public final void eyd3OXAZgV() {
        this.cancelled = true;
    }
}
