package oOOO0O0O.o0OoOO0o;

import android.graphics.Typeface;
import com.google.android.material.chip.Chip;
import oOOO0O0O.o0OoOo00.C5114OooOOO;
import oOOO0O0O.o0OoOo00.C5115OooOOO0;
import oOOO0O0O.o0OoOoO0.C5134SJowARcXwM;

/* renamed from: oOOO0O0O.o0OoOO0o.Wja3o2vx62  reason: case insensitive filesystem */
public final class C5037Wja3o2vx62 extends C5134SJowARcXwM {
    public final /* synthetic */ int HISPj7KHQ7;
    public final /* synthetic */ Object Wja3o2vx62;

    public /* synthetic */ C5037Wja3o2vx62(Object obj, int i) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = obj;
    }

    private final void eyd3OXAZgV(int i) {
    }

    public final void HISPj7KHQ7(int i) {
        switch (this.HISPj7KHQ7) {
            case 0:
                return;
            default:
                C5114OooOOO oooOOO = (C5114OooOOO) this.Wja3o2vx62;
                oooOOO.textSizeDirty = true;
                C5115OooOOO0 oooOOO0 = (C5115OooOOO0) oooOOO.delegate.get();
                if (oooOOO0 != null) {
                    oooOOO0.HISPj7KHQ7();
                    return;
                }
                return;
        }
    }

    public final void Wja3o2vx62(Typeface typeface, boolean z) {
        switch (this.HISPj7KHQ7) {
            case 0:
                Chip chip = (Chip) this.Wja3o2vx62;
                chip.setText(chip.chipDrawable.o000Oo00() ? chip.chipDrawable.o0OoOo0() : chip.getText());
                chip.requestLayout();
                chip.invalidate();
                return;
            default:
                if (!z) {
                    C5114OooOOO oooOOO = (C5114OooOOO) this.Wja3o2vx62;
                    oooOOO.textSizeDirty = true;
                    C5115OooOOO0 oooOOO0 = (C5115OooOOO0) oooOOO.delegate.get();
                    if (oooOOO0 != null) {
                        oooOOO0.HISPj7KHQ7();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
