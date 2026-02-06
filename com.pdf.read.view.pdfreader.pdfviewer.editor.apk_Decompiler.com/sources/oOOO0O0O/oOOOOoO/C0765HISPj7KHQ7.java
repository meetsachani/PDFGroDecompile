package oOOO0O0O.OoooOOo;

import android.content.Context;
import android.content.res.ColorStateList;
import androidx.cardview.widget.CardView;
import androidx.cardview.widget.HISPj7KHQ7;

/* renamed from: oOOO0O0O.OoooOOo.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C0765HISPj7KHQ7 implements C0767eyd3OXAZgV {
    public static C0764DxDJysLV5r OooO0o(C0766Wja3o2vx62 wja3o2vx62) {
        return (C0764DxDJysLV5r) ((HISPj7KHQ7) wja3o2vx62).HISPj7KHQ7();
    }

    public final float BsUTWEAMAI(C0766Wja3o2vx62 wja3o2vx62) {
        return HISPj7KHQ7(wja3o2vx62) * 2.0f;
    }

    public final void DxDJysLV5r(HISPj7KHQ7 hISPj7KHQ7, Context context, ColorStateList colorStateList, float f, float f2, float f3) {
        hISPj7KHQ7.Wja3o2vx62(new C0764DxDJysLV5r(colorStateList, f));
        CardView cardView = hISPj7KHQ7.HISPj7KHQ7;
        cardView.setClipToOutline(true);
        cardView.setElevation(f2);
        OooO0O0(hISPj7KHQ7, f3);
    }

    public final float HISPj7KHQ7(C0766Wja3o2vx62 wja3o2vx62) {
        return OooO0o(wja3o2vx62).DxDJysLV5r();
    }

    public final float OooO00o(C0766Wja3o2vx62 wja3o2vx62) {
        return OooO0o(wja3o2vx62).eyd3OXAZgV();
    }

    public final void OooO0O0(C0766Wja3o2vx62 wja3o2vx62, float f) {
        HISPj7KHQ7 hISPj7KHQ7 = (HISPj7KHQ7) wja3o2vx62;
        OooO0o(wja3o2vx62).R7N8DF4OVS(f, hISPj7KHQ7.HISPj7KHQ7.getUseCompatPadding(), hISPj7KHQ7.HISPj7KHQ7.getPreventCornerOverlap());
        eyd3OXAZgV(wja3o2vx62);
    }

    public final ColorStateList OooO0OO(C0766Wja3o2vx62 wja3o2vx62) {
        return OooO0o(wja3o2vx62).Wja3o2vx62();
    }

    public final void OooO0Oo(C0766Wja3o2vx62 wja3o2vx62) {
        OooO0O0(wja3o2vx62, OooO00o(wja3o2vx62));
    }

    public final float OooO0o0(C0766Wja3o2vx62 wja3o2vx62) {
        return HISPj7KHQ7(wja3o2vx62) * 2.0f;
    }

    public final void OyIbF7L6XB(C0766Wja3o2vx62 wja3o2vx62, ColorStateList colorStateList) {
        C0764DxDJysLV5r OooO0o = OooO0o(wja3o2vx62);
        OooO0o.BsUTWEAMAI(colorStateList);
        OooO0o.invalidateSelf();
    }

    public final void R7N8DF4OVS(C0766Wja3o2vx62 wja3o2vx62, float f) {
        OooO0o(wja3o2vx62).cWbN6pumKk(f);
    }

    public final void SJowARcXwM(C0766Wja3o2vx62 wja3o2vx62) {
        OooO0O0(wja3o2vx62, OooO00o(wja3o2vx62));
    }

    public final void Wja3o2vx62(C0766Wja3o2vx62 wja3o2vx62, float f) {
        ((HISPj7KHQ7) wja3o2vx62).HISPj7KHQ7.setElevation(f);
    }

    public final float cWbN6pumKk(C0766Wja3o2vx62 wja3o2vx62) {
        return ((HISPj7KHQ7) wja3o2vx62).HISPj7KHQ7.getElevation();
    }

    public final void eyd3OXAZgV(C0766Wja3o2vx62 wja3o2vx62) {
        if (!((HISPj7KHQ7) wja3o2vx62).HISPj7KHQ7.getUseCompatPadding()) {
            ((HISPj7KHQ7) wja3o2vx62).eyd3OXAZgV(0, 0, 0, 0);
            return;
        }
        float OooO00o = OooO00o(wja3o2vx62);
        float HISPj7KHQ7 = HISPj7KHQ7(wja3o2vx62);
        HISPj7KHQ7 hISPj7KHQ7 = (HISPj7KHQ7) wja3o2vx62;
        CardView cardView = hISPj7KHQ7.HISPj7KHQ7;
        int ceil = (int) Math.ceil((double) C0763BsUTWEAMAI.HISPj7KHQ7(OooO00o, HISPj7KHQ7, cardView.getPreventCornerOverlap()));
        int ceil2 = (int) Math.ceil((double) C0763BsUTWEAMAI.Wja3o2vx62(OooO00o, HISPj7KHQ7, cardView.getPreventCornerOverlap()));
        hISPj7KHQ7.eyd3OXAZgV(ceil, ceil2, ceil, ceil2);
    }
}
