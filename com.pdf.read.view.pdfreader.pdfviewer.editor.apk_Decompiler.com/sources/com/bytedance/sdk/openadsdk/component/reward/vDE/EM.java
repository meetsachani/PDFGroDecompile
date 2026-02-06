package com.bytedance.sdk.openadsdk.component.reward.vDE;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.bytedance.sdk.component.utils.iEF;
import com.bytedance.sdk.openadsdk.component.reward.Is.Is;
import com.bytedance.sdk.openadsdk.component.reward.view.RFEndCardBackUpLayout;
import com.bytedance.sdk.openadsdk.component.reward.view.VH;
import com.bytedance.sdk.openadsdk.component.reward.view.eAq;
import com.bytedance.sdk.openadsdk.component.reward.view.rJU;
import com.bytedance.sdk.openadsdk.core.eV.Eq;
import com.bytedance.sdk.openadsdk.core.eV.eV;
import com.bytedance.sdk.openadsdk.core.model.ID;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.widget.nO;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import com.bytedance.sdk.openadsdk.utils.YWK;

public class EM extends vDE {
    public EM(Is is) {
        super(is);
    }

    private static ImageView Eq(Context context) {
        com.bytedance.sdk.openadsdk.core.eV.EM em = new com.bytedance.sdk.openadsdk.core.eV.EM(context);
        em.setScaleType(ImageView.ScaleType.FIT_XY);
        em.setImageResource(iEF.EM(context, "tt_up_slide"));
        em.setId(YWK.iEF);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(Ayh.vDE(context, 18.0f), Ayh.vDE(context, 16.0f));
        layoutParams.gravity = 17;
        layoutParams.topMargin = Ayh.vDE(context, 45.0f);
        em.setLayoutParams(layoutParams);
        return em;
    }

    public static boolean Is(feP fep) {
        return ID.vDE(fep) || ID.EM(fep) || ID.eV(fep);
    }

    private static LinearLayout vDE(Context context) {
        eV eVVar = new eV(context);
        eVVar.setId(YWK.HO);
        eVVar.setOrientation(1);
        eVVar.setVisibility(8);
        eVVar.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        return eVVar;
    }

    public RFEndCardBackUpLayout Da() {
        return null;
    }

    public void bTR() {
    }

    public boolean eV() {
        return true;
    }

    public boolean rJU() {
        if (ID.vDE(this.Is.vDE)) {
            return true;
        }
        return !ID.EM(this.Is.vDE) && !ID.eV(this.Is.vDE);
    }

    public void vZ() {
        eAq eaq;
        ID id;
        if (!(!ID.vDE(this.Is.vDE) || (eaq = this.Is.sp) == null || (id = eaq.sWS) == null)) {
            if (id.EM()) {
                this.Is.sp.vDE(0);
                this.Is.YWK.set(true);
            } else {
                this.Is.uQ.set(true);
                Is(true, false, true, 80);
            }
        }
        if (ID.EM(this.Is.vDE) || ID.eV(this.Is.vDE)) {
            Is(true, false, true, 70);
        }
    }

    public static void Is(feP fep, FrameLayout frameLayout, Is is) {
        if (ID.vDE(fep)) {
            Is(frameLayout, fep);
        } else if (ID.EM(fep) || ID.eV(fep)) {
            vDE(frameLayout, fep);
        } else {
            vDE.Is(frameLayout, is);
        }
    }

    public static void vDE(FrameLayout frameLayout, feP fep) {
        Context context = frameLayout.getContext();
        Eq eq = new Eq(context);
        eq.setId(YWK.ySz);
        frameLayout.addView(eq, new FrameLayout.LayoutParams(-1, -1));
        eq.addView(Is(context, fep));
        LinearLayout vDE = vDE(context);
        vDE.setBackgroundColor(Color.parseColor("#99161823"));
        eq.addView(vDE);
        vDE.addView(Eq(context));
        rJU.Is(eq, fep);
        Eq eq2 = new Eq(context);
        eq2.setId(YWK.JB);
        frameLayout.addView(eq2, new FrameLayout.LayoutParams(-1, -1));
        Eq eq3 = new Eq(context);
        eq3.setId(YWK.nO);
        eq2.addView(eq3, new FrameLayout.LayoutParams(-1, -1));
        eq3.addView(vDE.Is(context));
        Eq eq4 = new Eq(context);
        eq4.setId(YWK.ID);
        eq4.setVisibility(8);
        eq4.setBackgroundColor(-16777216);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        eq3.addView(eq4, layoutParams);
        com.bytedance.sdk.openadsdk.core.eV.EM em = new com.bytedance.sdk.openadsdk.core.eV.EM(context);
        em.setId(YWK.Dv);
        em.setScaleType(ImageView.ScaleType.FIT_CENTER);
        eq4.addView(em, new FrameLayout.LayoutParams(-1, -1));
        rJU.Is(eq2);
        nO nOVar = new nO(context);
        nOVar.setId(YWK.jT);
        nOVar.setClickable(true);
        nOVar.setFocusable(true);
        frameLayout.addView(nOVar, new FrameLayout.LayoutParams(-1, -1));
    }

