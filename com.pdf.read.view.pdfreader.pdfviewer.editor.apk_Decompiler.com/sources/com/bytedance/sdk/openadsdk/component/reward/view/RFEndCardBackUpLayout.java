package com.bytedance.sdk.openadsdk.component.reward.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.VH.rJU;
import com.bytedance.sdk.component.utils.iEF;
import com.bytedance.sdk.openadsdk.Dv.Is.Is.bTR;
import com.bytedance.sdk.openadsdk.ID.vDE;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.core.eV.Da;
import com.bytedance.sdk.openadsdk.core.eV.EM;
import com.bytedance.sdk.openadsdk.core.eV.Eq;
import com.bytedance.sdk.openadsdk.core.eV.eV;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.YWK;
import com.bytedance.sdk.openadsdk.core.widget.uQ;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import com.bytedance.sdk.openadsdk.utils.PLq;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

public class RFEndCardBackUpLayout extends Eq {
    private static final String TAG = "TTAD.RFEndCardBackUpL";
    /* access modifiers changed from: private */
    public com.bytedance.sdk.openadsdk.component.reward.Is.Is adContext;
    private PAGLogoView adLogo;
    private uQ ivIcon;
    private boolean mInit;
    private YWK rbScore;
    private int shownAdCount;
    private Da tvDesc;
    private Da tvDownload;
    private TextView tvTitle;

    public static final class Is extends Drawable {
        private final int Eq;
        Path Is = new Path();
        private final Drawable vDE;

        public Is(Context context) {
            this.vDE = iEF.Eq(context, "tt_ad_bg_header_gradient");
            this.Eq = Ayh.vDE(context, 8.0f);
        }

        public void draw(@NonNull Canvas canvas) {
            canvas.clipPath(this.Is);
            canvas.drawColor(-1);
            this.vDE.draw(canvas);
        }

        public int getOpacity() {
            return -3;
        }

        public void setAlpha(int i) {
        }

        public void setBounds(int i, int i2, int i3, int i4) {
            super.setBounds(i, i2, i3, i4);
            int intrinsicHeight = this.vDE.getIntrinsicHeight();
            float f = (float) i3;
            this.vDE.setBounds(i, i2, i3, (int) (((1.0f * f) / ((float) this.vDE.getIntrinsicWidth())) * ((float) intrinsicHeight)));
            this.Is.reset();
            Path path = this.Is;
            RectF rectF = new RectF(0.0f, 0.0f, f, (float) i4);
            int i5 = this.Eq;
            path.addRoundRect(rectF, (float) i5, (float) i5, Path.Direction.CCW);
        }

        public void setColorFilter(@Nullable ColorFilter colorFilter) {
        }
    }

    public RFEndCardBackUpLayout(Context context) {
        super(context);
        setVisibility(8);
        setId(com.bytedance.sdk.openadsdk.utils.YWK.cq);
    }

    private void bindDescData(Da da, feP fep) {
        if (da != null) {
            String Io = fep.Io();
            if (!TextUtils.isEmpty(Io)) {
                da.setText(Io);
            }
        }
    }

    private void bindIconData(EM em, feP fep) {
        if (em != null && fep.Kc() != null && !TextUtils.isEmpty(fep.Kc().Is())) {
            vDE.Is().Is(fep.Kc(), (ImageView) em, fep);
        }
    }

    private void bindTitleData(TextView textView, feP fep, String str) {
        if (textView == null) {
            return;
        }
        if (fep.Ucx() == null || TextUtils.isEmpty(fep.Ucx().vDE())) {
            textView.setText(str);
        } else {
            textView.setText(fep.Ucx().vDE());
        }
    }

