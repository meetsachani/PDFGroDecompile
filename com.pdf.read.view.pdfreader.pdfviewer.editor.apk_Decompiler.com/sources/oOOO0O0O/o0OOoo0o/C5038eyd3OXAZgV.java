package oOOO0O0O.o0OoOO0o;

import android.graphics.Outline;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.google.android.material.chip.Chip;
import oOOO0O0O.o0OoOooO.C5161OooOOo;
import oOOO0O0O.o0OoOooO.C5162OooOOo0;

/* renamed from: oOOO0O0O.o0OoOO0o.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C5038eyd3OXAZgV extends ViewOutlineProvider {
    public final /* synthetic */ int HISPj7KHQ7;
    public final /* synthetic */ Object Wja3o2vx62;

    public /* synthetic */ C5038eyd3OXAZgV(Object obj, int i) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = obj;
    }

    public final void getOutline(View view, Outline outline) {
        switch (this.HISPj7KHQ7) {
            case 0:
                Chip chip = (Chip) this.Wja3o2vx62;
                if (chip.chipDrawable != null) {
                    chip.chipDrawable.getOutline(outline);
                    return;
                } else {
                    outline.setAlpha(0.0f);
                    return;
                }
            case 1:
                C5162OooOOo0 oooOOo0 = (C5162OooOOo0) this.Wja3o2vx62;
                if (oooOOo0.eyd3OXAZgV != null && !oooOOo0.DxDJysLV5r.isEmpty()) {
                    RectF rectF = oooOOo0.DxDJysLV5r;
                    outline.setRoundRect((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom, oooOOo0.cornerRadius);
                    return;
                }
                return;
            default:
                C5161OooOOo oooOOo = (C5161OooOOo) this.Wja3o2vx62;
                if (!oooOOo.BsUTWEAMAI.isEmpty()) {
                    outline.setPath(oooOOo.BsUTWEAMAI);
                    return;
                }
                return;
        }
    }
}
