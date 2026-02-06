package com.bytedance.sdk.component.adexpress.dynamic.Eq;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.dynamic.EM.bTR;
import com.bytedance.sdk.component.adexpress.dynamic.EM.nO;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.eV;
import com.bytedance.sdk.component.adexpress.dynamic.rJU.Is;
import com.bytedance.sdk.component.adexpress.rJU.SSI;
import com.bytedance.sdk.component.utils.iEF;
import org.json.JSONObject;

public class Dv implements bTR<SSI> {
    private bTR EM;
    private eV Eq;
    private SSI Is;
    private String eV;
    private nO rJU;
    private Context vDE;

    public Dv(Context context, eV eVVar, bTR btr, String str, nO nOVar) {
        this.vDE = context;
        this.Eq = eVVar;
        this.EM = btr;
        this.eV = str;
        this.rJU = nOVar;
        eV();
    }

    private void eV() {
        int sO = this.EM.sO();
        final Is dynamicClickListener = this.Eq.getDynamicClickListener();
        try {
            new JSONObject().put("convertActionType", 2);
        } catch (Throwable unused) {
        }
        if ("18".equals(this.eV)) {
            Context context = this.vDE;
            SSI ssi = new SSI(context, com.bytedance.sdk.component.adexpress.Eq.Is.VH(context), this.rJU);
            this.Is = ssi;
            if (ssi.getWriggleLayout() != null) {
                this.Is.getWriggleLayout().setOnClickListener((View.OnClickListener) dynamicClickListener);
            }
            if (this.Is.getTopTextView() != null) {
                if (TextUtils.isEmpty(this.EM.zcA())) {
                    this.Is.getTopTextView().setText(iEF.vDE(this.vDE, "tt_splash_wriggle_top_text_style_17"));
                } else {
                    this.Is.getTopTextView().setText(this.EM.zcA());
                }
            }
        } else {
            Context context2 = this.vDE;
            this.Is = new SSI(context2, com.bytedance.sdk.component.adexpress.Eq.Is.VH(context2), this.rJU);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 81;
        this.Is.setTranslationY((float) (-((int) com.bytedance.sdk.component.adexpress.EM.bTR.Is(this.vDE, (float) sO))));
        this.Is.setLayoutParams(layoutParams);
        this.Is.setShakeText(this.EM.SFV());
        this.Is.setClipChildren(false);
        final View wriggleProgressIv = this.Is.getWriggleProgressIv();
        this.Is.setOnShakeViewListener(new SSI.Is() {
        });
    }

    /* renamed from: EM */
    public SSI Eq() {
        return this.Is;
    }

    public void Is() {
        this.Is.Is();
    }

    public void vDE() {
        this.Is.clearAnimation();
    }
}
