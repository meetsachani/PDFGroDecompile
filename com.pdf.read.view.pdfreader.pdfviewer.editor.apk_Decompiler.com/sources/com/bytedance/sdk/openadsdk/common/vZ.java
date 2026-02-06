package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.view.View;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.component.VH.rJU;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.widget.Is.rJU;
import com.bytedance.sdk.openadsdk.utils.YWK;

public class vZ {
    private YWK Da;
    private rJU EM;
    private final Context Eq;
    private final feP Is;
    private ID bTR;
    private ImageView eV;
    private final String rJU;
    private RelativeLayout vDE;

    public vZ(Context context, feP fep, String str) {
        this.Eq = context;
        this.Is = fep;
        this.rJU = str;
        rJU();
    }

    private static RelativeLayout Is(Context context) {
        RelativeLayout relativeLayout = new RelativeLayout(context);
        relativeLayout.setBackgroundColor(-1);
        relativeLayout.addView(new VH(context));
        rJU rju = new rJU(context);
        rju.setId(YWK.UYW);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(12);
        layoutParams.addRule(3, YWK.cW);
        relativeLayout.addView(rju, layoutParams);
        Da da = new Da(context);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(da.getLayoutParams());
        layoutParams2.addRule(12);
        relativeLayout.addView(da, layoutParams2);
        return relativeLayout;
    }

    private void rJU() {
        RelativeLayout Is2 = Is(this.Eq);
        this.vDE = Is2;
        this.EM = (rJU) Is2.findViewById(YWK.UYW);
        ID id = new ID(this.Eq, (RelativeLayout) this.vDE.findViewById(YWK.cW), this.Is);
        this.bTR = id;
        this.eV = id.Eq();
        this.Da = new YWK(this.Eq, (LinearLayout) this.vDE.findViewById(YWK.LD), this.EM, this.Is, this.rJU);
    }

    public rJU EM() {
        return this.EM;
    }

    public ImageView Eq() {
        return this.eV;
    }

    public View eV() {
        return this.vDE;
    }

    public void vDE() {
        ID id = this.bTR;
        if (id != null) {
            id.vDE();
        }
        YWK ywk = this.Da;
        if (ywk != null) {
            ywk.vDE();
        }
    }

    public void Is() {
        ID id = this.bTR;
        if (id != null) {
            id.Is();
        }
        YWK ywk = this.Da;
        if (ywk != null) {
            ywk.Is();
        }
    }

    public void Is(WebView webView, int i, rJU.Is is) {
        ID id = this.bTR;
        if (id != null) {
            id.Is(i);
        }
        YWK ywk = this.Da;
        if (ywk != null) {
            ywk.Is(webView, is);
        }
    }
}
