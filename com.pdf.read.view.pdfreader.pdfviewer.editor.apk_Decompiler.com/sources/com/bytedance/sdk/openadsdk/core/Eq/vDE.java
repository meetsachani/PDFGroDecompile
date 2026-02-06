package com.bytedance.sdk.openadsdk.core.Eq;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.adexpress.Eq;
import com.bytedance.sdk.component.utils.iEF;
import com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract;
import com.bytedance.sdk.openadsdk.activity.TTDelegateActivity;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.Da.Da;
import com.bytedance.sdk.openadsdk.core.Da.Dv;
import com.bytedance.sdk.openadsdk.core.Da.ID;
import com.bytedance.sdk.openadsdk.core.Da.ySz;
import com.bytedance.sdk.openadsdk.core.eAq.vDE.rJU;
import com.bytedance.sdk.openadsdk.core.model.Bm;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.YWK;
import com.bytedance.sdk.openadsdk.core.widget.eAq;
import com.bytedance.sdk.openadsdk.core.widget.uQ;
import com.bytedance.sdk.openadsdk.core.widget.vZ;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import com.bytedance.sdk.openadsdk.utils.PLq;
import com.google.logging.type.LogSeverity;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.List;
import oOOO0O0O.o0O0OOO.C3788BsUTWEAMAI;

public class vDE extends com.bytedance.sdk.openadsdk.core.Da.Is {
    public static ID[] Is = {new ID(1, 6.4f, Sdk$SDKError.Reason.WEBVIEW_ERROR_VALUE, 50), new ID(4, 1.2f, LogSeverity.NOTICE_VALUE, 250)};
    private ySz Bm;
    /* access modifiers changed from: private */
    public PAGBannerAdWrapperListener YWK;
    private String sWS;
    private Is vZ;

    public vDE(@NonNull Context context) {
        super(context);
        this.vDE = context;
    }

    public void setAdInteractionListener(PAGBannerAdWrapperListener pAGBannerAdWrapperListener) {
        this.YWK = pAGBannerAdWrapperListener;
    }

    public void setClosedListenerKey(String str) {
        this.sWS = str;
    }

