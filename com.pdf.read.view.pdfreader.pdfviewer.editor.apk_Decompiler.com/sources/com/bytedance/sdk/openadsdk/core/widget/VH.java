package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.iEF;
import com.bytedance.sdk.openadsdk.ID.vDE;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.core.eV.Da;
import com.bytedance.sdk.openadsdk.core.eV.eV;
import com.bytedance.sdk.openadsdk.core.model.SSI;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.vDE.Is;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import com.bytedance.sdk.openadsdk.utils.PLq;
import com.bytedance.sdk.openadsdk.utils.YWK;

public class VH extends FrameLayout {
    /* access modifiers changed from: private */
    public feP Da;
    private YWK EM;
    private TextView Eq;
    private boolean Is;
    private Is PLq;
    /* access modifiers changed from: private */
    public String VH;
    private Da bTR;
    private TextView eV;
    private boolean nO;
    private PAGLogoView rJU;
    private uQ vDE;

    public VH(@NonNull Context context) {
        super(context);
        setVisibility(8);
        setId(YWK.cq);
    }

    public void setClickListener(Is is) {
        this.PLq = is;
        TextView textView = this.eV;
        if (textView != null) {
            textView.setOnClickListener(is);
            this.eV.setOnTouchListener(this.PLq);
        }
    }

    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 0) {
            Is();
        }
    }

    private void vDE() {
        FrameLayout.LayoutParams layoutParams;
        Context context = getContext();
        boolean z = this.Da.rXH() == 1;
        setBackgroundColor(-16777216);
        eV eVVar = new eV(context);
        eVVar.setGravity(1);
        eVVar.setOrientation(1);
        if (z) {
            layoutParams = new FrameLayout.LayoutParams(-1, -2);
        } else {
            layoutParams = new FrameLayout.LayoutParams(Ayh.vDE(context, 327.0f), -2);
        }
        layoutParams.gravity = 17;
        int vDE2 = Ayh.vDE(context, 24.0f);
        layoutParams.rightMargin = vDE2;
        layoutParams.leftMargin = vDE2;
        addView(eVVar, layoutParams);
        uQ uQVar = new uQ(context);
        this.vDE = uQVar;
        uQVar.setBackgroundColor(0);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(Ayh.vDE(context, 80.0f), Ayh.vDE(context, 80.0f));
        layoutParams2.bottomMargin = Ayh.vDE(context, 12.0f);
        eVVar.addView(this.vDE, layoutParams2);
        Da da = new Da(context);
        this.Eq = da;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        da.setEllipsize(truncateAt);
        this.Eq.setGravity(17);
        this.Eq.setMaxLines(2);
        this.Eq.setMaxWidth(Ayh.vDE(context, 180.0f));
        this.Eq.setTextColor(-1);
        this.Eq.setTextSize(2, 24.0f);
        eVVar.addView(this.Eq, new LinearLayout.LayoutParams(-1, -2));
        Da da2 = new Da(context);
        this.bTR = da2;
        da2.setEllipsize(truncateAt);
        this.bTR.setGravity(17);
        this.bTR.setMaxLines(2);
        this.bTR.setTextColor(Color.parseColor("#BFFFFFFF"));
        this.bTR.setTextSize(2, 16.0f);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.topMargin = Ayh.vDE(context, 8.0f);
        eVVar.addView(this.bTR, layoutParams3);
        this.EM = new YWK(context, true);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, Ayh.vDE(context, 16.0f));
        layoutParams4.topMargin = Ayh.vDE(context, 12.0f);
        this.EM.setVisibility(8);
        eVVar.addView(this.EM, layoutParams4);
        Da da3 = new Da(context);
        this.eV = da3;
        da3.setId(520093707);
        this.eV.setGravity(17);
        this.eV.setText(iEF.Is(context, "tt_video_download_apk"));
        this.eV.setTextColor(-1);
        this.eV.setTextSize(2, 16.0f);
        this.eV.setBackground(PLq.Is(context, "tt_reward_full_video_backup_btn_bg"));
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, Ayh.vDE(context, 44.0f));
        layoutParams5.topMargin = Ayh.vDE(context, 54.0f);
        eVVar.addView(this.eV, layoutParams5);
        if (!this.nO && this.Da.AXT() && SSI.Eq(this.Da)) {
            this.eV.setVisibility(8);
        }
        this.rJU = PAGLogoView.createPAGLogoViewByMaterial(context, this.Da);
        FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(-2, Ayh.vDE(context, 14.0f));
        layoutParams6.gravity = 8388691;
        layoutParams6.leftMargin = Ayh.vDE(context, 18.0f);
        if (z) {
            layoutParams6.bottomMargin = Ayh.vDE(context, 61.0f);
        } else {
            layoutParams6.bottomMargin = Ayh.vDE(context, 24.0f);
        }
        addView(this.rJU, layoutParams6);
    }

    public void Is(feP fep, String str, Is is, boolean z) {
        this.Da = fep;
        this.VH = str;
        this.nO = z;
        this.PLq = is;
    }

    private void Is() {
        if (!this.Is) {
            this.Is = true;
            vDE();
            this.eV.setOnClickListener(this.PLq);
            this.eV.setOnTouchListener(this.PLq);
            String tXw = this.Da.tXw();
            if (!TextUtils.isEmpty(tXw)) {
                this.eV.setText(tXw);
            }
            if (!(this.vDE == null || this.Da.Kc() == null || TextUtils.isEmpty(this.Da.Kc().Is()))) {
                vDE.Is().Is(this.Da.Kc(), (ImageView) this.vDE, this.Da);
            }
            YWK ywk = this.EM;
            if (ywk != null) {
                Ayh.Is((TextView) null, ywk, this.Da);
                if (this.Da.Ucx() != null) {
                    this.EM.setVisibility(0);
                }
            }
            if (this.Eq != null) {
                if (this.Da.Ucx() != null && !TextUtils.isEmpty(this.Da.Ucx().vDE())) {
                    this.Eq.setText(this.Da.Ucx().vDE());
                } else if (!TextUtils.isEmpty(this.Da.ob())) {
                    this.Eq.setText(this.Da.ob());
                } else {
                    this.Eq.setVisibility(8);
                }
            }
            if (this.bTR != null) {
                String qw = this.Da.qw();
                if (!TextUtils.isEmpty(qw)) {
                    this.bTR.setText(qw);
                } else {
                    this.bTR.setVisibility(8);
                }
            }
            this.rJU.setOnClickListener(new View.OnClickListener() {
                public void onClick(View view) {
                    try {
                        TTWebsiteActivity.Is(VH.this.getContext(), VH.this.Da, VH.this.VH);
                    } catch (Throwable unused) {
                    }
                }
            });
        }
    }
}
