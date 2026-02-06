package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.core.eV.Da;
import com.bytedance.sdk.openadsdk.utils.Ayh;

public class bTR extends com.bytedance.sdk.openadsdk.core.eV.bTR {
    private Da EM;
    private Da Eq;
    private uQ Is;
    private boolean bTR;
    private PAGLogoView eV;
    private boolean rJU;
    private Da vDE;

    public bTR(Context context) {
        super(context);
        setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        if (Is()) {
            vDE();
        }
    }

    public boolean Is() {
        return true;
    }

    @Nullable
    public Da getDownloadButton() {
        return this.EM;
    }

    @Nullable
    public Da getLoadingProgressBar() {
        return this.Eq;
    }

    public void setProgress(int i) {
        Da da = this.Eq;
        if (da != null) {
            da.setProgress(i);
        }
    }

    public void vDE() {
        if (!this.rJU) {
            this.rJU = true;
            Context context = getContext();
            setBackgroundColor(Color.parseColor("#2E2E2E"));
            LinearLayout linearLayout = new LinearLayout(context);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
            layoutParams.addRule(13);
            linearLayout.setLayoutParams(layoutParams);
            linearLayout.setGravity(17);
            linearLayout.setOrientation(1);
            uQ uQVar = new uQ(context);
            this.Is = uQVar;
            uQVar.setId(520093745);
            int vDE2 = Ayh.vDE(context, 64.0f);
            this.Is.setLayoutParams(new RelativeLayout.LayoutParams(vDE2, vDE2));
            Da da = new Da(context);
            this.vDE = da;
            da.setId(520093746);
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(Ayh.vDE(context, 219.0f), -2);
            layoutParams2.topMargin = Ayh.vDE(context, 16.0f);
            this.vDE.setLayoutParams(layoutParams2);
            this.vDE.setEllipsize(TextUtils.TruncateAt.END);
            this.vDE.setGravity(17);
            this.vDE.setMaxWidth(Ayh.vDE(context, 150.0f));
            this.vDE.setMaxLines(2);
            this.vDE.setTextColor(-1);
            this.vDE.setTextSize(1, 16.0f);
            Da da2 = new Da(context);
            this.Eq = da2;
            da2.setId(520093748);
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(Ayh.vDE(context, 219.0f), Ayh.vDE(context, 6.0f));
            layoutParams3.topMargin = Ayh.vDE(context, 24.0f);
            this.Eq.setLayoutParams(layoutParams3);
            this.EM = new Da(context);
            LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(Ayh.vDE(context, 138.0f), Ayh.vDE(context, 42.0f));
            layoutParams4.topMargin = Ayh.vDE(context, 48.0f);
            this.EM.setLayoutParams(layoutParams4);
            this.EM.setTextColor(-1);
            this.EM.setTextSize(16.0f);
            this.EM.setGravity(17);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setStroke(2, -1);
            gradientDrawable.setCornerRadius((float) (layoutParams4.height / 2));
            this.EM.setBackground(gradientDrawable);
            linearLayout.addView(this.Is);
            linearLayout.addView(this.vDE);
            linearLayout.addView(this.Eq);
            linearLayout.addView(this.EM);
            Is(context);
            addView(linearLayout);
            addView(this.eV);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0056  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x005e  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x007b  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0086  */
    /* JADX WARNING: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void Is(final com.bytedance.sdk.openadsdk.core.model.feP r9, int r10) {
        /*
            r8 = this;
            boolean r0 = r8.rJU
            if (r0 == 0) goto L_0x00e9
            if (r9 == 0) goto L_0x00e9
            boolean r0 = r8.bTR
            if (r0 == 0) goto L_0x000c
            goto L_0x00e9
        L_0x000c:
            r0 = 1
            r8.bTR = r0
            boolean r1 = r9.rmy()
            r2 = 8
            if (r1 != 0) goto L_0x004f
            com.bytedance.sdk.openadsdk.core.model.YWK r3 = r9.Kc()
            if (r3 == 0) goto L_0x004f
            com.bytedance.sdk.openadsdk.core.model.YWK r3 = r9.Kc()
            java.lang.String r3 = r3.Is()
            boolean r3 = android.text.TextUtils.isEmpty(r3)
            if (r3 != 0) goto L_0x004f
            com.bytedance.sdk.openadsdk.core.model.YWK r3 = r9.Kc()     // Catch:{ all -> 0x004f }
            com.bytedance.sdk.component.eV.nO r3 = com.bytedance.sdk.openadsdk.VH.EM.Is((com.bytedance.sdk.openadsdk.core.model.YWK) r3)     // Catch:{ all -> 0x004f }
            com.bytedance.sdk.component.eV.nO r3 = r3.Eq(r0)     // Catch:{ all -> 0x004f }
            com.bytedance.sdk.openadsdk.VH.vDE r4 = new com.bytedance.sdk.openadsdk.VH.vDE     // Catch:{ all -> 0x004f }
            com.bytedance.sdk.openadsdk.core.model.YWK r5 = r9.Kc()     // Catch:{ all -> 0x004f }
            java.lang.String r5 = r5.Is()     // Catch:{ all -> 0x004f }
            com.bytedance.sdk.openadsdk.utils.hi r6 = new com.bytedance.sdk.openadsdk.utils.hi     // Catch:{ all -> 0x004f }
            com.bytedance.sdk.openadsdk.core.widget.uQ r7 = r8.Is     // Catch:{ all -> 0x004f }
            r6.<init>(r7)     // Catch:{ all -> 0x004f }
            r4.<init>(r9, r5, r6)     // Catch:{ all -> 0x004f }
            r3.Is((com.bytedance.sdk.component.eV.YWK) r4)     // Catch:{ all -> 0x004f }
            goto L_0x0054
        L_0x004f:
            com.bytedance.sdk.openadsdk.core.widget.uQ r3 = r8.Is
            r3.setVisibility(r2)
        L_0x0054:
            if (r1 == 0) goto L_0x005e
            com.bytedance.sdk.openadsdk.core.eV.Da r1 = r8.vDE
            java.lang.String r2 = "Loading"
            r1.setText(r2)
            goto L_0x0077
        L_0x005e:
            java.lang.String r1 = r9.qw()
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 != 0) goto L_0x0072
            com.bytedance.sdk.openadsdk.core.eV.Da r1 = r8.vDE
            java.lang.String r2 = r9.qw()
            r1.setText(r2)
            goto L_0x0077
        L_0x0072:
            com.bytedance.sdk.openadsdk.core.eV.Da r1 = r8.vDE
            r1.setVisibility(r2)
        L_0x0077:
            com.bytedance.sdk.openadsdk.core.eV.Da r1 = r8.EM
            if (r1 == 0) goto L_0x0082
            java.lang.String r2 = r9.tXw()
            r1.setText(r2)
        L_0x0082:
            com.bytedance.sdk.openadsdk.core.widget.PAGLogoView r1 = r8.eV
            if (r1 == 0) goto L_0x00e9
            r1.initData((com.bytedance.sdk.openadsdk.core.model.feP) r9)
            com.bytedance.sdk.openadsdk.core.widget.PAGLogoView r1 = r8.eV
            com.bytedance.sdk.openadsdk.core.widget.bTR$1 r2 = new com.bytedance.sdk.openadsdk.core.widget.bTR$1
            r2.<init>(r9)
            r1.setOnClickListener(r2)
            com.bytedance.sdk.openadsdk.core.widget.PAGLogoView r9 = r8.eV
            android.view.ViewGroup$LayoutParams r9 = r9.getLayoutParams()
            android.view.ViewGroup$MarginLayoutParams r9 = (android.view.ViewGroup.MarginLayoutParams) r9
            r1 = 1103101952(0x41c00000, float:24.0)
            if (r10 != r0) goto L_0x00c2
            android.content.Context r10 = r8.getContext()
            r0 = 1115684864(0x42800000, float:64.0)
            int r10 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r10, (float) r0)
            r9.width = r10
            android.content.Context r10 = r8.getContext()
            int r10 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r10, (float) r1)
            r9.height = r10
            android.content.Context r10 = r8.getContext()
            r0 = 1114636288(0x42700000, float:60.0)
            int r10 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r10, (float) r0)
            r9.bottomMargin = r10
            goto L_0x00e4
        L_0x00c2:
            android.content.Context r10 = r8.getContext()
            r0 = 1109655552(0x42240000, float:41.0)
            int r10 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r10, (float) r0)
            r9.width = r10
            android.content.Context r10 = r8.getContext()
            r0 = 1097859072(0x41700000, float:15.0)
            int r10 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r10, (float) r0)
            r9.height = r10
            android.content.Context r10 = r8.getContext()
            int r10 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r10, (float) r1)
            r9.bottomMargin = r10
        L_0x00e4:
            com.bytedance.sdk.openadsdk.core.widget.PAGLogoView r10 = r8.eV
            r10.setLayoutParams(r9)
        L_0x00e9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.widget.bTR.Is(com.bytedance.sdk.openadsdk.core.model.feP, int):void");
    }

    public void Is(Context context) {
        this.eV = new PAGLogoView(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(Ayh.vDE(context, 64.0f), Ayh.vDE(context, 24.0f));
        layoutParams.bottomMargin = Ayh.vDE(context, 60.0f);
        layoutParams.addRule(14);
        layoutParams.addRule(12);
        this.eV.setLayoutParams(layoutParams);
    }
}
