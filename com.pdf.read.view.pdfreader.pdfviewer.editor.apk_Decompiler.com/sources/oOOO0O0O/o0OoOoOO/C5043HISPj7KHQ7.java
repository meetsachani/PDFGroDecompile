package oOOO0O0O.o0OoOOOO;

import android.content.Context;
import android.graphics.Color;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.o000Oo00.Wja3o2vx62;
import oOOO0O0O.o0OoOO.C5032HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0OoOOOO.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C5043HISPj7KHQ7 {
    private static final float FORMULA_MULTIPLIER = 4.5f;
    private static final float FORMULA_OFFSET = 2.0f;
    private static final int OVERLAY_ACCENT_COLOR_ALPHA = ((int) Math.round(5.1000000000000005d));
    private final int colorSurface;
    private final float displayDensity;
    private final int elevationOverlayAccentColor;
    private final int elevationOverlayColor;
    private final boolean elevationOverlayEnabled;

    public C5043HISPj7KHQ7(Context context) {
        boolean OoooO = C8255OooO0o0.OoooO(context, R.attr.elevationOverlayEnabled, false);
        int eyd3OXAZgV = C5032HISPj7KHQ7.eyd3OXAZgV(context, R.attr.elevationOverlayColor, 0);
        int eyd3OXAZgV2 = C5032HISPj7KHQ7.eyd3OXAZgV(context, R.attr.elevationOverlayAccentColor, 0);
        int eyd3OXAZgV3 = C5032HISPj7KHQ7.eyd3OXAZgV(context, R.attr.colorSurface, 0);
        float f = context.getResources().getDisplayMetrics().density;
        this.elevationOverlayEnabled = OoooO;
        this.elevationOverlayColor = eyd3OXAZgV;
        this.elevationOverlayAccentColor = eyd3OXAZgV2;
        this.colorSurface = eyd3OXAZgV3;
        this.displayDensity = f;
    }

    public final int HISPj7KHQ7(float f, int i) {
        int i2;
        float f2 = this.displayDensity;
        float min = (f2 <= 0.0f || f <= 0.0f) ? 0.0f : Math.min(((((float) Math.log1p((double) (f / f2))) * FORMULA_MULTIPLIER) + FORMULA_OFFSET) / 100.0f, 1.0f);
        int alpha = Color.alpha(i);
        int BsUTWEAMAI = C5032HISPj7KHQ7.BsUTWEAMAI(min, Wja3o2vx62.BsUTWEAMAI(i, 255), this.elevationOverlayColor);
        if (min > 0.0f && (i2 = this.elevationOverlayAccentColor) != 0) {
            BsUTWEAMAI = Wja3o2vx62.eyd3OXAZgV(Wja3o2vx62.BsUTWEAMAI(i2, OVERLAY_ACCENT_COLOR_ALPHA), BsUTWEAMAI);
        }
        return Wja3o2vx62.BsUTWEAMAI(BsUTWEAMAI, alpha);
    }

    public final int Wja3o2vx62(float f, int i) {
        return (!this.elevationOverlayEnabled || Wja3o2vx62.BsUTWEAMAI(i, 255) != this.colorSurface) ? i : HISPj7KHQ7(f, i);
    }

    public final boolean eyd3OXAZgV() {
        return this.elevationOverlayEnabled;
    }
}
