package com.bytedance.sdk.openadsdk.activity;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.VH.rJU;
import com.bytedance.sdk.component.utils.iEF;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.EM.Eq;
import com.bytedance.sdk.openadsdk.EM.PLq;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.ID.vDE;
import com.bytedance.sdk.openadsdk.common.Bm;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.common.YWK;
import com.bytedance.sdk.openadsdk.common.eAq;
import com.bytedance.sdk.openadsdk.common.sWS;
import com.bytedance.sdk.openadsdk.core.Bm;
import com.bytedance.sdk.openadsdk.core.eV.Da;
import com.bytedance.sdk.openadsdk.core.eV.bTR;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.core.widget.Is;
import com.bytedance.sdk.openadsdk.core.widget.Is.eV;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.nO.EM;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import com.bytedance.sdk.openadsdk.utils.sp;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o0O0OOO.C3794eyd3OXAZgV;
import org.json.JSONObject;

public class TTVideoLandingPageLink2Activity extends TTVideoLandingPageActivity implements EM {
    private eV AE;
    final AtomicBoolean Dr = new AtomicBoolean(false);
    /* access modifiers changed from: private */
    public boolean Hnc = false;
    /* access modifiers changed from: private */
    public long Lv;
    /* access modifiers changed from: private */
    public eAq SFV;
    /* access modifiers changed from: private */
    public boolean UJ;
    /* access modifiers changed from: private */
    public View Zc;
    /* access modifiers changed from: private */
    public YWK cW;
    /* access modifiers changed from: private */
    public LinearLayout fbV;
    private TextView lc;
    /* access modifiers changed from: private */
    public PAGLogoView mKm;
    /* access modifiers changed from: private */
    public TextView pM;
    final AtomicBoolean qeX = new AtomicBoolean(false);
    /* access modifiers changed from: private */
    public View sIi;
    sWS sO;
    /* access modifiers changed from: private */
    public boolean vH;
    TTAdDislikeToast vNj;
    /* access modifiers changed from: private */
    public com.bytedance.sdk.openadsdk.common.EM zcA;

    private void YWK() {
        try {
            if (this.sO == null) {
                sWS sws = new sWS(this.eV, this.sWS);
                this.sO = sws;
                sws.setDislikeSource("landing_page");
                this.sO.setCallback(new sWS.Is() {
                    public void Is(View view) {
                        TTVideoLandingPageLink2Activity.this.qeX.set(true);
                    }

                    public void vDE(View view) {
                        TTVideoLandingPageLink2Activity.this.qeX.set(false);
                    }

                    public void Is(FilterWord filterWord) {
                        if (!TTVideoLandingPageLink2Activity.this.Dr.get() && filterWord != null && !filterWord.hasSecondOptions()) {
                            TTVideoLandingPageLink2Activity.this.Dr.set(true);
                            TTVideoLandingPageLink2Activity.this.uQ();
                        }
                    }
                });
            }
            FrameLayout frameLayout = (FrameLayout) findViewById(16908290);
            frameLayout.addView(this.sO);
            if (this.vNj == null) {
                TTAdDislikeToast tTAdDislikeToast = new TTAdDislikeToast(this.eV);
                this.vNj = tTAdDislikeToast;
                frameLayout.addView(tTAdDislikeToast);
            }
        } catch (Throwable th) {
            ApmHelper.reportCustomError("initDislike error", "TTVideoLandingPageLink2Activity", th);
        }
    }

    /* access modifiers changed from: private */
    public void uQ() {
        TTAdDislikeToast tTAdDislikeToast;
        if (!isFinishing() && (tTAdDislikeToast = this.vNj) != null) {
            tTAdDislikeToast.show(TTAdDislikeToast.getDislikeSendTip());
        }
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        eAq eaq = this.SFV;
        if (eaq != null) {
            eaq.Is();
        }
    }