    private Is Da() {
        int vDE = Ayh.vDE(this.vDE, 8.0f);
        int vDE2 = Ayh.vDE(this.vDE, 21.0f);
        RelativeLayout relativeLayout = new RelativeLayout(this.vDE);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        relativeLayout.setPadding(vDE, vDE, vDE, vDE2);
        relativeLayout.setLayoutParams(layoutParams);
        addView(relativeLayout);
        LinearLayout linearLayout = new LinearLayout(this.vDE);
        linearLayout.setId(520093737);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.addRule(12);
        linearLayout.setGravity(16);
        linearLayout.setOrientation(0);
        linearLayout.setLayoutParams(layoutParams2);
        relativeLayout.addView(linearLayout);
        uQ uQVar = new uQ(this.vDE);
        uQVar.setId(520093738);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(Ayh.vDE(this.vDE, 52.0f), Ayh.vDE(this.vDE, 52.0f));
        uQVar.setScaleType(ImageView.ScaleType.FIT_XY);
        uQVar.setLayoutParams(layoutParams3);
        linearLayout.addView(uQVar);
        LinearLayout linearLayout2 = new LinearLayout(this.vDE);
        linearLayout2.setOrientation(1);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(0, -2);
        layoutParams4.weight = 1.0f;
        layoutParams4.leftMargin = vDE;
        layoutParams4.rightMargin = vDE;
        layoutParams4.setMarginStart(vDE);
        layoutParams4.setMarginEnd(vDE);
        linearLayout.addView(linearLayout2, layoutParams4);
        TextView textView = new TextView(this.vDE);
        textView.setId(520093730);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, -2);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setMaxLines(1);
        textView.setTextColor(Color.parseColor("#FF3E3E3E"));
        textView.setTextSize(16.0f);
        textView.setLayoutParams(layoutParams5);
        linearLayout2.addView(textView);
        YWK ywk = new YWK(this.vDE);
        ywk.setId(520093735);
        linearLayout2.addView(ywk, new LinearLayout.LayoutParams(-2, -2));
        TextView textView2 = new TextView(this.vDE);
        textView2.setId(520093703);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(Ayh.vDE(this.vDE, 76.0f), Ayh.vDE(this.vDE, 36.0f));
        textView2.setBackground(PLq.Is(this.vDE, 18));
        textView2.setEllipsize(truncateAt);
        textView2.setMaxLines(1);
        textView2.setGravity(17);
        textView2.setText(iEF.Is(this.vDE, "tt_video_download_apk"));
        textView2.setTextColor(-1);
        textView2.setTextSize(14.0f);
        textView2.setLayoutParams(layoutParams6);
        linearLayout.addView(textView2);
        FrameLayout frameLayout = new FrameLayout(this.vDE);
        frameLayout.setLayoutDirection(3);
        RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams7.addRule(2, linearLayout.getId());
        layoutParams7.bottomMargin = vDE2;
        frameLayout.setLayoutParams(layoutParams7);
        relativeLayout.addView(frameLayout);
        vZ vZVar = new vZ(this.vDE);
        vZVar.setId(520093736);
        vZVar.setScaleType(ImageView.ScaleType.FIT_CENTER);
        FrameLayout.LayoutParams layoutParams8 = new FrameLayout.LayoutParams(-2, -1);
        layoutParams8.gravity = 17;
        frameLayout.addView(vZVar, layoutParams8);
        PAGLogoView createPAGLogoViewByMaterial = PAGLogoView.createPAGLogoViewByMaterial(this.vDE, this.Eq);
        createPAGLogoViewByMaterial.setId(520093739);
        RelativeLayout.LayoutParams layoutParams9 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams9.addRule(10);
        layoutParams9.addRule(9);
        layoutParams9.setMargins(vDE, vDE, 0, 0);
        createPAGLogoViewByMaterial.setLayoutParams(layoutParams9);
        relativeLayout.addView(createPAGLogoViewByMaterial);
        return new Is((ImageView) uQVar, (View) createPAGLogoViewByMaterial, textView2, textView, vZVar, ywk, frameLayout);
    }

    private void EM() {
        Is rJU = rJU();
        this.vZ = rJU;
        View view = rJU.rJU;
        if (view != null) {
            view.setOnClickListener(new View.OnClickListener() {
                public void onClick(View view) {
                    TTWebsiteActivity.Is(vDE.this.vDE, vDE.this.Eq, vDE.this.rJU);
                }
            });
        }
        vZ vZVar = this.vZ.Is;
        if (vZVar != null) {
            List<com.bytedance.sdk.openadsdk.core.model.YWK> ki = this.Eq.ki();
            if (ki != null && !ki.isEmpty()) {
                com.bytedance.sdk.openadsdk.ID.vDE.Is().Is(ki.get(0), (ImageView) vZVar, this.Eq);
            }
            Is(vZVar, true);
            vZVar.setTag(520093762, Boolean.TRUE);
        }
    }

    private void Eq() {
        Ayh.vDE(this.vDE, 50.0f);
        Is bTR = bTR();
        this.vZ = bTR;
        ImageView imageView = bTR.Eq;
        TextView textView = bTR.vDE;
        YWK ywk = bTR.EM;
        TextView textView2 = bTR.bTR;
        View view = bTR.rJU;
        if (view != null) {
            view.setOnClickListener(new View.OnClickListener() {
                public void onClick(View view) {
                    TTWebsiteActivity.Is(vDE.this.vDE, vDE.this.Eq, vDE.this.rJU);
                }
            });
        }
        if (this.Eq.Kc() != null && !TextUtils.isEmpty(this.Eq.Kc().Is())) {
            com.bytedance.sdk.openadsdk.ID.vDE.Is().Is(this.Eq.Kc().Is(), this.Eq.Kc().vDE(), this.Eq.Kc().Eq(), imageView, this.Eq);
        }
        textView.setText(this.Eq.qw());
        if (!TextUtils.isEmpty(this.Eq.tXw())) {
            textView2.setText(this.Eq.tXw());
        } else {
            textView2.setVisibility(8);
        }
        Ayh.Is((TextView) null, ywk, this.Eq);
        Is(imageView, true);
        imageView.setTag(520093762, Boolean.TRUE);
        Is(this, true);
        Is(textView2, true);
    }

    private Is VH() {
        int vDE = Ayh.vDE(this.vDE, 8.0f);
        int vDE2 = Ayh.vDE(this.vDE, 21.0f);
        RelativeLayout relativeLayout = new RelativeLayout(this.vDE);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        relativeLayout.setPadding(vDE, vDE, vDE, vDE2);
        relativeLayout.setLayoutParams(layoutParams);
        addView(relativeLayout);
        LinearLayout linearLayout = new LinearLayout(this.vDE);
        linearLayout.setId(520093737);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.addRule(12);
        linearLayout.setGravity(16);
        linearLayout.setOrientation(0);
        linearLayout.setLayoutParams(layoutParams2);
        relativeLayout.addView(linearLayout);
        uQ uQVar = new uQ(this.vDE);
        uQVar.setId(520093738);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(Ayh.vDE(this.vDE, 52.0f), Ayh.vDE(this.vDE, 52.0f));
        uQVar.setScaleType(ImageView.ScaleType.FIT_XY);
        uQVar.setLayoutParams(layoutParams3);
        linearLayout.addView(uQVar);
        LinearLayout linearLayout2 = new LinearLayout(this.vDE);
        linearLayout2.setOrientation(1);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(0, -2);
        layoutParams4.weight = 1.0f;
        layoutParams4.leftMargin = vDE;
        layoutParams4.rightMargin = vDE;
        layoutParams4.setMarginStart(vDE);
        layoutParams4.setMarginEnd(vDE);
        linearLayout.addView(linearLayout2, layoutParams4);
        TextView textView = new TextView(this.vDE);
        textView.setId(520093730);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, -2);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setMaxLines(1);
        textView.setTextColor(Color.parseColor("#FF3E3E3E"));
        textView.setTextSize(16.0f);
        textView.setLayoutParams(layoutParams5);
        linearLayout2.addView(textView);
        YWK ywk = new YWK(this.vDE);
        ywk.setId(520093735);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams6.topMargin = Ayh.vDE(this.vDE, 4.0f);
        linearLayout2.addView(ywk, layoutParams6);
        TextView textView2 = new TextView(this.vDE);
        textView2.setId(520093703);
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(Ayh.vDE(this.vDE, 76.0f), Ayh.vDE(this.vDE, 36.0f));
        textView2.setBackground(PLq.Is(this.vDE, 18));
        textView2.setEllipsize(truncateAt);
        textView2.setMaxLines(1);
        textView2.setGravity(17);
        textView2.setText(iEF.Is(this.vDE, "tt_video_download_apk"));
        textView2.setTextColor(-1);
        textView2.setTextSize(14.0f);
        textView2.setLayoutParams(layoutParams7);
        linearLayout.addView(textView2);
        FrameLayout frameLayout = new FrameLayout(this.vDE);
        RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams8.addRule(2, linearLayout.getId());
        layoutParams8.bottomMargin = vDE2;
        frameLayout.setLayoutParams(layoutParams8);
        relativeLayout.addView(frameLayout);
        eAq eaq = new eAq(this.vDE);
        eaq.setId(520093736);
        FrameLayout.LayoutParams layoutParams9 = new FrameLayout.LayoutParams(-2, -1);
        layoutParams9.gravity = 17;
        eaq.setLayoutParams(layoutParams9);
        frameLayout.addView(eaq);
        PAGLogoView createPAGLogoViewByMaterial = PAGLogoView.createPAGLogoViewByMaterial(this.vDE, this.Eq);
        createPAGLogoViewByMaterial.setId(520093739);
        RelativeLayout.LayoutParams layoutParams10 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams10.addRule(10);
        layoutParams10.addRule(9);
        layoutParams10.setMargins(vDE, vDE, 0, 0);
        createPAGLogoViewByMaterial.setLayoutParams(layoutParams10);
        relativeLayout.addView(createPAGLogoViewByMaterial);
        return new Is((ImageView) uQVar, (View) createPAGLogoViewByMaterial, textView2, textView, eaq, ywk, frameLayout);
    }

    private Is bTR() {
        int vDE = Ayh.vDE(this.vDE, 38.0f);
        int vDE2 = (int) (((double) Ayh.vDE(this.vDE, 25.0f)) / 5.0d);
        int vDE3 = Ayh.vDE(this.vDE, 10.0f);
        int vDE4 = Ayh.vDE(this.vDE, 2.0f);
        int vDE5 = Ayh.vDE(this.vDE, 6.0f);
        int vDE6 = Ayh.vDE(this.vDE, 8.0f);
        RelativeLayout relativeLayout = new RelativeLayout(this.vDE);
        addView(relativeLayout, -1, -1);
        uQ uQVar = new uQ(this.vDE);
        uQVar.setId(520093738);
        TextView textView = new TextView(this.vDE);
        textView.setId(520093730);
        YWK ywk = new YWK(this.vDE);
        ywk.setId(520093735);
        PAGLogoView createPAGLogoViewByMaterial = PAGLogoView.createPAGLogoViewByMaterial(this.vDE, this.Eq);
        createPAGLogoViewByMaterial.setId(520093739);
        TextView textView2 = new TextView(this.vDE);
        textView2.setId(520093703);
        TextView textView3 = textView2;
        PAGLogoView pAGLogoView = createPAGLogoViewByMaterial;
        TextView textView4 = textView;
        uQ uQVar2 = uQVar;
        Is is = new Is(uQVar, textView, ywk, pAGLogoView, textView3);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(vDE, vDE);
        layoutParams.addRule(15);
        layoutParams.addRule(9);
        layoutParams.addRule(20);
        layoutParams.setMarginStart(vDE5);
        layoutParams.setMargins(vDE5, 0, 0, 0);
        uQVar2.setLayoutParams(layoutParams);
        uQVar2.setBackgroundColor(-1);
        uQVar2.setScaleType(ImageView.ScaleType.FIT_XY);
        relativeLayout.addView(uQVar2);
        LinearLayout linearLayout = new LinearLayout(this.vDE);
        linearLayout.setOrientation(1);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.addRule(15);
        layoutParams2.addRule(16, textView3.getId());
        layoutParams2.addRule(17, uQVar2.getId());
        layoutParams2.setMarginStart(vDE6);
        layoutParams2.setMarginEnd(vDE6);
        layoutParams2.addRule(0, textView3.getId());
        layoutParams2.addRule(1, uQVar2.getId());
        layoutParams2.setMargins(vDE6, 0, vDE6, 0);
        relativeLayout.addView(linearLayout, layoutParams2);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        textView4.setTextDirection(5);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView4.setEllipsize(truncateAt);
        textView4.setGravity(80);
        textView4.setMaxLines(1);
        textView4.setTextColor(Color.parseColor("#FF333333"));
        textView4.setTextSize(12.0f);
        textView4.setLayoutParams(layoutParams3);
        linearLayout.addView(textView4);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams4.topMargin = vDE4;
        YWK ywk2 = ywk;
        ywk2.setLayoutParams(layoutParams4);
        linearLayout.addView(ywk2);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams5.addRule(20);
        layoutParams5.addRule(9);
        layoutParams5.addRule(12);
        PAGLogoView pAGLogoView2 = pAGLogoView;
        pAGLogoView2.setLayoutParams(layoutParams5);
        relativeLayout.addView(pAGLogoView2);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams6.addRule(11);
        layoutParams6.addRule(15);
        layoutParams6.setMarginEnd(vDE5);
        layoutParams6.addRule(21);
        layoutParams6.rightMargin = vDE5;
        TextView textView5 = textView3;
        textView5.setBackground(PLq.Is(this.vDE, 12));
        textView5.setEllipsize(truncateAt);
        textView5.setGravity(17);
        textView5.setMaxLines(1);
        textView5.setPadding(vDE3, vDE2, vDE3, vDE2);
        textView5.setText(iEF.Is(this.vDE, "tt_video_download_apk"));
        textView5.setTextColor(Color.parseColor("#f0f0f0"));
        textView5.setTextSize(10.0f);
        textView5.setLayoutParams(layoutParams6);
        relativeLayout.addView(textView5);
        return is;
    }

    private void eV() {
        TextView textView;
        feP fep = this.Eq;
        if (fep != null) {
            int sLi = fep.sLi();
            if (this.Eq.Zs() == null) {
                Is Da = Da();
                this.vZ = Da;
                vZ vZVar = Da.Is;
                ImageView imageView = Da.Eq;
                TextView textView2 = Da.vDE;
                TextView textView3 = Da.bTR;
                View view = Da.rJU;
                if (view != null) {
                    view.setOnClickListener(new View.OnClickListener() {
                        public void onClick(View view) {
                            TTWebsiteActivity.Is(vDE.this.vDE, vDE.this.Eq, vDE.this.rJU);
                        }
                    });
                }
                ViewGroup.LayoutParams layoutParams = vZVar.getLayoutParams();
                if (this.bTR - (Ayh.vDE(this.vDE, 8.0f) * 2) >= ((this.Da - Ayh.vDE(this.vDE, 8.0f)) - (Ayh.vDE(this.vDE, 21.0f) * 2)) - Ayh.vDE(this.vDE, 52.0f)) {
                    layoutParams.width = -2;
                    layoutParams.height = -1;
                } else {
                    layoutParams.width = -1;
                    layoutParams.height = -2;
                }
                vZVar.setLayoutParams(layoutParams);
                if (sLi == 33) {
                    vZVar.setRatio(1.0f);
                } else {
                    vZVar.setRatio(1.91f);
                }
                List<com.bytedance.sdk.openadsdk.core.model.YWK> ki = this.Eq.ki();
                if (ki != null && !ki.isEmpty()) {
                    com.bytedance.sdk.openadsdk.ID.vDE.Is().Is(ki.get(0), (ImageView) vZVar, this.Eq);
                    com.bytedance.sdk.openadsdk.ID.vDE.Is().Is(ki.get(0).Is(), (View) this.vZ.eV);
                }
                if (this.Eq.Kc() == null || TextUtils.isEmpty(this.Eq.Kc().Is())) {
                    textView = textView2;
                } else {
                    com.bytedance.sdk.openadsdk.ID.vDE Is2 = com.bytedance.sdk.openadsdk.ID.vDE.Is();
                    textView = textView2;
                    com.bytedance.sdk.openadsdk.ID.vDE vde = Is2;
                    ImageView imageView2 = imageView;
                    vde.Is(this.Eq.Kc().Is(), this.Eq.Kc().vDE(), this.Eq.Kc().Eq(), imageView2, this.Eq);
                }
                textView.setText(this.Eq.qw());
                if (!TextUtils.isEmpty(this.Eq.tXw())) {
                    textView3.setText(this.Eq.tXw());
                } else {
                    textView3.setVisibility(8);
                }
                Ayh.Is((TextView) null, this.vZ.EM, this.Eq);
                Is(vZVar, true);
                vZVar.setTag(520093762, Boolean.TRUE);
                Is(this, true);
                Is(textView3, true);
                return;
            }
            Is VH = VH();
            this.vZ = VH;
            TextView textView4 = VH.vDE;
            TextView textView5 = VH.bTR;
            eAq Is3 = VH.Da;
            com.bytedance.sdk.openadsdk.ID.vDE.Is().Is(this.Eq.Zs().OooOOo(), (View) this.vZ.eV);
            View view2 = this.vZ.rJU;
            if (view2 != null) {
                view2.setOnClickListener(new View.OnClickListener() {
                    public void onClick(View view) {
                        TTWebsiteActivity.Is(vDE.this.vDE, vDE.this.Eq, vDE.this.rJU);
                    }
                });
            }
            ViewGroup.LayoutParams layoutParams2 = Is3.getLayoutParams();
            if (sLi == 15) {
                layoutParams2.width = -2;
                layoutParams2.height = -1;
                Is3.setLayoutParams(layoutParams2);
                Is3.setRatio(0.5625f);
            } else if (sLi == 5) {
                layoutParams2.width = -1;
                layoutParams2.height = -2;
                Is3.setLayoutParams(layoutParams2);
                Is3.setRatio(1.7777778f);
            } else {
                if (this.bTR - (Ayh.vDE(this.vDE, 8.0f) * 2) >= ((this.Da - Ayh.vDE(this.vDE, 8.0f)) - (Ayh.vDE(this.vDE, 21.0f) * 2)) - Ayh.vDE(this.vDE, 52.0f)) {
                    layoutParams2.width = -2;
                    layoutParams2.height = -1;
                } else {
                    layoutParams2.width = -1;
                    layoutParams2.height = -2;
                }
                Is3.setLayoutParams(layoutParams2);
                Is3.setRatio(1.0f);
            }
            Is3.removeAllViews();
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -1);
            rJU videoView = getVideoView();
            if (videoView != null) {
                ySz ysz = this.Bm;
                if (ysz instanceof Dv) {
                    videoView.setNeedSelfManagerVideo(!((Dv) ysz).vZ());
                    ((Dv) this.Bm).setBackupVideoView(videoView);
                    videoView.setVideoAdInteractionListener((Dv) this.Bm);
                }
                Is3.addView(videoView, layoutParams3);
                videoView.setAdCreativeClickListener(new rJU.Is() {
                    public void Is(View view, int i) {
                        if (vDE.this.YWK != null) {
                            vDE.this.YWK.onAdClicked();
                        }
                    }
                });
                Da clickCreativeListener = this.Bm.getClickCreativeListener();
                if (clickCreativeListener != null) {
                    clickCreativeListener.Is((C3788BsUTWEAMAI) videoView.getNativeVideoController());
                }
            }
            if (this.Eq.Kc() != null && !TextUtils.isEmpty(this.Eq.Kc().Is())) {
                com.bytedance.sdk.openadsdk.ID.vDE.Is().Is(this.Eq.Kc().Is(), this.Eq.Kc().vDE(), this.Eq.Kc().Eq(), this.vZ.Eq, this.Eq);
            }
            textView4.setText(this.Eq.qw());
            Ayh.Is((TextView) null, this.vZ.EM, this.Eq);
            if (!TextUtils.isEmpty(this.Eq.tXw())) {
                textView5.setText(this.Eq.tXw());
            } else {
                textView5.setVisibility(8);
            }
            Is(videoView, true);
            if (videoView != null) {
                videoView.setTag(520093762, Boolean.TRUE);
            }
            Is(this, true);
            Is(textView5, true);
            Is((View) Is3);
        }
    }

    private Is rJU() {
        int vDE = Ayh.vDE(this.vDE, 8.0f);
        vZ vZVar = new vZ(this.vDE);
        vZVar.setId(520093736);
        vZVar.setScaleType(ImageView.ScaleType.FIT_CENTER);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        addView(vZVar, layoutParams);
        PAGLogoView createPAGLogoViewByMaterial = PAGLogoView.createPAGLogoViewByMaterial(this.vDE, this.Eq);
        createPAGLogoViewByMaterial.setId(520093739);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams2.setMargins(vDE, vDE, 0, 0);
        layoutParams2.gravity = 8388659;
        createPAGLogoViewByMaterial.setLayoutParams(layoutParams2);
        addView(createPAGLogoViewByMaterial);
        return new Is(createPAGLogoViewByMaterial, vZVar);
    }

    private void vDE() {
        ID Is2 = Is(this.Bm.getExpectExpressWidth(), this.Bm.getExpectExpressHeight());
        if (this.Bm.getExpectExpressWidth() <= 0 || this.Bm.getExpectExpressHeight() <= 0) {
            int Eq = Ayh.Eq(this.vDE);
            this.bTR = Eq;
            this.Da = Float.valueOf(((float) Eq) / Is2.vDE).intValue();
        } else {
            this.bTR = Ayh.vDE(this.vDE, (float) this.Bm.getExpectExpressWidth());
            this.Da = Ayh.vDE(this.vDE, (float) this.Bm.getExpectExpressHeight());
        }
        int i = this.bTR;
        if (i > 0 && i > Ayh.Eq(this.vDE)) {
            float Eq2 = ((float) Ayh.Eq(this.vDE)) / ((float) this.bTR);
            this.bTR = Ayh.Eq(this.vDE);
            this.Da = Float.valueOf(((float) this.Da) * Eq2).intValue();
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(this.bTR, this.Da);
        }
        layoutParams.width = this.bTR;
        layoutParams.height = this.Da;
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            ((FrameLayout.LayoutParams) layoutParams).gravity = 17;
        }
        setLayoutParams(layoutParams);
        feP fep = this.Eq;
        if (fep != null) {
            int sLi = fep.sLi();
            if (sLi == 1010 || sLi == 1011 || sLi == 1012) {
                EM();
            } else {
                Is(Is2);
            }
        }
    }

    public void Is(View view, int i, Bm bm) {
        ySz ysz = this.Bm;
        if (ysz != null) {
            ysz.Is(view, i, (Eq) bm);
        }
    }

    public void Is(feP fep, ySz ysz, com.bytedance.sdk.openadsdk.Dv.Is.Is.rJU rju) {
        setBackgroundColor(-1);
        this.Eq = fep;
        this.Bm = ysz;
        this.rJU = "banner_ad";
        ysz.addView(this, new ViewGroup.LayoutParams(-2, -2));
        vDE();
    }

    public static class Is {
        /* access modifiers changed from: private */
        public eAq Da;
        YWK EM;
        ImageView Eq;
        public vZ Is;
        TextView bTR;
        FrameLayout eV;
        View rJU;
        public TextView vDE;

        public Is(ImageView imageView, TextView textView, YWK ywk, View view, TextView textView2) {
            this.Eq = imageView;
            this.vDE = textView;
            this.EM = ywk;
            this.rJU = view;
            this.bTR = textView2;
        }

        public Is(ImageView imageView, View view, TextView textView, TextView textView2, vZ vZVar, YWK ywk, FrameLayout frameLayout) {
            this.Eq = imageView;
            this.rJU = view;
            this.bTR = textView;
            this.vDE = textView2;
            this.Is = vZVar;
            this.EM = ywk;
            this.eV = frameLayout;
        }

        public Is(ImageView imageView, View view, TextView textView, TextView textView2, eAq eaq, YWK ywk, FrameLayout frameLayout) {
            this.Eq = imageView;
            this.rJU = view;
            this.bTR = textView;
            this.vDE = textView2;
            this.Da = eaq;
            this.EM = ywk;
            this.eV = frameLayout;
        }

        public Is(View view, vZ vZVar) {
            this.rJU = view;
            this.Is = vZVar;
        }
    }

    private void Is(ID id) {
        if (id.Is == 1) {
            Eq();
        } else {
            eV();
        }
    }

    public static ID Is(int i, int i2) {
        try {
            return ((double) i2) >= Math.floor((((double) i) * 450.0d) / 600.0d) ? Is[1] : Is[0];
        } catch (Throwable unused) {
            return Is[0];
        }
    }

    public void Is() {
        TTDislikeDialogAbstract tTDislikeDialogAbstract = this.eV;
        if (tTDislikeDialogAbstract != null) {
            tTDislikeDialogAbstract.show();
            return;
        }
        com.bytedance.sdk.openadsdk.Eq.Eq eq = this.EM;
        if (eq != null) {
            eq.Is();
        } else {
            TTDelegateActivity.Is(this.Eq, this.sWS);
        }
    }
}
