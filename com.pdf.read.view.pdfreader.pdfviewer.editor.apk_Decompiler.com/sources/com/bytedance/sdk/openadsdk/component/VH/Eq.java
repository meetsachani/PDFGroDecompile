package com.bytedance.sdk.openadsdk.component.VH;

import android.content.Context;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.eV.Da;
import com.bytedance.sdk.openadsdk.core.eV.EM;
import com.bytedance.sdk.openadsdk.core.eV.bTR;
import com.bytedance.sdk.openadsdk.core.eV.eV;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.YWK;
import com.bytedance.sdk.openadsdk.core.widget.uQ;

public abstract class Eq extends bTR {
    final bTR Da;
    PAGLogoView EM;
    EM Eq;
    EM Is;
    Da PLq;
    uQ VH;
    Da bTR;
    com.bytedance.sdk.openadsdk.core.widget.Eq eAq;
    Da eV;
    Da nO;
    uQ rJU;
    com.bytedance.sdk.openadsdk.core.eV.Eq vDE;

    public Eq(Context context) {
        super(context);
        this.Da = new bTR(context);
    }

    public abstract EM getAdIconView();

    public PAGLogoView getAdLogo() {
        return this.EM;
    }

    public abstract Da getAdTitleTextView();

    public EM getBackImage() {
        return this.Is;
    }

    public Da getClickButton() {
        return this.eV;
    }

    public Da getContent() {
        return this.PLq;
    }

    public com.bytedance.sdk.openadsdk.core.widget.Eq getDspAdChoice() {
        return this.eAq;
    }

    public uQ getHostAppIcon() {
        return this.rJU;
    }

    public Da getHostAppName() {
        return this.bTR;
    }

    public uQ getIconOnlyView() {
        return this.VH;
    }

    public EM getImageView() {
        return this.Eq;
    }

    public eV getOverlayLayout() {
        return null;
    }

    public abstract YWK getScoreBar();

    public Da getTitle() {
        return this.nO;
    }

    public Da getTopCountDown() {
        bTR btr = this.Da;
        if (btr != null) {
            return btr.getTopCountDown();
        }
        return null;
    }

    public View getTopDisLike() {
        bTR btr = this.Da;
        if (btr != null) {
            return btr.getTopDislike();
        }
        return null;
    }

    public EM getTopSkip() {
        bTR btr = this.Da;
        if (btr != null) {
            return btr.getTopSkip();
        }
        return null;
    }

    public abstract View getUserInfo();

    public com.bytedance.sdk.openadsdk.core.eV.Eq getVideoContainer() {
        return this.vDE;
    }
}