    public void onCreate(@Nullable Bundle bundle) {
        feP fep;
        rJU rju;
        super.onCreate(bundle);
        if (!Bm.eV() || (fep = this.sWS) == null || (rju = this.Is) == null) {
            finish();
            return;
        }
        com.bytedance.sdk.openadsdk.common.EM Is = sp.Is(fep, rju, this.eV, this.vW);
        this.zcA = Is;
        if (Is != null) {
            Is.Is("landingpage_split_screen");
        }
        this.vH = uQ.EM().ySz();
        if (this.Is.getWebView() != null) {
            this.Is.getWebView().setOnScrollChangeListener(new View.OnScrollChangeListener() {
                public void onScrollChange(View view, int i, int i2, int i3, int i4) {
                    PLq pLq = TTVideoLandingPageLink2Activity.this.Ayh;
                    if (pLq != null) {
                        pLq.vDE(i2);
                    }
                }
            });
        }
        AnonymousClass7 r1 = new eV(this.eV, this.VH, this.rJU, this.zcA, this.Ayh, true) {
            public void onPageFinished(WebView webView, String str) {
                super.onPageFinished(webView, str);
                try {
                    if (TTVideoLandingPageLink2Activity.this.Zc != null && !TTVideoLandingPageLink2Activity.this.UJ) {
                        TTVideoLandingPageLink2Activity.this.Zc.setVisibility(8);
                    }
                    if (TTVideoLandingPageLink2Activity.this.fbV != null) {
                        TTVideoLandingPageLink2Activity.this.fbV.setVisibility(0);
                    }
                    boolean unused = TTVideoLandingPageLink2Activity.this.Hnc = true;
                    TTVideoLandingPageLink2Activity.this.Bm();
                    TTVideoLandingPageLink2Activity tTVideoLandingPageLink2Activity = TTVideoLandingPageLink2Activity.this;
                    Eq.Is(tTVideoLandingPageLink2Activity.sWS, tTVideoLandingPageLink2Activity.vW, System.currentTimeMillis() - TTVideoLandingPageLink2Activity.this.Lv, true);
                } catch (Throwable unused2) {
                }
            }

            public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                super.onPageStarted(webView, str, bitmap);
                long unused = TTVideoLandingPageLink2Activity.this.Lv = System.currentTimeMillis();
            }
        };
        this.AE = r1;
        r1.Is(this.sWS);
        this.Is.setWebViewClient(this.AE);
        this.Is.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.Is.EM(this.VH, this.Ayh, this.zcA) {
            public void onProgressChanged(WebView webView, int i) {
                super.onProgressChanged(webView, i);
                if (TTVideoLandingPageLink2Activity.this.vH && TTVideoLandingPageLink2Activity.this.cW != null && i == 100) {
                    TTVideoLandingPageLink2Activity.this.cW.Is(webView, TTVideoLandingPageLink2Activity.this.qE);
                }
                if (TTVideoLandingPageLink2Activity.this.SFV != null) {
                    TTVideoLandingPageLink2Activity.this.SFV.Is(i);
                }
            }
        });
        TextView textView = (TextView) findViewById(com.bytedance.sdk.openadsdk.utils.YWK.UIW);
        if (!(textView == null || this.sWS.ID() == null)) {
            textView.setText(this.sWS.ID().eV());
        }
        feP fep2 = this.sWS;
        Bm.Eq().postDelayed(new Runnable() {
            public void run() {
                try {
                    boolean unused = TTVideoLandingPageLink2Activity.this.UJ = true;
                    if (TTVideoLandingPageLink2Activity.this.SFV != null) {
                        TTVideoLandingPageLink2Activity.this.SFV.vDE();
                    }
                    TTVideoLandingPageLink2Activity.this.sIi.setVisibility(0);
                    if (TTVideoLandingPageLink2Activity.this.mKm != null) {
                        TTVideoLandingPageLink2Activity.this.mKm.setVisibility(0);
                    }
                    if (!TTVideoLandingPageLink2Activity.this.Hnc) {
                        TTVideoLandingPageLink2Activity tTVideoLandingPageLink2Activity = TTVideoLandingPageLink2Activity.this;
                        Eq.Is(tTVideoLandingPageLink2Activity.sWS, tTVideoLandingPageLink2Activity.vW, System.currentTimeMillis() - TTVideoLandingPageLink2Activity.this.Lv, false);
                    }
                } catch (Exception unused2) {
                }
            }
        }, (fep2 == null || fep2.ID() == null) ? 10000 : this.sWS.ID().Is() * 1000);
    }

    public void onDestroy() {
        Bm();
        if (!this.UJ && this.Ayh != null && this.Is != null && this.SFV.getVisibility() == 8) {
            this.Ayh.Is(this.Is);
        }
        super.onDestroy();
    }

    /* access modifiers changed from: private */
    public void Bm() {
        eAq eaq = this.SFV;
        if (eaq != null) {
            eaq.vDE();
        }
    }

    private void sWS() {
        TTAdDislikeToast tTAdDislikeToast = this.vNj;
        if (tTAdDislikeToast != null) {
            tTAdDislikeToast.show(TTAdDislikeToast.getDislikeTip());
        }
    }

    /* access modifiers changed from: private */
    public void vZ() {
        Eq.Is(this.sWS, "landingpage_split_screen", "click_video", (JSONObject) null);
    }

    public void EM() {
        if (eV()) {
            super.EM();
            com.bytedance.sdk.openadsdk.core.eAq.vDE.rJU rju = this.vZ;
            if (rju != null) {
                if (rju.getNativeVideoController() != null) {
                    this.vZ.getNativeVideoController().Is(false);
                    this.vZ.getNativeVideoController().rJU(false);
                    this.PLq.setClickable(true);
                    this.PLq.setOnTouchListener(new View.OnTouchListener() {
                        public boolean onTouch(View view, MotionEvent motionEvent) {
                            if (motionEvent.getAction() != 0) {
                                return false;
                            }
                            TTVideoLandingPageLink2Activity.this.vZ();
                            return false;
                        }
                    });
                }
                this.vZ.getNativeVideoController().Is((C3794eyd3OXAZgV) new C3794eyd3OXAZgV() {
                    public void Is() {
                    }

                    public void vDE(long j, int i) {
                    }

                    public void Is(long j, int i) {
                    }

                    public void Is(long j, long j2) {
                        if (TTVideoLandingPageLink2Activity.this.pM != null) {
                            int max = (int) Math.max(0, (j2 - j) / 1000);
                            TTVideoLandingPageLink2Activity.this.pM.setText(String.valueOf(max));
                            if (max <= 0) {
                                TTVideoLandingPageLink2Activity.this.pM.setVisibility(8);
                            }
                        }
                    }
                });
                return;
            }
            return;
        }
        try {
            ImageView imageView = new ImageView(this);
            imageView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            vDE.Is().Is(this.sWS.ki().get(0), imageView, this.sWS);
            this.PLq.setVisibility(0);
            this.PLq.removeAllViews();
            this.PLq.addView(imageView);
            imageView.setOnClickListener(new View.OnClickListener() {
                public void onClick(View view) {
                    Eq.vDE(TTVideoLandingPageLink2Activity.this.sWS, "landingpage_split_screen");
                }
            });
        } catch (Exception unused) {
        }
    }

    public void Eq() {
        super.Eq();
        TextView textView = (TextView) findViewById(520093713);
        if (textView != null) {
            textView.setText(iEF.Is(uQ.Is(), "tt_reward_feedback"));
            textView.setOnClickListener(new View.OnClickListener() {
                public void onClick(View view) {
                    TTVideoLandingPageLink2Activity.this.eAq();
                }
            });
        }
        this.pM = (TextView) findViewById(520093714);
        this.SFV = (eAq) findViewById(com.bytedance.sdk.openadsdk.utils.YWK.vNj);
        this.Zc = findViewById(com.bytedance.sdk.openadsdk.utils.YWK.sO);
        this.sIi = findViewById(com.bytedance.sdk.openadsdk.utils.YWK.Zgl);
        TextView textView2 = (TextView) findViewById(com.bytedance.sdk.openadsdk.utils.YWK.Dr);
        TextView textView3 = (TextView) findViewById(com.bytedance.sdk.openadsdk.utils.YWK.SFV);
        com.bytedance.sdk.openadsdk.core.widget.uQ uQVar = (com.bytedance.sdk.openadsdk.core.widget.uQ) findViewById(com.bytedance.sdk.openadsdk.utils.YWK.qeX);
        this.lc = (TextView) findViewById(com.bytedance.sdk.openadsdk.utils.YWK.Zc);
        if (this.sWS.Kc() != null && !TextUtils.isEmpty(this.sWS.Kc().Is())) {
            vDE.Is().Is(this.sWS.Kc(), (ImageView) uQVar, this.sWS);
        }
        textView2.setText(this.sWS.ob());
        textView3.setText(this.sWS.Io());
        View findViewById = findViewById(com.bytedance.sdk.openadsdk.utils.YWK.sIi);
        findViewById.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                TTVideoLandingPageLink2Activity tTVideoLandingPageLink2Activity = TTVideoLandingPageLink2Activity.this;
                TTWebsiteActivity.Is(tTVideoLandingPageLink2Activity.eV, tTVideoLandingPageLink2Activity.sWS, tTVideoLandingPageLink2Activity.vW);
            }
        });
        if (findViewById instanceof PAGLogoView) {
            ((PAGLogoView) findViewById).initData(this.sWS);
        }
        rJU rju = this.Is;
        if (!(rju == null || rju.getWebView() == null)) {
            sp.Is(this.sWS, this.Is);
        }
        boolean ySz = uQ.EM().ySz();
        this.vH = ySz;
        if (ySz) {
            ((com.bytedance.sdk.openadsdk.common.Bm) findViewById(com.bytedance.sdk.openadsdk.utils.YWK.pM)).setVisibility(0);
            LinearLayout linearLayout = (LinearLayout) findViewById(com.bytedance.sdk.openadsdk.utils.YWK.LD);
            this.fbV = linearLayout;
            linearLayout.setVisibility(8);
            this.cW = new YWK(this, this.fbV, this.Is, this.sWS, "landingpage_split_screen");
            if (this.Is.getWebView() != null) {
                this.Is.getWebView().setOnTouchListener(new View.OnTouchListener() {
                    float Is = 0.0f;

                    public boolean onTouch(View view, MotionEvent motionEvent) {
                        if (motionEvent.getAction() == 0) {
                            this.Is = motionEvent.getY();
                        }
                        PLq pLq = TTVideoLandingPageLink2Activity.this.Ayh;
                        if (pLq != null) {
                            pLq.Is(motionEvent);
                        }
                        if (TTVideoLandingPageLink2Activity.this.zcA != null) {
                            TTVideoLandingPageLink2Activity.this.zcA.Is(motionEvent);
                        }
                        if (motionEvent.getAction() == 2) {
                            float y = motionEvent.getY();
                            float f = this.Is;
                            if (y - f > 8.0f) {
                                if (TTVideoLandingPageLink2Activity.this.cW != null) {
                                    TTVideoLandingPageLink2Activity.this.cW.Is();
                                }
                                return false;
                            } else if (y - f < -8.0f && TTVideoLandingPageLink2Activity.this.cW != null) {
                                TTVideoLandingPageLink2Activity.this.cW.vDE();
                            }
                        }
                        return false;
                    }
                });
            }
        } else if (this.Is.getWebView() != null) {
            this.Is.getWebView().setOnTouchListener(new View.OnTouchListener() {
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    PLq pLq = TTVideoLandingPageLink2Activity.this.Ayh;
                    if (pLq != null) {
                        pLq.Is(motionEvent);
                    }
                    if (TTVideoLandingPageLink2Activity.this.zcA == null) {
                        return false;
                    }
                    TTVideoLandingPageLink2Activity.this.zcA.Is(motionEvent);
                    return false;
                }
            });
        }
        eAq eaq = this.SFV;
        if (eaq != null) {
            eaq.Is(this.sWS);
        }
    }

    public void VH() {
        super.VH();
        feP fep = this.sWS;
        if (fep != null) {
            fep.nO(true);
        }
        TextView textView = this.lc;
        if (textView != null) {
            textView.setText(vDE());
            this.lc.setClickable(true);
            this.lc.setOnClickListener(this.UYW);
            this.lc.setOnTouchListener(this.UYW);
        }
    }

    public void eAq() {
        if (!isFinishing()) {
            if (this.Dr.get()) {
                sWS();
                return;
            }
            if (this.sO == null) {
                YWK();
            }
            sWS sws = this.sO;
            if (sws != null) {
                sws.Is();
            }
        }
    }

    public boolean eV() {
        int i = this.eAq;
        return i == 5 || i == 15 || i == 50;
    }

    public View Is() {
        com.bytedance.sdk.openadsdk.core.eV.eV eVVar = new com.bytedance.sdk.openadsdk.core.eV.eV(this);
        if (Build.VERSION.SDK_INT >= 35) {
            eVVar.setFitsSystemWindows(true);
        }
        eVVar.setOrientation(1);
        eVVar.setBackgroundColor(-1);
        com.bytedance.sdk.openadsdk.core.eV.Eq eq = new com.bytedance.sdk.openadsdk.core.eV.Eq(this);
        eVVar.addView(eq, new LinearLayout.LayoutParams(-1, Ayh.vDE((Context) this, 220.0f)));
        com.bytedance.sdk.openadsdk.core.eV.Eq eq2 = new com.bytedance.sdk.openadsdk.core.eV.Eq(this);
        eq2.setId(com.bytedance.sdk.openadsdk.utils.YWK.sp);
        eq.addView(eq2, new FrameLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.core.eV.eV eVVar2 = new com.bytedance.sdk.openadsdk.core.eV.eV(this);
        eVVar2.setOrientation(0);
        eVVar2.setPadding(0, Ayh.vDE((Context) this, 20.0f), 0, 0);
        eq.addView(eVVar2, new FrameLayout.LayoutParams(-1, -2));
        View view = new View(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, 0);
        layoutParams.weight = 1.0f;
        eVVar2.addView(view, layoutParams);
        com.bytedance.sdk.openadsdk.core.widget.sWS sws = new com.bytedance.sdk.openadsdk.core.widget.sWS(this);
        sws.setId(520093713);
        sws.setGravity(17);
        sws.setText(iEF.Is((Context) this, "tt_reward_feedback"));
        sws.setTextColor(-1);
        sws.setTextSize(2, 14.0f);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, Ayh.vDE((Context) this, 28.0f));
        int vDE = Ayh.vDE((Context) this, 16.0f);
        layoutParams2.rightMargin = vDE;
        layoutParams2.leftMargin = vDE;
        eVVar2.addView(sws, layoutParams2);
        com.bytedance.sdk.openadsdk.core.widget.Bm bm = new com.bytedance.sdk.openadsdk.core.widget.Bm(this);
        bm.setId(com.bytedance.sdk.openadsdk.utils.YWK.Ayh);
        bm.setPadding(Ayh.vDE((Context) this, 7.0f), Ayh.vDE((Context) this, 7.0f), Ayh.vDE((Context) this, 7.0f), Ayh.vDE((Context) this, 7.0f));
        bm.setImageResource(iEF.EM(this, "tt_video_close_drawable"));
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(Ayh.vDE((Context) this, 28.0f), Ayh.vDE((Context) this, 28.0f));
        layoutParams3.rightMargin = Ayh.vDE((Context) this, 12.0f);
        eVVar2.addView(bm, layoutParams3);
        bTR btr = new bTR(this);
        btr.setVisibility(8);
        btr.setId(com.bytedance.sdk.openadsdk.utils.YWK.Vf);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams4.topMargin = Ayh.vDE((Context) this, 10.0f);
        eVVar.addView(btr, layoutParams4);
        Is is = new Is(this);
        is.setId(com.bytedance.sdk.openadsdk.utils.YWK.Ki);
        is.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        is.setVisibility(8);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(Ayh.vDE((Context) this, 44.0f), Ayh.vDE((Context) this, 44.0f));
        layoutParams5.addRule(9);
        layoutParams5.leftMargin = Ayh.vDE((Context) this, 5.0f);
        btr.addView(is, layoutParams5);
        Da da = new Da(this);
        int i = com.bytedance.sdk.openadsdk.utils.YWK.oGK;
        da.setId(i);
        da.setBackground(com.bytedance.sdk.openadsdk.utils.PLq.Is((Context) this, "tt_circle_solid_mian"));
        da.setGravity(17);
        da.setTextColor(-1);
        da.setTextSize(2, 19.0f);
        da.setTypeface(Typeface.DEFAULT_BOLD);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(Ayh.vDE((Context) this, 44.0f), Ayh.vDE((Context) this, 44.0f));
        layoutParams6.addRule(9);
        layoutParams6.leftMargin = Ayh.vDE((Context) this, 5.0f);
        btr.addView(da, layoutParams6);
        Da da2 = new Da(this);
        da2.setId(com.bytedance.sdk.openadsdk.utils.YWK.qE);
        da2.setMaxLines(1);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        da2.setEllipsize(truncateAt);
        da2.setTextColor(Color.parseColor("#e5000000"));
        da2.setTextSize(2, 12.0f);
        RelativeLayout.LayoutParams BsUTWEAMAI = C3038OoooO.BsUTWEAMAI(-2, -2, 15);
        BsUTWEAMAI.leftMargin = Ayh.vDE((Context) this, 5.0f);
        BsUTWEAMAI.rightMargin = Ayh.vDE((Context) this, 80.0f);
        BsUTWEAMAI.addRule(1, i);
        btr.addView(da2, BsUTWEAMAI);
        Da da3 = new Da(this);
        da3.setId(com.bytedance.sdk.openadsdk.utils.YWK.OD);
        da3.setClickable(true);
        da3.setMaxLines(1);
        da3.setEllipsize(truncateAt);
        da3.setFocusable(true);
        da3.setGravity(17);
        da3.setText(iEF.Is((Context) this, "tt_video_mobile_go_detail"));
        da3.setTextColor(-1);
        da3.setTextSize(2, 14.0f);
        da3.setPadding(Ayh.vDE((Context) this, 2.0f), Ayh.vDE((Context) this, 2.0f), Ayh.vDE((Context) this, 2.0f), Ayh.vDE((Context) this, 2.0f));
        da3.setBackground(com.bytedance.sdk.openadsdk.utils.PLq.Is((Context) this, "tt_ad_cover_btn_begin_bg"));
        RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(Ayh.vDE((Context) this, 90.0f), Ayh.vDE((Context) this, 36.0f));
        layoutParams7.addRule(11);
        layoutParams7.addRule(15);
        layoutParams7.rightMargin = Ayh.vDE((Context) this, 5.0f);
        btr.addView(da3, layoutParams7);
        com.bytedance.sdk.openadsdk.core.eV.Eq eq3 = new com.bytedance.sdk.openadsdk.core.eV.Eq(this);
        eVVar.addView(eq3, new LinearLayout.LayoutParams(-1, -1));
        rJU rju = new rJU(this);
        rju.setId(com.bytedance.sdk.openadsdk.utils.YWK.UYW);
        FrameLayout.LayoutParams layoutParams8 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams8.topMargin = Ayh.vDE((Context) this, 2.0f);
        eq3.addView(rju, layoutParams8);
        bTR btr2 = new bTR(this);
        btr2.setId(com.bytedance.sdk.openadsdk.utils.YWK.sO);
        btr2.setBackgroundColor(Color.parseColor("#F8F8F8"));
        eq3.addView(btr2, new FrameLayout.LayoutParams(-1, -1));
        eAq eaq = new eAq(this);
        eaq.setId(com.bytedance.sdk.openadsdk.utils.YWK.vNj);
        btr2.addView(eaq, new RelativeLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.core.eV.eV eVVar3 = new com.bytedance.sdk.openadsdk.core.eV.eV(this);
        eVVar3.setId(com.bytedance.sdk.openadsdk.utils.YWK.Zgl);
        eVVar3.setOrientation(1);
        eVVar3.setVisibility(8);
        RelativeLayout.LayoutParams layoutParams9 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams9.addRule(13);
        btr2.addView(eVVar3, layoutParams9);
        com.bytedance.sdk.openadsdk.core.widget.uQ uQVar = new com.bytedance.sdk.openadsdk.core.widget.uQ(this);
        uQVar.setId(com.bytedance.sdk.openadsdk.utils.YWK.qeX);
        LinearLayout.LayoutParams layoutParams10 = new LinearLayout.LayoutParams(Ayh.vDE((Context) this, 80.0f), Ayh.vDE((Context) this, 80.0f));
        layoutParams10.gravity = 17;
        eVVar3.addView(uQVar, layoutParams10);
        Da da4 = new Da(this);
        da4.setId(com.bytedance.sdk.openadsdk.utils.YWK.Dr);
        da4.setTextColor(Color.parseColor("#161823"));
        da4.setTextSize(0, (float) Ayh.vDE((Context) this, 24.0f));
        LinearLayout.LayoutParams layoutParams11 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams11.gravity = 17;
        layoutParams11.topMargin = Ayh.vDE((Context) this, 12.0f);
        eVVar3.addView(da4, layoutParams11);
        Da da5 = new Da(this);
        da5.setId(com.bytedance.sdk.openadsdk.utils.YWK.SFV);
        da5.setTextColor(Color.parseColor("#80161823"));
        da5.setTextSize(0, (float) Ayh.vDE((Context) this, 16.0f));
        da5.setTextAlignment(4);
        LinearLayout.LayoutParams layoutParams12 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams12.gravity = 17;
        int vDE2 = Ayh.vDE((Context) this, 60.0f);
        layoutParams12.rightMargin = vDE2;
        layoutParams12.leftMargin = vDE2;
        layoutParams12.topMargin = Ayh.vDE((Context) this, 8.0f);
        eVVar3.addView(da5, layoutParams12);
        Da da6 = new Da(this);
        da6.setId(com.bytedance.sdk.openadsdk.utils.YWK.Zc);
        da6.setGravity(17);
        da6.setTextColor(-1);
        da6.setText(iEF.Is((Context) this, "tt_video_mobile_go_detail"));
        da6.setBackground(com.bytedance.sdk.openadsdk.utils.PLq.Is((Context) this, "tt_reward_video_download_btn_bg"));
        LinearLayout.LayoutParams layoutParams13 = new LinearLayout.LayoutParams(Ayh.vDE((Context) this, 255.0f), Ayh.vDE((Context) this, 44.0f));
        layoutParams13.gravity = 17;
        layoutParams13.topMargin = Ayh.vDE((Context) this, 32.0f);
        eVVar3.addView(da6, layoutParams13);
        PAGLogoView pAGLogoView = new PAGLogoView(this);
        this.mKm = pAGLogoView;
        pAGLogoView.setId(com.bytedance.sdk.openadsdk.utils.YWK.sIi);
        this.mKm.setVisibility(8);
        RelativeLayout.LayoutParams layoutParams14 = new RelativeLayout.LayoutParams(-2, Ayh.vDE((Context) this, 14.0f));
        layoutParams14.addRule(12);
        layoutParams14.leftMargin = Ayh.vDE((Context) this, 18.0f);
        layoutParams14.bottomMargin = Ayh.vDE((Context) this, 61.0f);
        btr2.addView(this.mKm, layoutParams14);
        com.bytedance.sdk.openadsdk.common.Bm bm2 = new com.bytedance.sdk.openadsdk.common.Bm(this, new Bm.Is() {
            public View Is(Context context) {
                return new com.bytedance.sdk.openadsdk.common.bTR(context);
            }
        });
        bm2.setId(com.bytedance.sdk.openadsdk.utils.YWK.UJ);
        FrameLayout.LayoutParams layoutParams15 = new FrameLayout.LayoutParams(-1, Ayh.vDE((Context) this, 48.0f));
        layoutParams15.gravity = 81;
        eq3.addView(bm2, layoutParams15);
        com.bytedance.sdk.openadsdk.common.Bm bm3 = new com.bytedance.sdk.openadsdk.common.Bm(this, new Bm.Is() {
            public View Is(Context context) {
                return new com.bytedance.sdk.openadsdk.common.Da(context);
            }
        });
        bm3.setId(com.bytedance.sdk.openadsdk.utils.YWK.pM);
        FrameLayout.LayoutParams layoutParams16 = new FrameLayout.LayoutParams(-1, Ayh.vDE((Context) this, 44.0f));
        layoutParams16.gravity = 80;
        eq3.addView(bm3, layoutParams16);
        return eVVar;
    }
}
