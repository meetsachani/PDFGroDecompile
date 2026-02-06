package com.bytedance.sdk.openadsdk.component.VH;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.adexpress.EM.vDE;
import com.bytedance.sdk.component.utils.iEF;
import com.bytedance.sdk.openadsdk.core.eV.Da;
import com.bytedance.sdk.openadsdk.core.eV.Eq;
import com.bytedance.sdk.openadsdk.core.eV.eV;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.YWK;
import com.bytedance.sdk.openadsdk.core.widget.uQ;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import com.bytedance.sdk.openadsdk.utils.PLq;
import oOOO0O0O.o00oO0o.C3038OoooO;

public class EM extends Eq {
    private final YWK Bm;
    private final com.bytedance.sdk.openadsdk.core.eV.EM YWK;
    private final Da sWS;
    private final eV uQ;
    private final Eq vZ;

    public static final class Is extends Drawable {
        private static final int eV = Color.parseColor("#b0000000");
        private static final int rJU = Color.parseColor("#40000000");
        private final boolean EM;
        private final Path Eq = new Path();
        private final RectF Is = new RectF();
        private final Paint vDE = new Paint();

        public Is(Context context) {
            this.EM = vDE.Is(context);
        }

        public void draw(@NonNull Canvas canvas) {
            canvas.drawPath(this.Eq, this.vDE);
        }

        public int getOpacity() {
            return -3;
        }

        public void onBoundsChange(@NonNull Rect rect) {
            float[] fArr;
            super.onBoundsChange(rect);
            this.Is.set(rect);
            this.Eq.reset();
            int height = rect.height() / 2;
            Path path = this.Eq;
            RectF rectF = this.Is;
            if (this.EM) {
                float f = (float) height;
                fArr = new float[]{f, f, 0.0f, 0.0f, 0.0f, 0.0f, f, f};
            } else {
                float f2 = (float) height;
                fArr = new float[]{0.0f, 0.0f, f2, f2, f2, f2, 0.0f, 0.0f};
            }
            path.addRoundRect(rectF, fArr, Path.Direction.CW);
            float f3 = (float) rect.right;
            boolean z = this.EM;
            this.vDE.setShader(new LinearGradient(0.0f, 0.0f, f3, 0.0f, new int[]{z ? rJU : eV, z ? eV : rJU}, (float[]) null, Shader.TileMode.CLAMP));
        }

        public void setAlpha(int i) {
        }

