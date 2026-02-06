package com.bytedance.sdk.openadsdk.Bm;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.sdk.component.utils.iEF;
import com.bytedance.sdk.openadsdk.core.eV.Da;
import com.bytedance.sdk.openadsdk.core.eV.EM;
import com.bytedance.sdk.openadsdk.core.eV.Eq;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.uQ;
import com.bytedance.sdk.openadsdk.utils.PLq;

public abstract class nO extends Eq {
    protected Da EM;
    protected uQ Eq;
    protected Eq Is;
    protected Da eV;
    protected Da rJU;
    protected EM vDE;

    public nO(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Is(context);
    }

    public PAGLogoView Da(Context context) {
        PAGLogoView pAGLogoView = new PAGLogoView(context);
        pAGLogoView.setId(520093739);
        return pAGLogoView;
    }

    public Da EM(Context context) {
        Da da = new Da(context);
        da.setBackground(PLq.Is(context, "tt_backup_btn_1"));
        da.setGravity(17);
        da.setText(iEF.Is(context, "tt_video_download_apk"));
        da.setTextColor(-1);
        da.setTextSize(2, 14.0f);
        return da;
    }

    public Da Eq(Context context) {
        Da da = new Da(context);
        da.setEllipsize(TextUtils.TruncateAt.END);
        da.setMaxLines(1);
        da.setSingleLine();
        da.setTextColor(Color.parseColor("#FF999999"));
        da.setTextSize(2, 12.0f);
        return da;
    }

    public abstract void Is(Context context);

    public uQ bTR(Context context) {
        uQ uQVar = new uQ(context);
        uQVar.setScaleType(ImageView.ScaleType.FIT_XY);
        uQVar.setBackgroundColor(0);
        return uQVar;
    }

    public Eq eV(Context context) {
        return new Eq(context);
    }

    public FrameLayout getTtAdContainer() {
        return this.Is;
    }

    public TextView getTtFullAdAppName() {
        return this.EM;
    }

    public TextView getTtFullAdDesc() {
        return this.eV;
    }

    public TextView getTtFullAdDownload() {
        return this.rJU;
    }

    public uQ getTtFullAdIcon() {
        return this.Eq;
    }

    public ImageView getTtFullImg() {
        return this.vDE;
    }

    public EM rJU(Context context) {
        EM em = new EM(context);
        em.setScaleType(ImageView.ScaleType.FIT_CENTER);
        return em;
    }

    public Da vDE(Context context) {
        Da da = new Da(context);
        da.setEllipsize(TextUtils.TruncateAt.END);
        da.setMaxLines(1);
        da.setTextColor(Color.parseColor("#FF999999"));
        da.setTextSize(2, 16.0f);
        return da;
    }
}