    private void initData(feP fep, Da da) {
        setDownloadButtonData(da, fep, -1);
        bindIconData(this.ivIcon, fep);
        YWK ywk = this.rbScore;
        if (ywk != null) {
            Ayh.Is((TextView) null, ywk, fep);
            if (fep.Ucx() != null) {
                this.rbScore.setVisibility(0);
            }
        }
        if (this.tvTitle != null) {
            if (fep.Ucx() != null && !TextUtils.isEmpty(fep.Ucx().vDE())) {
                this.tvTitle.setText(fep.Ucx().vDE());
            } else if (!TextUtils.isEmpty(fep.ob())) {
                this.tvTitle.setText(fep.ob());
            } else {
                this.tvTitle.setVisibility(8);
            }
        }
        if (this.tvDesc != null) {
            String qw = fep.qw();
            if (!TextUtils.isEmpty(qw)) {
                this.tvDesc.setText(qw);
            } else {
                this.tvDesc.setVisibility(8);
            }
        }
        this.adLogo.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                try {
                    TTWebsiteActivity.Is(RFEndCardBackUpLayout.this.adContext.Vf, RFEndCardBackUpLayout.this.adContext.vDE, RFEndCardBackUpLayout.this.adContext.eV);
                } catch (Throwable unused) {
                }
            }
        });
    }

    private void initOneSlotMultipleAdsLayout() {
        Context context = getContext();
        setBackgroundColor(Color.parseColor("#C2FFFFFF"));
        eV eVVar = new eV(context);
        eVVar.setOrientation(1);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(Ayh.vDE(context, 16.0f), 0, Ayh.vDE(context, 16.0f), 0);
        layoutParams.gravity = 17;
        addView(eVVar, layoutParams);
        if (this.adContext.SFV == 2) {
            eV eVVar2 = new eV(context);
            eVVar2.setOrientation(0);
            eVVar.addView(eVVar2, new FrameLayout.LayoutParams(-1, -2));
            initOneSlotMultipleAdsLayoutLandscape(eVVar2, this.shownAdCount);
        } else if (this.shownAdCount == 2) {
            initOneSlotMultipleAdsLayoutForTwoAdVertical(eVVar);
        } else {
            initOneSlotMultipleAdsLayoutForThreeAdVertical(eVVar);
        }
        com.bytedance.sdk.openadsdk.component.reward.Is.Is is = this.adContext;
        PAGLogoView createPAGLogoViewByMaterial = PAGLogoView.createPAGLogoViewByMaterial(is.Vf, is.vDE);
        createPAGLogoViewByMaterial.setId(520093757);
        eVVar.addView(createPAGLogoViewByMaterial);
        createPAGLogoViewByMaterial.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                TTWebsiteActivity.Is(RFEndCardBackUpLayout.this.adContext.Vf, RFEndCardBackUpLayout.this.adContext.vDE, RFEndCardBackUpLayout.this.adContext.eV);
            }
        });
    }

    private void initOneSlotMultipleAdsLayoutForThreeAdVertical(eV eVVar) {
        feP fep = this.adContext.vDE;
        if (fep != null) {
            List<feP> eV = fep.vDE().eV();
            int i = 0;
            while (i < eV.size() && i < 3) {
                initSingleCardInThreeCardStyle(eVVar, eV.get(i), i);
                i++;
            }
        }
    }

    private void initOneSlotMultipleAdsLayoutForTwoAdVertical(eV eVVar) {
        feP fep = this.adContext.vDE;
        if (fep != null) {
            List<feP> eV = fep.vDE().eV();
            int i = 0;
            while (i < eV.size() && i < 2) {
                initSingleCardInTwoCardStyle(eVVar, eV.get(i), i);
                i++;
            }
        }
    }

    private void initOneSlotMultipleAdsLayoutLandscape(eV eVVar, int i) {
        feP fep = this.adContext.vDE;
        if (fep != null) {
            List<feP> eV = fep.vDE().eV();
            int i2 = 0;
            while (i2 < eV.size() && i2 < i && i2 < 3) {
                initSingleCardInTwoCardStyleLandscape(eVVar, eV.get(i2), i2, i);
                i2++;
            }
        }
    }

    private void initSingleCardInThreeCardStyle(eV eVVar, feP fep, int i) {
        Context context = getContext();
        eV eVVar2 = new eV(context);
        eVVar2.setOrientation(1);
        eVVar2.setGravity(1);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(0, i > 0 ? Ayh.vDE(context, 12.0f) : 0, 0, 0);
        eVVar2.setBackground(new Is(context));
        eVVar.addView(eVVar2, layoutParams);
        eV eVVar3 = new eV(context);
        eVVar3.setOrientation(0);
        eVVar3.setGravity(16);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.topMargin = Ayh.vDE(context, 20.0f);
        layoutParams2.leftMargin = Ayh.vDE(context, 17.0f);
        layoutParams2.rightMargin = Ayh.vDE(context, 30.0f);
        eVVar2.addView(eVVar3, layoutParams2);
        uQ uQVar = new uQ(context);
        eVVar3.addView(uQVar, new FrameLayout.LayoutParams(Ayh.vDE(context, 70.0f), Ayh.vDE(context, 63.0f)));
        bindIconData(uQVar, fep);
        eV eVVar4 = new eV(context);
        eVVar4.setOrientation(1);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.leftMargin = Ayh.vDE(context, 7.0f);
        eVVar3.addView(eVVar4, layoutParams3);
        Da da = new Da(context);
        da.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        da.setEllipsize(truncateAt);
        da.setTextSize(18.0f);
        da.setTextColor(Color.parseColor("#161823"));
        da.setGravity(8388611);
        da.setTypeface((Typeface) null, 1);
        eVVar4.addView(da, new FrameLayout.LayoutParams(-1, -2));
        bindTitleData(da, fep, fep.ob());
        Da da2 = new Da(context);
        da2.setSingleLine(true);
        da2.setEllipsize(truncateAt);
        da2.setTextSize(16.0f);
        da2.setTextColor(Color.parseColor("#80161823"));
        eVVar4.addView(da2, new FrameLayout.LayoutParams(-1, -2));
        bindDescData(da2, fep);
        eV eVVar5 = new eV(context);
        eVVar5.setOrientation(0);
        eVVar5.setGravity(16);
        eVVar4.addView(eVVar5, new FrameLayout.LayoutParams(-2, -2));
        Da da3 = new Da(context);
        da3.setTextSize(16.0f);
        da3.setTextColor(Color.parseColor("#80161823"));
        eVVar5.addView(da3, new ViewGroup.LayoutParams(-2, -2));
        YWK ywk = new YWK(context);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams4.leftMargin = Ayh.vDE(context, 8.0f);
        eVVar5.addView(ywk, layoutParams4);
        Ayh.Is((TextView) da3, ywk, fep, 18);
        Da da4 = new Da(context);
        da4.setGravity(17);
        da4.setId(520093707);
        da4.setText(iEF.Is(context, "tt_video_download_apk"));
        da4.setTextColor(-1);
        da4.setTextSize(2, 16.0f);
        da4.setBackground(PLq.Is(context, "tt_reward_full_video_backup_btn_bg"));
        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(-1, Ayh.vDE(context, 36.0f));
        layoutParams5.setMargins(Ayh.vDE(context, 20.0f), Ayh.vDE(context, 22.0f), Ayh.vDE(context, 20.0f), Ayh.vDE(context, 20.0f));
        eVVar2.addView(da4, layoutParams5);
        setDownloadButtonData(da4, fep, i);
    }

    private void initSingleCardInTwoCardStyle(eV eVVar, feP fep, int i) {
        Context context = getContext();
        eV eVVar2 = new eV(context);
        eVVar2.setOrientation(1);
        eVVar2.setGravity(1);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(0, i > 0 ? Ayh.vDE(context, 12.0f) : 0, 0, 0);
        eVVar2.setBackground(new Is(context));
        eVVar.addView(eVVar2, layoutParams);
        uQ uQVar = new uQ(context);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(Ayh.vDE(context, 70.0f), Ayh.vDE(context, 63.0f));
        layoutParams2.setMargins(0, Ayh.vDE(context, 24.0f), 0, Ayh.vDE(context, 12.0f));
        eVVar2.addView(uQVar, layoutParams2);
        bindIconData(uQVar, fep);
        Da da = new Da(context);
        da.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        da.setEllipsize(truncateAt);
        da.setTextSize(18.0f);
        da.setTextColor(Color.parseColor("#161823"));
        da.setGravity(17);
        da.setTypeface((Typeface) null, 1);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams3.setMargins(Ayh.vDE(context, 56.0f), 0, Ayh.vDE(context, 56.0f), 0);
        eVVar2.addView(da, layoutParams3);
        bindTitleData(da, fep, fep.ob());
        Da da2 = new Da(context);
        da2.setSingleLine(true);
        da2.setEllipsize(truncateAt);
        da2.setTextSize(16.0f);
        da2.setTextColor(Color.parseColor("#80161823"));
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams4.setMargins(Ayh.vDE(context, 56.0f), Ayh.vDE(context, 4.0f), Ayh.vDE(context, 56.0f), 0);
        eVVar2.addView(da2, layoutParams4);
        bindDescData(da2, fep);
        eV eVVar3 = new eV(context);
        eVVar3.setOrientation(0);
        eVVar3.setGravity(16);
        eVVar2.addView(eVVar3, new FrameLayout.LayoutParams(-2, -2));
        Da da3 = new Da(context);
        da3.setTextSize(16.0f);
        da3.setTextColor(Color.parseColor("#80161823"));
        eVVar3.addView(da3, new ViewGroup.LayoutParams(-2, -2));
        YWK ywk = new YWK(context);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams5.leftMargin = Ayh.vDE(context, 8.0f);
        eVVar3.addView(ywk, layoutParams5);
        Ayh.Is((TextView) da3, ywk, fep, 18);
        Da da4 = new Da(context);
        da4.setGravity(17);
        da4.setId(520093707);
        da4.setText(iEF.Is(context, "tt_video_download_apk"));
        da4.setTextColor(-1);
        da4.setTextSize(2, 16.0f);
        da4.setBackground(PLq.Is(context, "tt_reward_full_video_backup_btn_bg"));
        FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(-1, Ayh.vDE(context, 36.0f));
        layoutParams6.setMargins(Ayh.vDE(context, 20.0f), Ayh.vDE(context, 36.0f), Ayh.vDE(context, 20.0f), Ayh.vDE(context, 20.0f));
        eVVar2.addView(da4, layoutParams6);
        setDownloadButtonData(da4, fep, i);
    }

    private void initSingleCardInTwoCardStyleLandscape(eV eVVar, feP fep, int i, int i2) {
        feP fep2 = fep;
        int i3 = i;
        Context context = getContext();
        eV eVVar2 = new eV(context);
        eVVar2.setOrientation(1);
        eVVar2.setGravity(1);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2);
        layoutParams.weight = 1.0f;
        if (i3 > 0) {
            layoutParams.setMargins(Ayh.vDE(context, 12.0f), 0, 0, 0);
        }
        eVVar2.setBackground(new Is(context));
        eVVar.addView(eVVar2, layoutParams);
        eV eVVar3 = new eV(context);
        eVVar3.setOrientation(0);
        eVVar3.setGravity(48);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.topMargin = Ayh.vDE(context, 20.0f);
        layoutParams2.leftMargin = Ayh.vDE(context, 17.0f);
        layoutParams2.rightMargin = Ayh.vDE(context, 30.0f);
        eVVar2.addView(eVVar3, layoutParams2);
        uQ uQVar = new uQ(context);
        eVVar3.addView(uQVar, new FrameLayout.LayoutParams(Ayh.vDE(context, 44.0f), Ayh.vDE(context, 44.0f)));
        bindIconData(uQVar, fep2);
        eV eVVar4 = new eV(context);
        eVVar4.setOrientation(1);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.leftMargin = Ayh.vDE(context, 7.0f);
        eVVar3.addView(eVVar4, layoutParams3);
        Da da = new Da(context);
        da.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        da.setEllipsize(truncateAt);
        da.setTextSize(18.0f);
        da.setTextColor(Color.parseColor("#161823"));
        da.setGravity(8388611);
        da.setTypeface((Typeface) null, 1);
        eVVar4.addView(da, new FrameLayout.LayoutParams(-1, -2));
        bindTitleData(da, fep2, fep.ob());
        eV eVVar5 = new eV(context);
        eVVar5.setOrientation(0);
        eVVar5.setGravity(16);
        eVVar4.addView(eVVar5, new FrameLayout.LayoutParams(-2, -2));
        Da da2 = new Da(context);
        da2.setTextSize(16.0f);
        da2.setTextColor(Color.parseColor("#80161823"));
        eVVar5.addView(da2, new ViewGroup.LayoutParams(-2, -2));
        YWK ywk = new YWK(context);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams4.leftMargin = Ayh.vDE(context, 8.0f);
        eVVar5.addView(ywk, layoutParams4);
        Ayh.Is((TextView) da2, ywk, fep2, 18);
        Da da3 = new Da(context);
        if (i2 == 2) {
            da3.setSingleLine(true);
        } else {
            da3.setLines(2);
        }
        da3.setEllipsize(truncateAt);
        da3.setTextSize(16.0f);
        da3.setTextColor(Color.parseColor("#80161823"));
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, -2);
        int i4 = layoutParams2.leftMargin;
        layoutParams5.rightMargin = i4;
        layoutParams5.leftMargin = i4;
        layoutParams5.topMargin = Ayh.vDE(context, 12.0f);
        eVVar2.addView(da3, layoutParams5);
        bindDescData(da3, fep2);
        Da da4 = new Da(context);
        da4.setGravity(17);
        da4.setId(520093707);
        da4.setText(iEF.Is(context, "tt_video_download_apk"));
        da4.setTextColor(-1);
        da4.setTextSize(2, 16.0f);
        da4.setBackground(PLq.Is(context, "tt_reward_full_video_backup_btn_bg"));
        FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(-1, Ayh.vDE(context, 36.0f));
        layoutParams6.setMargins(Ayh.vDE(context, 20.0f), Ayh.vDE(context, 22.0f), Ayh.vDE(context, 20.0f), Ayh.vDE(context, 20.0f));
        eVVar2.addView(da4, layoutParams6);
        setDownloadButtonData(da4, fep2, i3);
    }

    private void initViews() {
        com.bytedance.sdk.openadsdk.activity.Da da;
        if (!this.mInit) {
            this.mInit = true;
            if (!this.adContext.vDE.sp() || (da = this.adContext.Pal) == null || !da.Ayh() || this.shownAdCount <= 1) {
                feP fep = this.adContext.vDE;
                if (fep.sZy()) {
                    initViewsForVast();
                    return;
                }
                initViewsDefault();
                initData(fep, this.tvDownload);
                return;
            }
            initOneSlotMultipleAdsLayout();
        }
    }

    private void initViewsDefault() {
        Context context = getContext();
        boolean z = this.adContext.vDE.rXH() == 1;
        setBackgroundColor(-16777216);
        eV eVVar = new eV(context);
        eVVar.setGravity(1);
        eVVar.setOrientation(1);
        FrameLayout.LayoutParams layoutParams = z ? new FrameLayout.LayoutParams(-1, -2) : new FrameLayout.LayoutParams(Ayh.vDE(context, 327.0f), -2);
        layoutParams.gravity = 17;
        int vDE = Ayh.vDE(context, 24.0f);
        layoutParams.rightMargin = vDE;
        layoutParams.leftMargin = vDE;
        addView(eVVar, layoutParams);
        uQ uQVar = new uQ(context);
        this.ivIcon = uQVar;
        uQVar.setBackgroundColor(0);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(Ayh.vDE(context, 80.0f), Ayh.vDE(context, 80.0f));
        layoutParams2.bottomMargin = Ayh.vDE(context, 12.0f);
        eVVar.addView(this.ivIcon, layoutParams2);
        Da da = new Da(context);
        this.tvTitle = da;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        da.setEllipsize(truncateAt);
        this.tvTitle.setGravity(17);
        this.tvTitle.setMaxLines(2);
        this.tvTitle.setMaxWidth(Ayh.vDE(context, 180.0f));
        this.tvTitle.setTextColor(-1);
        this.tvTitle.setTextSize(2, 24.0f);
        eVVar.addView(this.tvTitle, new LinearLayout.LayoutParams(-1, -2));
        Da da2 = new Da(context);
        this.tvDesc = da2;
        da2.setEllipsize(truncateAt);
        this.tvDesc.setGravity(17);
        this.tvDesc.setMaxLines(2);
        this.tvDesc.setTextColor(Color.parseColor("#BFFFFFFF"));
        this.tvDesc.setTextSize(2, 16.0f);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.topMargin = Ayh.vDE(context, 8.0f);
        eVVar.addView(this.tvDesc, layoutParams3);
        this.rbScore = new YWK(context, true);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, Ayh.vDE(context, 16.0f));
        layoutParams4.topMargin = Ayh.vDE(context, 12.0f);
        this.rbScore.setVisibility(8);
        eVVar.addView(this.rbScore, layoutParams4);
        Da da3 = new Da(context);
        this.tvDownload = da3;
        da3.setId(520093707);
        this.tvDownload.setGravity(17);
        this.tvDownload.setText(iEF.Is(context, "tt_video_download_apk"));
        this.tvDownload.setTextColor(-1);
        this.tvDownload.setTextSize(2, 16.0f);
        this.tvDownload.setBackground(PLq.Is(context, "tt_reward_full_video_backup_btn_bg"));
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, Ayh.vDE(context, 44.0f));
        layoutParams5.topMargin = Ayh.vDE(context, 54.0f);
        eVVar.addView(this.tvDownload, layoutParams5);
        this.adLogo = PAGLogoView.createPAGLogoViewByMaterial(context, this.adContext.vDE);
        FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(-2, Ayh.vDE(context, 14.0f));
        layoutParams6.gravity = 8388691;
        layoutParams6.leftMargin = Ayh.vDE(context, 18.0f);
        if (z) {
            layoutParams6.bottomMargin = Ayh.vDE(context, 61.0f);
        } else {
            layoutParams6.bottomMargin = Ayh.vDE(context, 24.0f);
        }
        addView(this.adLogo, layoutParams6);
    }

    private void initViewsForVast() {
        Context context = getContext();
        setBackgroundColor(-16777216);
        EM em = new EM(context);
        em.setId(com.bytedance.sdk.openadsdk.utils.YWK.Da);
        em.setVisibility(8);
        addView(em, new FrameLayout.LayoutParams(-1, -1));
        rJU rju = new rJU(context, true);
        rju.setVisibility(8);
        rju.setId(com.bytedance.sdk.openadsdk.utils.YWK.VH);
        addView(rju, new FrameLayout.LayoutParams(-1, -1));
    }

    private void setDownloadButtonData(Da da, feP fep, int i) {
        com.bytedance.sdk.openadsdk.component.reward.Is.Is is = this.adContext;
        com.bytedance.sdk.openadsdk.core.vDE.eV Is2 = is.zN.Is(is, fep);
        com.bytedance.sdk.openadsdk.component.reward.Is.Is is2 = this.adContext;
        Is2.Is(bTR.Is(is2.Vf, is2.eV));
        if (i != -1) {
            HashMap hashMap = new HashMap();
            int i2 = i + 1;
            hashMap.put("ad_show_order", Integer.valueOf(i2));
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("ad_show_order", i2);
                hashMap.put("pag_json_data", jSONObject.toString());
            } catch (Throwable unused) {
            }
            Is2.Is((Map<String, Object>) hashMap);
        }
        da.setOnClickListener(Is2);
        da.setOnTouchListener(Is2);
        String tXw = fep.tXw();
        if (!TextUtils.isEmpty(tXw)) {
            da.setText(tXw);
        }
    }

    public void init(com.bytedance.sdk.openadsdk.component.reward.Is.Is is) {
        this.adContext = is;
        if (is.vDE.sZy()) {
            initViews();
        }
    }

    public void setShownAdCount(int i) {
        this.shownAdCount = i;
    }

    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 0) {
            initViews();
        }
    }
}
