package com.bytedance.sdk.component.adexpress.dynamic.Eq;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.dynamic.EM.bTR;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.eV;
import com.bytedance.sdk.component.adexpress.dynamic.rJU.Is;
import com.bytedance.sdk.component.adexpress.rJU.Dv;
import org.json.JSONObject;

public class sWS implements bTR<Dv> {
    private int Da;
    private bTR EM;
    private eV Eq;
    private Dv Is;
    private JSONObject VH;
    private int bTR;
    private String eV;
    private int rJU;
    private Context vDE;

    public sWS(Context context, eV eVVar, bTR btr, String str, int i, int i2, int i3, JSONObject jSONObject) {
        this.vDE = context;
        this.Eq = eVVar;
        this.EM = btr;
        this.eV = str;
        this.rJU = i;
        this.bTR = i2;
        this.Da = i3;
        this.VH = jSONObject;
        eV();
    }

    private void eV() {
        final Is dynamicClickListener = this.Eq.getDynamicClickListener();
        try {
            new JSONObject().put("convertActionType", 1);
        } catch (Throwable unused) {
        }
        if ("16".equals(this.eV)) {
            Context context = this.vDE;
            Dv dv = new Dv(context, com.bytedance.sdk.component.adexpress.Eq.Is.Da(context), this.rJU, this.bTR, this.Da, this.VH);
            this.Is = dv;
            if (dv.getShakeLayout() != null) {
                this.Is.getShakeLayout().setOnClickListener((View.OnClickListener) dynamicClickListener);
            }
        } else {
            Context context2 = this.vDE;
            this.Is = new Dv(context2, com.bytedance.sdk.component.adexpress.Eq.Is.bTR(context2), this.rJU, this.bTR, this.Da, this.VH);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        this.Is.setGravity(17);
        layoutParams.gravity = 17;
        this.Is.setLayoutParams(layoutParams);
        this.Is.setTranslationY(com.bytedance.sdk.component.adexpress.EM.bTR.Is(this.vDE, (float) this.EM.fbV()));
        this.Is.setShakeText(this.EM.SFV());
        this.Is.setClipChildren(false);
        this.Is.setOnShakeViewListener(new Dv.Is() {
        });
    }

    /* renamed from: EM */
    public Dv Eq() {
        return this.Is;
    }

    public void Is() {
        this.Is.Is();
    }

    public void vDE() {
        this.Is.clearAnimation();
    }
}
