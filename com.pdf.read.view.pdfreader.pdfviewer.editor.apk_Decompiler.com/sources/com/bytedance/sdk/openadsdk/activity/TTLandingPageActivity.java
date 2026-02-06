package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.DownloadListener;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.bykv.vk.openvk.preload.falconx.loader.ILoader;
import com.bykv.vk.openvk.preload.geckox.model.WebResourceResponseModel;
import com.bytedance.sdk.component.utils.iEF;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.Dv.Is.Is.bTR;
import com.bytedance.sdk.openadsdk.EM.Eq;
import com.bytedance.sdk.openadsdk.EM.PLq;
import com.bytedance.sdk.openadsdk.EM.nO;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.common.Bm;
import com.bytedance.sdk.openadsdk.common.EM;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.common.eAq;
import com.bytedance.sdk.openadsdk.common.sWS;
import com.bytedance.sdk.openadsdk.core.DaZ;
import com.bytedance.sdk.openadsdk.core.JB;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.core.vW;
import com.bytedance.sdk.openadsdk.core.widget.Is.eV;
import com.bytedance.sdk.openadsdk.core.widget.Is.rJU;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import com.bytedance.sdk.openadsdk.utils.Dv;
import com.bytedance.sdk.openadsdk.utils.VH;
import com.bytedance.sdk.openadsdk.utils.YWK;
import com.bytedance.sdk.openadsdk.utils.jT;
import com.bytedance.sdk.openadsdk.utils.sp;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

public class TTLandingPageActivity extends TTBaseLandingPageActivity {
    private String Ayh = "ダウンロード";
    private String Bm;
    /* access modifiers changed from: private */
    public final AtomicInteger DaZ = new AtomicInteger(0);
    /* access modifiers changed from: private */
    public feP Dv;
    final AtomicBoolean EM = new AtomicBoolean(false);
    TTAdDislikeToast Eq;
    private final AtomicBoolean HO = new AtomicBoolean(true);
    private String ID;
    PLq Is;
    /* access modifiers changed from: private */
    public rJU.Is JB;
    private Bm PLq;
    /* access modifiers changed from: private */
    public final AtomicInteger SSI = new AtomicInteger(0);
    private com.bytedance.sdk.openadsdk.utils.Bm Tf;
    private TextView VH;
    /* access modifiers changed from: private */
    public ILoader Xfp;
    private vW YWK;
    private eV Zgl;
    /* access modifiers changed from: private */
    public final AtomicInteger aW = new AtomicInteger(0);
    /* access modifiers changed from: private */
    public ImageView bTR;
    private boolean by;
    /* access modifiers changed from: private */
    public Button eAq;
    final AtomicBoolean eV = new AtomicBoolean(false);
    private String feP;
    private int hi;
    /* access modifiers changed from: private */
    public String iEF;
    private EM jT;
    private Context nO;
    /* access modifiers changed from: private */
    public com.bytedance.sdk.component.VH.rJU rJU;
    private String sWS;
    private boolean sp;
    private int uQ;
    sWS vDE;
    /* access modifiers changed from: private */
    public eAq vW;
    /* access modifiers changed from: private */
    public com.bytedance.sdk.openadsdk.core.eV.rJU vZ;
    /* access modifiers changed from: private */
    public com.bytedance.sdk.openadsdk.Dv.Is.Is.rJU ySz;
    private int zN;

    public static class Eq implements View.OnTouchListener {
        private final WeakReference<PLq> Is;
        private final WeakReference<EM> vDE;

        public Eq(PLq pLq, EM em) {
            this.Is = new WeakReference<>(pLq);
            this.vDE = new WeakReference<>(em);
        }

        public boolean onTouch(View view, MotionEvent motionEvent) {
            PLq pLq = this.Is.get();
            if (pLq != null) {
                pLq.Is(motionEvent);
            }
            EM em = this.vDE.get();
            if (em == null) {
                return false;
            }
            em.Is(motionEvent);
            return false;
        }
    }

    public static class Is implements nO {
        private final WeakReference<TTLandingPageActivity> EM;
        private final String Eq;
        private final int Is;
        private final feP vDE;

