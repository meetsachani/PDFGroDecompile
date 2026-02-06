package oOOO0O0O.o0OoOo;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.google.android.material.checkbox.Wja3o2vx62;
import oOOO0O0O.o00o000.C2663eyd3OXAZgV;

/* renamed from: oOOO0O0O.o0OoOo.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C5098eyd3OXAZgV extends C2663eyd3OXAZgV {
    public final /* synthetic */ int Wja3o2vx62;
    public final /* synthetic */ View eyd3OXAZgV;

    public /* synthetic */ C5098eyd3OXAZgV(int i, View view) {
        this.Wja3o2vx62 = i;
        this.eyd3OXAZgV = view;
    }

    public final void HISPj7KHQ7(Drawable drawable) {
        switch (this.Wja3o2vx62) {
            case 0:
                C5084DxDJysLV5r dxDJysLV5r = (C5084DxDJysLV5r) this.eyd3OXAZgV;
                dxDJysLV5r.setIndeterminate(false);
                dxDJysLV5r.cWbN6pumKk(dxDJysLV5r.storedProgress, dxDJysLV5r.storedProgressAnimated);
                return;
            case 1:
                C5084DxDJysLV5r dxDJysLV5r2 = (C5084DxDJysLV5r) this.eyd3OXAZgV;
                if (!dxDJysLV5r2.isIndeterminateModeChangeRequested) {
                    dxDJysLV5r2.setVisibility(dxDJysLV5r2.visibilityAfterHide);
                    return;
                }
                return;
            default:
                ColorStateList colorStateList = ((Wja3o2vx62) this.eyd3OXAZgV).o0000OO0;
                if (colorStateList != null) {
                    drawable.setTintList(colorStateList);
                    return;
                }
                return;
        }
    }

    public void Wja3o2vx62(Drawable drawable) {
        switch (this.Wja3o2vx62) {
            case 2:
                Wja3o2vx62 wja3o2vx62 = (Wja3o2vx62) this.eyd3OXAZgV;
                ColorStateList colorStateList = wja3o2vx62.o0000OO0;
                if (colorStateList != null) {
                    drawable.setTint(colorStateList.getColorForState(wja3o2vx62.currentStateChecked, wja3o2vx62.o0000OO0.getDefaultColor()));
                    return;
                }
                return;
            default:
                return;
        }
    }
}
