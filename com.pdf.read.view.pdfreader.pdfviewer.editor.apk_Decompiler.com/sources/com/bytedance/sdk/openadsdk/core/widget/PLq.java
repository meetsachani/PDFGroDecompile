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
import com.bytedance.sdk.openadsdk.ID.vDE;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.core.eV.Da;
import com.bytedance.sdk.openadsdk.core.eV.eV;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.vDE.Is;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import com.bytedance.sdk.openadsdk.utils.YWK;

public class PLq extends FrameLayout {
    /* access modifiers changed from: private */
    public String Da;
    private YWK EM;
    private TextView Eq;
    private boolean Is;
    private Is VH;
    /* access modifiers changed from: private */
    public feP bTR;
    private PAGLogoView eV;
    private Da rJU;
    private uQ vDE;

    public PLq(@NonNull Context context) {
        super(context);
        setVisibility(8);
        setId(YWK.cXu);
    }

    public void setClickListener(Is is) {
        this.VH = is;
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
        boolean z = this.bTR.rXH() == 1;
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
        this.rJU = da2;
        da2.setEllipsize(truncateAt);
        this.rJU.setGravity(17);
        this.rJU.setMaxLines(2);
        this.rJU.setTextColor(Color.parseColor("#BFFFFFFF"));
        this.rJU.setTextSize(2, 16.0f);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.topMargin = Ayh.vDE(context, 8.0f);
        eVVar.addView(this.rJU, layoutParams3);
        this.EM = new YWK(context, true);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, Ayh.vDE(context, 16.0f));
        layoutParams4.topMargin = Ayh.vDE(context, 12.0f);
        this.EM.setVisibility(8);
        eVVar.addView(this.EM, layoutParams4);
        this.eV = PAGLogoView.createPAGLogoViewByMaterial(context, this.bTR);
        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(-2, Ayh.vDE(context, 14.0f));
        layoutParams5.gravity = 8388691;
        layoutParams5.leftMargin = Ayh.vDE(context, 18.0f);
        if (z) {
            layoutParams5.bottomMargin = Ayh.vDE(context, 61.0f);
        } else {
            layoutParams5.bottomMargin = Ayh.vDE(context, 24.0f);
        }
        addView(this.eV, layoutParams5);
    }

    public void Is(feP fep, String str, Is is) {
        this.bTR = fep;
        this.Da = str;
        this.VH = is;
    }

    private void Is() {
        if (!this.Is) {
            this.Is = true;
            vDE();
            if (!(this.vDE == null || this.bTR.Kc() == null || TextUtils.isEmpty(this.bTR.Kc().Is()))) {
                vDE.Is().Is(this.bTR.Kc(), (ImageView) this.vDE, this.bTR);
            }
            YWK ywk = this.EM;
            if (ywk != null) {
                Ayh.Is((TextView) null, ywk, this.bTR);
                if (this.bTR.Ucx() != null) {
                    this.EM.setVisibility(0);
                }
            }
            if (this.Eq != null) {
                if (this.bTR.Ucx() != null && !TextUtils.isEmpty(this.bTR.Ucx().vDE())) {
                    this.Eq.setText(this.bTR.Ucx().vDE());
                } else if (!TextUtils.isEmpty(this.bTR.ob())) {
                    this.Eq.setText(this.bTR.ob());
                } else {
                    this.Eq.setVisibility(8);
                }
            }
            if (this.rJU != null) {
                String qw = this.bTR.qw();
                if (!TextUtils.isEmpty(qw)) {
                    this.rJU.setText(qw);
                } else {
                    this.rJU.setVisibility(8);
                }
            }
            this.eV.setOnClickListener(new View.OnClickListener() {
                public void onClick(View view) {
                    try {
                        TTWebsiteActivity.Is(PLq.this.getContext(), PLq.this.bTR, PLq.this.Da);
                    } catch (Throwable unused) {
                    }
                }
            });
        }
    }
}