        public Is(int i, feP fep, String str, TTLandingPageActivity tTLandingPageActivity) {
            this.Is = i;
            this.vDE = fep;
            this.Eq = str;
            this.EM = new WeakReference<>(tTLandingPageActivity);
        }

        public void Is(int i) {
            TTLandingPageActivity tTLandingPageActivity = this.EM.get();
            if (tTLandingPageActivity != null) {
                Eq.Is.Is(this.Is, tTLandingPageActivity.SSI.get(), tTLandingPageActivity.aW.get(), tTLandingPageActivity.DaZ.get() - tTLandingPageActivity.aW.get(), this.vDE, this.Eq, i);
            }
        }
    }

    public static class vDE implements View.OnScrollChangeListener {
        private final WeakReference<PLq> Is;

        public vDE(PLq pLq) {
            this.Is = new WeakReference<>(pLq);
        }

        public void onScrollChange(View view, int i, int i2, int i3, int i4) {
            PLq pLq = this.Is.get();
            if (pLq != null) {
                pLq.vDE(i2);
            }
        }
    }

    public void onBackPressed() {
        if (!bTR() || this.HO.getAndSet(true)) {
            try {
                super.onBackPressed();
            } catch (Throwable th) {
                ySz.Eq("TTAD.LandingPageAct", "onBackPressed: ", th.getMessage());
            }
        } else {
            Da();
            vDE(0);
        }
    }

    public void onConfigurationChanged(Configuration configuration) {
        try {
            super.onConfigurationChanged(configuration);
        } catch (Throwable unused) {
        }
        Eq();
    }

