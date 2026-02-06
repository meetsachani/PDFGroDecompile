package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.EM;
import com.bytedance.sdk.component.adexpress.EM.bTR;
import com.bytedance.sdk.component.adexpress.dynamic.EM.Da;
import com.bytedance.sdk.component.adexpress.dynamic.eV.PLq;
import com.bytedance.sdk.component.utils.iEF;

public class vZ extends rJU {
    public vZ(Context context, DynamicRootView dynamicRootView, Da da) {
        super(context, dynamicRootView, da);
        TextView textView = new TextView(context);
        this.sWS = textView;
        textView.setTag(Integer.valueOf(getClickArea()));
        addView(this.sWS, getWidgetLayoutParams());
    }

    private boolean Is() {
        if (EM.vDE()) {
            return false;
        }
        return (!TextUtils.isEmpty(this.eAq.vDE) && this.eAq.vDE.contains("adx:")) || PLq.vDE();
    }

    public boolean VH() {
        com.bytedance.sdk.component.adexpress.vDE.vZ renderRequest;
        super.VH();
        this.sWS.setTextAlignment(this.eAq.Da());
        ((TextView) this.sWS).setTextColor(this.eAq.bTR());
        ((TextView) this.sWS).setTextSize(this.eAq.eV());
        if (EM.vDE()) {
            int i = 0;
            ((TextView) this.sWS).setIncludeFontPadding(false);
            ((TextView) this.sWS).setTextSize(Math.min(((float) ((bTR.vDE(EM.Is(), (float) this.Da) - this.eAq.vDE()) - this.eAq.Is())) - 0.5f, this.eAq.eV()));
            DynamicRootView dynamicRootView = this.Bm;
            if (!(dynamicRootView == null || (renderRequest = dynamicRootView.getRenderRequest()) == null)) {
                String zN = renderRequest.zN();
                if (!TextUtils.isEmpty(zN)) {
                    ((TextView) this.sWS).setText(zN);
                    ((TextView) this.sWS).setVisibility(i);
                    return true;
                }
            }
            i = 8;
            ((TextView) this.sWS).setVisibility(i);
            return true;
        } else if (!Is()) {
            ((TextView) this.sWS).setText(iEF.vDE(getContext(), "tt_logo_cn"));
            return true;
        } else if (PLq.vDE()) {
            ((TextView) this.sWS).setText(PLq.Is());
            return true;
        } else {
            ((TextView) this.sWS).setText(PLq.Is(this.eAq.vDE));
            return true;
        }
    }

    public void rJU() {
        com.bytedance.sdk.component.adexpress.vDE.vZ renderRequest = this.Bm.getRenderRequest();
        if (renderRequest == null || !TextUtils.isEmpty(renderRequest.hi())) {
            super.rJU();
            return;
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.bTR, this.Da);
        layoutParams.gravity = 17;
        setLayoutParams(layoutParams);
    }
}
