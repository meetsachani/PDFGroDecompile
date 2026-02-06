package com.bytedance.sdk.component.adexpress.dynamic.Eq;

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.artifex.sonui.editor.R;
import com.bytedance.sdk.component.adexpress.EM;
import com.bytedance.sdk.component.adexpress.dynamic.EM.bTR;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.eV;
import com.bytedance.sdk.component.adexpress.rJU.nO;
import com.bytedance.sdk.component.utils.aW;
import com.bytedance.sdk.component.utils.iEF;

public class PLq implements bTR<ViewGroup> {
    private final nO Is;
    private final FrameLayout vDE;

    public PLq(Context context, eV eVVar, bTR btr, String str, String str2) {
        nO nOVar = new nO(context);
        this.Is = nOVar;
        nOVar.setImageLottieTosPath(str);
        FrameLayout frameLayout = new FrameLayout(context);
        this.vDE = frameLayout;
        frameLayout.addView(nOVar, new FrameLayout.LayoutParams(-2, -2));
        double vH = btr.vH();
        double d = 1.0d;
        vH = vH == 0.0d ? 1.0d : vH;
        double cW = btr.cW();
        d = cW != 0.0d ? cW : d;
        if ("22".equals(str2)) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, (int) com.bytedance.sdk.component.adexpress.EM.bTR.Is(context, 250.0f));
            layoutParams.gravity = 81;
            layoutParams.bottomMargin = (int) com.bytedance.sdk.component.adexpress.EM.bTR.Is(context, 120.0f);
            frameLayout.setLayoutParams(layoutParams);
        } else if ("20".equals(str2)) {
            Is(context, frameLayout, btr);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
            layoutParams2.gravity = 81;
            layoutParams2.bottomMargin = (int) com.bytedance.sdk.component.adexpress.EM.bTR.Is(context, (float) (btr.sO() > 0 ? btr.sO() : EM.vDE() ? 0 : R.styleable.AppCompatTheme_windowNoTitle));
            frameLayout.setLayoutParams(layoutParams2);
            frameLayout.setClipChildren(false);
        } else {
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams((int) (((double) eVVar.getDynamicWidth()) * 0.32d * vH), (int) (((double) eVVar.getDynamicWidth()) * 0.32d * d));
            layoutParams3.gravity = 17;
            frameLayout.setLayoutParams(layoutParams3);
        }
    }

    private void Is(Context context, FrameLayout frameLayout, bTR btr) {
        LinearLayout linearLayout = new LinearLayout(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        layoutParams.setMargins(0, -aW.Is(context, 5.0f), 0, 0);
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.setOrientation(1);
        TextView textView = new TextView(context);
        textView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        textView.setText(context.getString(iEF.vDE(context, "tt_splash_brush_mask_title")));
        textView.setTextColor(-1);
        textView.setTextSize(2, 20.0f);
        TextView textView2 = new TextView(context);
        textView2.setId(2097610738);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.setMargins(0, aW.Is(context, 5.0f), 0, 0);
        textView2.setLayoutParams(layoutParams2);
        textView2.setText(context.getString(iEF.vDE(context, "tt_splash_brush_mask_hint")));
        if (btr != null && !TextUtils.isEmpty(btr.SFV())) {
            textView2.setText(btr.SFV());
        }
        textView2.setTextColor(-1);
        textView2.setTextSize(2, 14.0f);
        linearLayout.addView(textView);
        linearLayout.addView(textView2);
        frameLayout.addView(linearLayout);
    }

    public ViewGroup Eq() {
        return this.vDE;
    }

    public void vDE() {
        this.Is.rJU();
        ViewParent parent = this.vDE.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.vDE);
        }
    }

    public void Is() {
        this.Is.Da();
    }
}