    public void onCreate(@Nullable Bundle bundle) {
        String str;
        Is(3);
        super.onCreate(bundle);
        if (!com.bytedance.sdk.openadsdk.core.Bm.eV()) {
            finish();
            return;
        }
        try {
            uQ.vDE(this);
        } catch (Throwable unused) {
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        Intent intent = getIntent();
        if (com.bytedance.sdk.openadsdk.multipro.vDE.Eq()) {
            this.sp = intent.getBooleanExtra("only_loading", false);
        } else {
            feP Is2 = DaZ.Is().Is(DaZ.Is(intent));
            this.Dv = Is2;
            if (Is2 != null) {
                this.sp = Is2.nO();
            }
        }
        try {
            setContentView(vDE());
            this.feP = "";
            vDE(4);
            if (com.bytedance.sdk.openadsdk.multipro.vDE.Eq()) {
                String stringExtra = intent.getStringExtra(TTAdConstant.MULTI_PROCESS_MATERIALMETA);
                if (stringExtra != null) {
                    try {
                        this.Dv = com.bytedance.sdk.openadsdk.core.vDE.Is(new JSONObject(stringExtra));
                    } catch (Exception e) {
                        ySz.Is("TTAD.LandingPageAct", "TTLandingPageActivity - onCreate MultiGlobalInfo : ", e);
                    }
                }
                this.feP = intent.getStringExtra("url");
                this.ID = intent.getStringExtra("event_tag");
                this.uQ = intent.getIntExtra("source", -1);
                this.Bm = intent.getStringExtra("adid");
                this.sWS = intent.getStringExtra("log_extra");
                str = intent.getStringExtra("web_title");
                this.iEF = intent.getStringExtra("gecko_id");
            } else {
                feP fep = this.Dv;
                if (fep != null) {
                    this.Bm = fep.GVh();
                    this.sWS = this.Dv.TO();
                    this.iEF = this.Dv.kGI();
                    str = this.Dv.qw();
                    this.feP = this.Dv.bTR();
                    this.uQ = this.Dv.VH();
                    this.ID = this.Dv.Da();
                } else {
                    str = null;
                }
            }
            if (this.Dv == null) {
                finish();
                return;
            }
            eV();
            if (!TextUtils.isEmpty(this.iEF)) {
                this.Xfp = com.bytedance.sdk.openadsdk.bTR.vDE.Is().vDE();
                int Is3 = com.bytedance.sdk.openadsdk.bTR.vDE.Is().Is(this.Xfp, this.iEF);
                this.hi = Is3;
                this.zN = Is3 > 0 ? 2 : 0;
            }
            this.nO = this;
            if (this.rJU != null) {
                com.bytedance.sdk.openadsdk.core.widget.Is.Eq.Is((Context) this).Is(false).vDE(false).Is(this.rJU.getWebView());
            }
            com.bytedance.sdk.component.VH.rJU rju = this.rJU;
            if (!(rju == null || rju.getWebView() == null)) {
                PLq vDE2 = new PLq(this.Dv, this.rJU.getWebView(), new Is(this.hi, this.Dv, "landingpage", this), this.zN).vDE(true);
                this.Is = vDE2;
                this.JB = vDE2.Is;
                this.jT = sp.Is(this.Dv, this.rJU, this.nO, this.ID);
            }
            rJU();
            com.bytedance.sdk.component.VH.rJU rju2 = this.rJU;
            if (rju2 != null) {
                rju2.setLandingPage(true);
                this.rJU.setTag("landingpage");
                this.rJU.setMaterialMeta(this.Dv.rIP());
            }
            AnonymousClass1 r6 = new eV(this.nO, this.YWK, this.Bm, this.jT, this.Is, true) {
                public void onPageFinished(WebView webView, String str) {
                    super.onPageFinished(webView, str);
                    try {
                        if (TTLandingPageActivity.this.vZ != null && !TTLandingPageActivity.this.isFinishing()) {
                            TTLandingPageActivity.this.vZ.setVisibility(8);
                        }
                    } catch (Throwable unused) {
                    }
                    if (TTLandingPageActivity.this.vW != null) {
                        TTLandingPageActivity.this.vW.vDE();
                    }
                }

                public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
                    try {
                        if (TextUtils.isEmpty(TTLandingPageActivity.this.iEF)) {
                            return super.shouldInterceptRequest(webView, str);
                        }
                        TTLandingPageActivity.this.DaZ.incrementAndGet();
                        WebResourceResponseModel Is2 = com.bytedance.sdk.openadsdk.bTR.vDE.Is().Is(TTLandingPageActivity.this.Xfp, TTLandingPageActivity.this.iEF, str);
                        if (Is2 == null || Is2.getWebResourceResponse() == null) {
                            if (Is2 != null && Is2.getMsg() == 2) {
                                TTLandingPageActivity.this.SSI.incrementAndGet();
                            }
                            return super.shouldInterceptRequest(webView, str);
                        }
                        TTLandingPageActivity.this.aW.incrementAndGet();
                        return Is2.getWebResourceResponse();
                    } catch (Throwable th) {
                        ySz.Is("TTAD.LandingPageAct", "shouldInterceptRequest url error", th);
                        return super.shouldInterceptRequest(webView, str);
                    }
                }
            };
            this.Zgl = r6;
            r6.Is(this.Dv);
            this.Zgl.Is("landingpage");
            com.bytedance.sdk.component.VH.rJU rju3 = this.rJU;
            if (rju3 != null) {
                rju3.setWebViewClient(this.Zgl);
                com.bytedance.sdk.component.VH.rJU rju4 = this.rJU;
                if (rju4 != null) {
                    rju4.setUserAgentString(Dv.Is(rju4.getWebView(), (int) BuildConfig.VERSION_CODE));
                }
                com.bytedance.sdk.component.VH.rJU rju5 = this.rJU;
                if (rju5 != null) {
                    rju5.setMixedContentMode(0);
                }
            }
            com.bytedance.sdk.openadsdk.EM.Eq.Is(this.Dv, "landingpage", this.zN);
            com.bytedance.sdk.component.VH.rJU rju6 = this.rJU;
            if (rju6 != null) {
                com.bytedance.sdk.openadsdk.utils.feP.Is(rju6, this.feP);
                this.rJU.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.Is.EM(this.YWK, this.Is, this.jT) {
                    public void onProgressChanged(WebView webView, int i) {
                        super.onProgressChanged(webView, i);
                        if (TTLandingPageActivity.this.vW != null) {
                            TTLandingPageActivity.this.vW.Is(i);
                        }
                        if (TTLandingPageActivity.this.vZ != null && !TTLandingPageActivity.this.isFinishing()) {
                            if (i != 100 || !TTLandingPageActivity.this.vZ.isShown()) {
                                TTLandingPageActivity.this.vZ.setProgress(i);
                            } else {
                                TTLandingPageActivity.this.vZ.setVisibility(8);
                            }
                        }
                    }
                });
                if (this.rJU.getWebView() != null) {
                    this.rJU.getWebView().setOnScrollChangeListener(new vDE(this.Is));
                    this.rJU.getWebView().setOnTouchListener(new Eq(this.Is, this.jT));
                }
                this.rJU.setDownloadListener(new DownloadListener() {
                    public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
                        if (TTLandingPageActivity.this.ySz != null) {
                            TTLandingPageActivity.this.ySz.Eq(TTLandingPageActivity.this.Dv);
                        }
                    }
                });
            }
            TextView textView = this.VH;
            if (textView != null) {
                if (TextUtils.isEmpty(str)) {
                    str = iEF.Is((Context) this, "tt_web_title_default");
                }
                textView.setText(str);
            }
            Eq();
            com.bytedance.sdk.openadsdk.utils.Bm Is4 = VH.Is(this, new VH.Is() {
                public View Is() {
                    return TTLandingPageActivity.this.bTR;
                }

                public void vDE() {
                }
            });
            this.Tf = Is4;
            Is4.Is(0);
            Eq.Is.Is(SystemClock.elapsedRealtime() - elapsedRealtime, this.Dv, "landingpage", this.Xfp, this.iEF);
        } catch (Throwable unused2) {
            finish();
        }
    }

    public void onDestroy() {
        com.bytedance.sdk.component.VH.rJU rju;
        super.onDestroy();
        PLq pLq = this.Is;
        if (!(pLq == null || (rju = this.rJU) == null)) {
            pLq.Is(rju);
        }
        try {
            if (getWindow() != null) {
                ((ViewGroup) getWindow().getDecorView()).removeAllViews();
            }
        } catch (Throwable unused) {
        }
        com.bytedance.sdk.component.VH.rJU rju2 = this.rJU;
        if (rju2 != null) {
            JB.Is(rju2.getWebView());
        }
        this.rJU = null;
        vW vWVar = this.YWK;
        if (vWVar != null) {
            vWVar.eAq();
        }
        PLq pLq2 = this.Is;
        if (pLq2 != null) {
            pLq2.EM(true);
        }
        if (!TextUtils.isEmpty(this.iEF)) {
            Eq.Is.Is(this.aW.get(), this.DaZ.get(), this.Dv);
        }
        com.bytedance.sdk.openadsdk.bTR.vDE.Is().Is(this.Xfp);
        com.bytedance.sdk.openadsdk.utils.Bm bm = this.Tf;
        if (bm != null) {
            bm.Eq();
        }
    }

    public void onPause() {
        super.onPause();
        com.bytedance.sdk.openadsdk.utils.Bm bm = this.Tf;
        if (bm != null) {
            bm.vDE();
        }
    }

    public void onResume() {
        super.onResume();
        vW vWVar = this.YWK;
        if (vWVar != null) {
            vWVar.PLq();
        }
        PLq pLq = this.Is;
        if (pLq != null) {
            pLq.bTR();
        }
        if (!this.by) {
            this.by = true;
            Is(4);
        }
        com.bytedance.sdk.openadsdk.utils.Bm bm = this.Tf;
        if (bm != null) {
            bm.Is();
        }
    }

    public void onStart() {
        super.onStart();
        com.bytedance.sdk.openadsdk.utils.EM.Is((Activity) this, this.Dv);
    }

    public void onStop() {
        super.onStop();
        PLq pLq = this.Is;
        if (pLq != null) {
            pLq.Da();
        }
    }

    private void Da() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("isBackIntercept", true);
            this.YWK.Is("temai_back_event", jSONObject);
        } catch (Exception unused) {
        }
    }

    private String EM() {
        feP fep = this.Dv;
        if (fep != null && !TextUtils.isEmpty(fep.tXw())) {
            this.Ayh = this.Dv.tXw();
        }
        return this.Ayh;
    }

    private void Eq() {
        feP fep = this.Dv;
        if (fep != null && fep.tm() == 4) {
            Bm bm = this.PLq;
            if (bm != null) {
                bm.setVisibility(0);
            }
            Button button = (Button) findViewById(YWK.yy);
            this.eAq = button;
            if (button != null) {
                Is(EM());
                if (this.ySz == null) {
                    this.ySz = bTR.Is(this, TextUtils.isEmpty(this.ID) ? sp.vDE(this.uQ) : this.ID);
                }
                com.bytedance.sdk.openadsdk.core.vDE.Is is = new com.bytedance.sdk.openadsdk.core.vDE.Is(this, this.Dv, this.ID, this.uQ);
                is.Is(false);
                this.eAq.setOnClickListener(is);
                this.eAq.setOnTouchListener(is);
                is.Eq(true);
                is.Is(this.ySz);
            }
        }
    }

    private void Is(int i) {
        if (i != 1) {
            setRequestedOrientation(i);
        }
    }

    /* access modifiers changed from: private */
    public void PLq() {
        TTAdDislikeToast tTAdDislikeToast;
        if (!isFinishing() && (tTAdDislikeToast = this.Eq) != null) {
            tTAdDislikeToast.show(TTAdDislikeToast.getDislikeSendTip());
        }
    }

    private void VH() {
        try {
            if (this.vDE == null) {
                sWS sws = new sWS(this.nO, this.Dv);
                this.vDE = sws;
                sws.setDislikeSource("landing_page");
                this.vDE.setCallback(new sWS.Is() {
                    public void Is(View view) {
                        TTLandingPageActivity.this.EM.set(true);
                    }

                    public void vDE(View view) {
                        TTLandingPageActivity.this.EM.set(false);
                    }

                    public void Is(FilterWord filterWord) {
                        if (!TTLandingPageActivity.this.eV.get() && filterWord != null && !filterWord.hasSecondOptions()) {
                            TTLandingPageActivity.this.eV.set(true);
                            TTLandingPageActivity.this.PLq();
                        }
                    }
                });
            }
            FrameLayout frameLayout = (FrameLayout) findViewById(16908290);
            frameLayout.addView(this.vDE);
            if (this.Eq == null) {
                TTAdDislikeToast tTAdDislikeToast = new TTAdDislikeToast(this.nO);
                this.Eq = tTAdDislikeToast;
                frameLayout.addView(tTAdDislikeToast);
            }
        } catch (Throwable th) {
            ApmHelper.reportCustomError("initDislike error", "LandingPageActivity", th);
        }
    }

    /* access modifiers changed from: private */
    public boolean bTR() {
        return !TextUtils.isEmpty(this.feP) && this.feP.contains("__luban_sdk");
    }

    private void eV() {
        com.bytedance.sdk.component.VH.rJU rju = (com.bytedance.sdk.component.VH.rJU) findViewById(YWK.UYW);
        this.rJU = rju;
        sp.Is(this.Dv, rju);
        this.PLq = (Bm) findViewById(YWK.UJ);
        Bm bm = (Bm) findViewById(YWK.lc);
        eAq eaq = (eAq) findViewById(520093721);
        this.vW = eaq;
        if (eaq != null) {
            eaq.Is(this.Dv);
            this.vW.Is();
        }
        if (bm != null) {
            bm.setVisibility(0);
        }
        ImageView imageView = (ImageView) findViewById(520093720);
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() {
                public void onClick(View view) {
                    if (TTLandingPageActivity.this.rJU != null) {
                        if (TTLandingPageActivity.this.JB != null) {
                            TTLandingPageActivity.this.JB.Is();
                        }
                        if (TTLandingPageActivity.this.rJU.VH()) {
                            TTLandingPageActivity.this.rJU.nO();
                        } else if (TTLandingPageActivity.this.bTR()) {
                            TTLandingPageActivity.this.onBackPressed();
                        } else {
                            TTLandingPageActivity.this.finish();
                        }
                    }
                }
            });
        }
        ImageView imageView2 = (ImageView) findViewById(520093716);
        this.bTR = imageView2;
        if (imageView2 != null) {
            imageView2.setOnClickListener(new View.OnClickListener() {
                public void onClick(View view) {
                    TTLandingPageActivity.this.finish();
                }
            });
        }
        this.VH = (TextView) findViewById(YWK.sJ);
        com.bytedance.sdk.openadsdk.core.eV.rJU rju2 = (com.bytedance.sdk.openadsdk.core.eV.rJU) findViewById(YWK.vH);
        this.vZ = rju2;
        if (rju2 != null) {
            rju2.setVisibility(0);
        }
        View findViewById = findViewById(YWK.NGr);
        if (findViewById != null) {
            findViewById.setOnClickListener(new View.OnClickListener() {
                public void onClick(View view) {
                    TTLandingPageActivity.this.Is();
                }
            });
        }
    }

    private void nO() {
        TTAdDislikeToast tTAdDislikeToast = this.Eq;
        if (tTAdDislikeToast != null) {
            tTAdDislikeToast.show(TTAdDislikeToast.getDislikeTip());
        }
    }

    private void rJU() {
        vW vWVar = new vW(this);
        this.YWK = vWVar;
        vWVar.vDE(this.rJU).Eq(this.Bm).EM(this.sWS).Is(this.Dv).vDE(this.uQ).Is(this.Dv.CM()).eV(this.Dv.pUl()).Is(this.rJU).vDE("landingpage");
    }

    private View vDE() {
        com.bytedance.sdk.openadsdk.core.eV.Eq eq = new com.bytedance.sdk.openadsdk.core.eV.Eq(this);
        if (Build.VERSION.SDK_INT >= 35) {
            eq.setFitsSystemWindows(true);
        }
        com.bytedance.sdk.openadsdk.core.eV.eV eVVar = new com.bytedance.sdk.openadsdk.core.eV.eV(this);
        eVVar.setOrientation(1);
        eq.addView(eVVar, new FrameLayout.LayoutParams(-1, -1));
        Bm bm = new Bm(this, new Bm.Is() {
            public View Is(Context context) {
                return new com.bytedance.sdk.openadsdk.common.nO(context);
            }
        });
        bm.setId(YWK.lc);
        eVVar.addView(bm, new LinearLayout.LayoutParams(-1, Ayh.vDE((Context) this, 44.0f)));
        com.bytedance.sdk.openadsdk.core.eV.Eq eq2 = new com.bytedance.sdk.openadsdk.core.eV.Eq(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0);
        layoutParams.weight = 1.0f;
        eVVar.addView(eq2, layoutParams);
        com.bytedance.sdk.component.VH.rJU rju = new com.bytedance.sdk.component.VH.rJU(this);
        rju.setId(YWK.UYW);
        eq2.addView(rju, new FrameLayout.LayoutParams(-1, -1));
        Bm bm2 = new Bm(this, new Bm.Is() {
            public View Is(Context context) {
                return new com.bytedance.sdk.openadsdk.common.bTR(context);
            }
        });
        bm2.setId(YWK.UJ);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams2.gravity = 81;
        eq2.addView(bm2, layoutParams2);
        com.bytedance.sdk.openadsdk.core.eV.rJU rju2 = new com.bytedance.sdk.openadsdk.core.eV.rJU(this, (AttributeSet) null, 16973855);
        rju2.setId(YWK.vH);
        rju2.setProgress(1);
        rju2.setVisibility(8);
        rju2.setProgressDrawable(com.bytedance.sdk.openadsdk.utils.PLq.Is((Context) this, "tt_browser_progress_style"));
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, Ayh.vDE((Context) this, 3.0f));
        layoutParams3.gravity = 49;
        eq2.addView(rju2, layoutParams3);
        eAq eaq = new eAq(this);
        eaq.setOnlyLoading(this.sp);
        eaq.setId(520093721);
        eq.addView(eaq, new FrameLayout.LayoutParams(-1, -1));
        return eq;
    }

    private void Is(final String str) {
        Button button;
        if (!TextUtils.isEmpty(str) && (button = this.eAq) != null) {
            button.post(new Runnable() {
                public void run() {
                    if (TTLandingPageActivity.this.eAq != null && !TTLandingPageActivity.this.isFinishing()) {
                        TTLandingPageActivity.this.eAq.setText(str);
                    }
                }
            });
        }
    }

    public void Is() {
        if (!isFinishing()) {
            if (this.eV.get()) {
                nO();
                return;
            }
            if (this.vDE == null) {
                VH();
            }
            sWS sws = this.vDE;
            if (sws != null) {
                sws.Is();
            }
        }
    }

    private void vDE(final int i) {
        if (this.bTR != null && bTR()) {
            jT.Is((Runnable) new Runnable() {
                public void run() {
                    Ayh.Is((View) TTLandingPageActivity.this.bTR, i);
                }
            });
        }
    }
}