    public static void Is(FrameLayout frameLayout, feP fep) {
        Context context = frameLayout.getContext();
        eV eVVar = new eV(context);
        eVVar.setOrientation(1);
        frameLayout.addView(eVVar, new FrameLayout.LayoutParams(-1, -1));
        Eq eq = new Eq(context);
        eq.setId(YWK.JB);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0);
        layoutParams.weight = 1.0f;
        eVVar.addView(eq, layoutParams);
        Eq eq2 = new Eq(context);
        eq2.setId(YWK.nO);
        eq.addView(eq2, new FrameLayout.LayoutParams(-1, -1));
        eq2.addView(vDE.Is(context));
        Eq eq3 = new Eq(context);
        eq3.setId(YWK.ID);
        eq3.setVisibility(8);
        eq3.setBackgroundColor(-16777216);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams2.gravity = 17;
        eq2.addView(eq3, layoutParams2);
        com.bytedance.sdk.openadsdk.core.eV.EM em = new com.bytedance.sdk.openadsdk.core.eV.EM(context);
        em.setId(YWK.Dv);
        em.setScaleType(ImageView.ScaleType.FIT_CENTER);
        eq3.addView(em, new FrameLayout.LayoutParams(-1, -1));
        rJU.Is(eq);
        Eq eq4 = new Eq(context);
        eq4.setId(YWK.ySz);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, 0);
        layoutParams3.weight = 0.0f;
        eVVar.addView(eq4, layoutParams3);
        eq4.addView(Is(context, fep));
        LinearLayout vDE = vDE(context);
        vDE.setBackgroundColor(Color.parseColor("#70161823"));
        eq4.addView(vDE);
        vDE.addView(Eq(context));
        rJU.Is(eq4, fep);
    }

    public static com.bytedance.sdk.component.VH.rJU Is(Context context, feP fep) {
        com.bytedance.sdk.component.VH.rJU vDE = com.bytedance.sdk.openadsdk.vZ.Is.Is().vDE(fep);
        if (vDE != null) {
            vDE.setLpPreRender(true);
            ViewGroup viewGroup = (ViewGroup) vDE.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(vDE);
            }
        } else {
            vDE = new com.bytedance.sdk.component.VH.rJU(context, true);
            vDE.setLayerType(2, (Paint) null);
        }
        Ayh.Is((View) vDE, 0);
        vDE.setId(YWK.feP);
        vDE.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        return vDE;
    }

    public void Is(VH vh) {
        Is(this.vDE, vh, this.Is);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000a, code lost:
        r6 = r5.Is;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void Is(android.widget.FrameLayout r6) {
        /*
            r5 = this;
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r6 = r5.Is
            com.bytedance.sdk.openadsdk.core.model.feP r6 = r6.vDE
            boolean r6 = com.bytedance.sdk.openadsdk.core.model.ID.EM((com.bytedance.sdk.openadsdk.core.model.feP) r6)
            if (r6 == 0) goto L_0x0020
            com.bytedance.sdk.openadsdk.component.reward.Is.Is r6 = r5.Is
            com.bytedance.sdk.openadsdk.utils.Bm r0 = r6.mKm
            if (r0 == 0) goto L_0x0020
            com.bytedance.sdk.openadsdk.core.model.feP r6 = r6.vDE
            com.bytedance.sdk.openadsdk.core.model.Dv r6 = r6.ID()
            long r1 = r6.vDE()
            r3 = 1000(0x3e8, double:4.94E-321)
            long r1 = r1 * r3
            r0.Is(r1)
        L_0x0020:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.component.reward.vDE.EM.Is(android.widget.FrameLayout):void");
    }
}