        public void setColorFilter(@Nullable ColorFilter colorFilter) {
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public EM(Context context, feP fep) {
        super(context);
        Context context2 = context;
        setId(520093753);
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        setBackgroundColor(0);
        int vDE = Ayh.vDE(context2, 8.0f);
        int vDE2 = Ayh.vDE(context2, 9.0f);
        int vDE3 = Ayh.vDE(context2, 10.0f);
        int vDE4 = Ayh.vDE(context2, 40.0f);
        com.bytedance.sdk.openadsdk.core.widget.Eq eq = new com.bytedance.sdk.openadsdk.core.widget.Eq(context2);
        this.eAq = eq;
        eq.setPadding(vDE2, 0, vDE2, 0);
        this.eAq.setScaleType(ImageView.ScaleType.FIT_CENTER);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(Ayh.vDE(context2, 32.0f), Ayh.vDE(context2, 14.0f));
        layoutParams.addRule(12);
        layoutParams.addRule(11);
        layoutParams.setMargins(0, 0, vDE3, vDE3);
        this.eAq.setLayoutParams(layoutParams);
        Eq eq2 = new Eq(context2);
        this.vZ = eq2;
        eq2.setBackgroundColor(-1);
        eq2.setId(520093758);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, Ayh.vDE(context2, 107.0f));
        layoutParams2.addRule(12);
        eq2.setLayoutParams(layoutParams2);
        eV eVVar = new eV(context2);
        eVVar.setOrientation(0);
        eVVar.setGravity(16);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 17;
        eVVar.setLayoutParams(layoutParams3);
        eq2.addView(eVVar);
        uQ uQVar = new uQ(context2);
        this.rJU = uQVar;
        uQVar.setId(520093759);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(vDE4, vDE4);
        layoutParams4.rightMargin = vDE;
        layoutParams4.setMarginEnd(vDE);
        this.rJU.setLayoutParams(layoutParams4);
        Da da = new Da(context2);
        this.bTR = da;
        da.setId(520093761);
        this.bTR.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        Da da2 = this.bTR;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        da2.setEllipsize(truncateAt);
        this.bTR.setMaxLines(2);
        this.bTR.setTextColor(Color.parseColor("#161823"));
        this.bTR.setTextSize(30.0f);
        eVVar.addView(this.rJU);
        eVVar.addView(this.bTR);
        Eq eq3 = new Eq(context2);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams5.addRule(2, eq2.getId());
        layoutParams5.addRule(10);
        eq3.setLayoutParams(layoutParams5);
        com.bytedance.sdk.openadsdk.core.eV.EM em = new com.bytedance.sdk.openadsdk.core.eV.EM(context2);
        this.Is = em;
        em.setId(520093754);
        this.Is.setScaleType(ImageView.ScaleType.CENTER_CROP);
        eq3.addView(this.Is, new FrameLayout.LayoutParams(-1, -1));
        Eq eq4 = new Eq(context2);
        this.vDE = eq4;
        eq4.setId(520093755);
        FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams6.gravity = 17;
        eq3.addView(this.vDE, layoutParams6);
        com.bytedance.sdk.openadsdk.core.eV.EM em2 = new com.bytedance.sdk.openadsdk.core.eV.EM(context2);
        this.Eq = em2;
        em2.setId(520093756);
        eq3.addView(this.Eq, new FrameLayout.LayoutParams(-1, -1));
        Da da3 = new Da(context2);
        this.eV = da3;
        da3.setId(520093717);
        this.eV.setBackground(PLq.Is(context2, Color.parseColor("#b3000000"), 24));
        this.eV.setEllipsize(truncateAt);
        this.eV.setGravity(17);
        this.eV.setSingleLine(true);
        this.eV.setText(iEF.Is(context2, "tt_video_download_apk"));
        this.eV.setTextColor(-1);
        this.eV.setTextSize(1, 16.0f);
        this.eV.setTag("open_ad_click_button_tag");
        FrameLayout.LayoutParams layoutParams7 = new FrameLayout.LayoutParams(Ayh.vDE(context2, 236.0f), Ayh.vDE(context2, 48.0f));
        layoutParams7.gravity = 81;
        layoutParams7.bottomMargin = Ayh.vDE(context2, 32.0f);
        eq3.addView(this.eV, layoutParams7);
        eV eVVar2 = new eV(context2);
        this.uQ = eVVar2;
        eVVar2.setOrientation(0);
        eVVar2.setGravity(16);
        eVVar2.setBackground(new Is(context2));
        eVVar2.setPadding(Ayh.vDE(context2, 16.0f), Ayh.vDE(context2, 8.0f), Ayh.vDE(context2, 16.0f), Ayh.vDE(context2, 8.0f));
        RelativeLayout.LayoutParams BsUTWEAMAI = C3038OoooO.BsUTWEAMAI(-2, -2, 10);
        BsUTWEAMAI.topMargin = Ayh.vDE(context2, 90.0f);
        eVVar2.setLayoutParams(BsUTWEAMAI);
        uQ uQVar2 = new uQ(context2);
        this.YWK = uQVar2;
        eVVar2.addView(uQVar2, new LinearLayout.LayoutParams(Ayh.vDE(context2, 36.0f), Ayh.vDE(context2, 36.0f)));
        eV eVVar3 = new eV(context2);
        eVVar3.setOrientation(1);
        LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams8.leftMargin = Ayh.vDE(context2, 8.0f);
        eVVar2.addView(eVVar3, layoutParams8);
        Da da4 = new Da(context2);
        this.sWS = da4;
        da4.setTextColor(-1);
        eVVar3.addView(da4, new LinearLayout.LayoutParams(-2, -2));
        YWK ywk = new YWK(context2, true);
        this.Bm = ywk;
        eVVar3.addView(ywk, new LinearLayout.LayoutParams(-2, -2));
        PAGLogoView createPAGLogoViewByMaterial = PAGLogoView.createPAGLogoViewByMaterial(context, fep);
        this.EM = createPAGLogoViewByMaterial;
        createPAGLogoViewByMaterial.setId(520093757);
        FrameLayout.LayoutParams layoutParams9 = new FrameLayout.LayoutParams(-2, Ayh.vDE(context2, 14.0f));
        layoutParams9.gravity = 83;
        eq3.addView(this.EM, layoutParams9);
        addView(eq3);
        addView(this.eAq);
        addView(eq2);
        addView(this.Da);
        addView(eVVar2);
    }

    public com.bytedance.sdk.openadsdk.core.eV.EM getAdIconView() {
        return this.YWK;
    }

    public Da getAdTitleTextView() {
        return this.sWS;
    }

    public eV getOverlayLayout() {
        return this.uQ;
    }

    public YWK getScoreBar() {
        return this.Bm;
    }

    public View getUserInfo() {
        return this.vZ;
    }
}
