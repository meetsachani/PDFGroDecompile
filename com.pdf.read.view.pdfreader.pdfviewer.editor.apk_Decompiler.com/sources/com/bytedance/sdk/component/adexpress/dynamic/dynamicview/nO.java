package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.EM;
import com.bytedance.sdk.component.adexpress.EM.Eq;
import com.bytedance.sdk.component.adexpress.EM.bTR;
import com.bytedance.sdk.component.adexpress.dynamic.EM.Da;
import com.bytedance.sdk.component.utils.iEF;

public class nO extends rJU {
    public nO(Context context, DynamicRootView dynamicRootView, Da da) {
        super(context, dynamicRootView, da);
        if (EM.vDE()) {
            ImageView imageView = new ImageView(context);
            this.sWS = imageView;
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            this.bTR = this.Da;
        } else {
            this.sWS = new TextView(context);
        }
        this.sWS.setTag(3);
        addView(this.sWS, getWidgetLayoutParams());
        dynamicRootView.setDislikeView(this.sWS);
        if (dynamicRootView.getRenderRequest() == null) {
            return;
        }
        if (!dynamicRootView.getRenderRequest().Da() || !dynamicRootView.getRenderRequest().SSI()) {
            this.sWS.setVisibility(8);
            setVisibility(8);
        }
    }

    public boolean VH() {
        super.VH();
        if (EM.vDE()) {
            Drawable Is = Eq.Is(getContext(), this.eAq);
            if (Is != null) {
                ((ImageView) this.sWS).setBackground(Is);
            }
            ((ImageView) this.sWS).setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            int EM = iEF.EM(getContext(), "tt_reward_full_feedback");
            if (EM > 0) {
                ((ImageView) this.sWS).setImageResource(EM);
            }
            return true;
        }
        ((TextView) this.sWS).setText(getText());
        this.sWS.setTextAlignment(this.eAq.Da());
        ((TextView) this.sWS).setTextColor(this.eAq.bTR());
        ((TextView) this.sWS).setTextSize(this.eAq.eV());
        this.sWS.setBackground(getBackgroundDrawable());
        if (!this.eAq.HO()) {
            ((TextView) this.sWS).setMaxLines(1);
            ((TextView) this.sWS).setGravity(17);
            ((TextView) this.sWS).setEllipsize(TextUtils.TruncateAt.END);
        } else {
            int iEF = this.eAq.iEF();
            if (iEF > 0) {
                ((TextView) this.sWS).setLines(iEF);
                ((TextView) this.sWS).setEllipsize(TextUtils.TruncateAt.END);
            }
        }
        this.sWS.setPadding((int) bTR.Is(EM.Is(), (float) this.eAq.Eq()), (int) bTR.Is(EM.Is(), (float) this.eAq.vDE()), (int) bTR.Is(EM.Is(), (float) this.eAq.EM()), (int) bTR.Is(EM.Is(), (float) this.eAq.Is()));
        ((TextView) this.sWS).setGravity(17);
        return true;
    }

    public String getText() {
        return iEF.Is(EM.Is(), "tt_reward_feedback");
    }
}
