package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.bytedance.sdk.component.adexpress.EM;
import com.bytedance.sdk.component.adexpress.EM.Eq;
import com.bytedance.sdk.component.adexpress.dynamic.EM.Da;
import com.bytedance.sdk.component.adexpress.dynamic.vDE;
import com.bytedance.sdk.component.utils.iEF;

public class YWK extends rJU implements vDE {
    public YWK(Context context, DynamicRootView dynamicRootView, Da da) {
        super(context, dynamicRootView, da);
        ImageView imageView = new ImageView(context);
        this.sWS = imageView;
        imageView.setTag(5);
        addView(this.sWS, getWidgetLayoutParams());
        dynamicRootView.setMuteListener(this);
        if (dynamicRootView.getRenderRequest() != null && !dynamicRootView.getRenderRequest().SSI()) {
            this.sWS.setVisibility(8);
            setVisibility(8);
        }
    }

    public boolean VH() {
        super.VH();
        if (EM.vDE()) {
            ((ImageView) this.sWS).setScaleType(ImageView.ScaleType.FIT_CENTER);
        } else {
            ((ImageView) this.sWS).setScaleType(ImageView.ScaleType.CENTER);
        }
        setSoundMute(this.Bm.mIsMute);
        if (EM.vDE()) {
            Drawable Is = Eq.Is(getContext(), this.eAq);
            if (Is == null) {
                return true;
            }
            ((ImageView) this.sWS).setBackground(Is);
            return true;
        }
        ((ImageView) this.sWS).setBackgroundDrawable(com.bytedance.sdk.component.adexpress.EM.Da.Is(0, Integer.valueOf(this.eAq.zN()), new int[]{this.Da / 2}, (int[]) null, (Integer) null, (Integer) null));
        return true;
    }

    public boolean eV() {
        return true;
    }

    public void setSoundMute(boolean z) {
        ((ImageView) this.sWS).setImageResource(EM.vDE() ? z ? iEF.EM(getContext(), "tt_reward_full_mute") : iEF.EM(getContext(), "tt_reward_full_unmute") : z ? iEF.EM(getContext(), "tt_mute") : iEF.EM(getContext(), "tt_unmute"));
        if (((ImageView) this.sWS).getDrawable() != null) {
            ((ImageView) this.sWS).getDrawable().setAutoMirrored(true);
        }
    }
}
