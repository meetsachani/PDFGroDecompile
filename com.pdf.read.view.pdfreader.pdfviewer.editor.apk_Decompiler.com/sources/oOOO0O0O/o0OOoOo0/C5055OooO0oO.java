package oOOO0O0O.o0OoOOo0;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.StateListAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.view.View;
import androidx.annotation.Nullable;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.util.ArrayList;
import oOOO0O0O.o000OOo0.Wja3o2vx62;
import oOOO0O0O.o0OoOoo0.C5141eyd3OXAZgV;
import oOOO0O0O.o0OoOooO.C5148OooO0OO;
import oOOO0O0O.o0OoOooO.C5165SJowARcXwM;

/* renamed from: oOOO0O0O.o0OoOOo0.OooO0oO  reason: case insensitive filesystem */
public final class C5055OooO0oO extends C5054OooO0o0 {
    @Nullable
    private StateListAnimator stateListAnimator;

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0012, code lost:
        r0 = r3.OooO0OO;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooO00o(android.graphics.Rect r4) {
        /*
            r3 = this;
            oOOO0O0O.o0OO.SJowARcXwM r0 = r3.OooO0Oo
            java.lang.Object r0 = r0.o0000OO
            com.google.android.material.floatingactionbutton.FloatingActionButton r0 = (com.google.android.material.floatingactionbutton.FloatingActionButton) r0
            boolean r0 = r0.o0000OO0
            if (r0 == 0) goto L_0x000e
            super.OooO00o(r4)
            goto L_0x002c
        L_0x000e:
            boolean r0 = r3.R7N8DF4OVS
            if (r0 == 0) goto L_0x0028
            com.google.android.material.floatingactionbutton.FloatingActionButton r0 = r3.OooO0OO
            int r1 = r0.getSizeDimension()
            int r2 = r3.OooO0O0
            if (r1 < r2) goto L_0x001d
            goto L_0x0028
        L_0x001d:
            int r0 = r0.getSizeDimension()
            int r2 = r2 - r0
            int r2 = r2 / 2
            r4.set(r2, r2, r2, r2)
            goto L_0x002c
        L_0x0028:
            r0 = 0
            r4.set(r0, r0, r0, r0)
        L_0x002c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OoOOo0.C5055OooO0oO.OooO00o(android.graphics.Rect):void");
    }

    public final void OooO0Oo(ColorStateList colorStateList, PorterDuff.Mode mode, ColorStateList colorStateList2, int i) {
        Drawable drawable;
        C5165SJowARcXwM OooOoO = OooOoO();
        this.Wja3o2vx62 = OooOoO;
        OooOoO.setTintList(colorStateList);
        if (mode != null) {
            this.Wja3o2vx62.setTintMode(mode);
        }
        C5165SJowARcXwM sJowARcXwM = this.Wja3o2vx62;
        FloatingActionButton floatingActionButton = this.OooO0OO;
        sJowARcXwM.OooOOOO(floatingActionButton.getContext());
        if (i > 0) {
            Context context = floatingActionButton.getContext();
            C5148OooO0OO oooO0OO = this.HISPj7KHQ7;
            oooO0OO.getClass();
            C5059Wja3o2vx62 wja3o2vx62 = new C5059Wja3o2vx62(oooO0OO);
            wja3o2vx62.DxDJysLV5r(Wja3o2vx62.getColor(context, R.color.design_fab_stroke_top_outer_color), Wja3o2vx62.getColor(context, R.color.design_fab_stroke_top_inner_color), Wja3o2vx62.getColor(context, R.color.design_fab_stroke_end_inner_color), Wja3o2vx62.getColor(context, R.color.design_fab_stroke_end_outer_color));
            wja3o2vx62.eyd3OXAZgV((float) i);
            wja3o2vx62.Wja3o2vx62(colorStateList);
            this.DxDJysLV5r = wja3o2vx62;
            C5059Wja3o2vx62 wja3o2vx622 = this.DxDJysLV5r;
            wja3o2vx622.getClass();
            C5165SJowARcXwM sJowARcXwM2 = this.Wja3o2vx62;
            sJowARcXwM2.getClass();
            drawable = new LayerDrawable(new Drawable[]{wja3o2vx622, sJowARcXwM2});
        } else {
            this.DxDJysLV5r = null;
            drawable = this.Wja3o2vx62;
        }
        RippleDrawable rippleDrawable = new RippleDrawable(C5141eyd3OXAZgV.eyd3OXAZgV(colorStateList2), drawable, (Drawable) null);
        this.eyd3OXAZgV = rippleDrawable;
        this.BsUTWEAMAI = rippleDrawable;
    }

    public final void OooO0o() {
    }

    public final void OooO0oo() {
        OooOo();
    }

    public final void OooOO0(int[] iArr) {
    }

    public final void OooOO0O(float f, float f2, float f3) {
        FloatingActionButton floatingActionButton = this.OooO0OO;
        if (floatingActionButton.getStateListAnimator() == this.stateListAnimator) {
            StateListAnimator stateListAnimator2 = new StateListAnimator();
            stateListAnimator2.addState(C5054OooO0o0.OooO0o, OooOoO0(f, f3));
            stateListAnimator2.addState(C5054OooO0o0.OooO0oO, OooOoO0(f, f2));
            stateListAnimator2.addState(C5054OooO0o0.OooO0oo, OooOoO0(f, f2));
            stateListAnimator2.addState(C5054OooO0o0.OooO, OooOoO0(f, f2));
            AnimatorSet animatorSet = new AnimatorSet();
            ArrayList arrayList = new ArrayList();
            arrayList.add(ObjectAnimator.ofFloat(floatingActionButton, "elevation", new float[]{f}).setDuration(0));
            arrayList.add(ObjectAnimator.ofFloat(floatingActionButton, View.TRANSLATION_Z, new float[]{0.0f}).setDuration(100));
            animatorSet.playSequentially((Animator[]) arrayList.toArray(new Animator[0]));
            animatorSet.setInterpolator(C5054OooO0o0.OooO0o0);
            stateListAnimator2.addState(C5054OooO0o0.OooOO0, animatorSet);
            stateListAnimator2.addState(C5054OooO0o0.OooOO0O, OooOoO0(0.0f, 0.0f));
            this.stateListAnimator = stateListAnimator2;
            floatingActionButton.setStateListAnimator(stateListAnimator2);
        }
        if (OooOo00()) {
            OooOo();
        }
    }

    public final void OooOOo0(ColorStateList colorStateList) {
        Drawable drawable = this.eyd3OXAZgV;
        if (drawable instanceof RippleDrawable) {
            ((RippleDrawable) drawable).setColor(C5141eyd3OXAZgV.eyd3OXAZgV(colorStateList));
        } else {
            super.OooOOo0(colorStateList);
        }
    }

    public final boolean OooOo00() {
        return ((FloatingActionButton) this.OooO0Oo.o0000OO).o0000OO0 || (this.R7N8DF4OVS && this.OooO0OO.getSizeDimension() < this.OooO0O0);
    }

    public final void OooOo0O() {
    }

    public final C5165SJowARcXwM OooOoO() {
        C5148OooO0OO oooO0OO = this.HISPj7KHQ7;
        oooO0OO.getClass();
        return new C5165SJowARcXwM(oooO0OO);
    }

    public final AnimatorSet OooOoO0(float f, float f2) {
        AnimatorSet animatorSet = new AnimatorSet();
        float[] fArr = {f};
        FloatingActionButton floatingActionButton = this.OooO0OO;
        animatorSet.play(ObjectAnimator.ofFloat(floatingActionButton, "elevation", fArr).setDuration(0)).with(ObjectAnimator.ofFloat(floatingActionButton, View.TRANSLATION_Z, new float[]{f2}).setDuration(100));
        animatorSet.setInterpolator(C5054OooO0o0.OooO0o0);
        return animatorSet;
    }

    public final float SJowARcXwM() {
        return this.OooO0OO.getElevation();
    }
}
