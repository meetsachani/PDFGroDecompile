package com.bytedance.sdk.openadsdk.core.model;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.http.SslError;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.DownloadListener;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bykv.vk.openvk.preload.falconx.loader.ILoader;
import com.bykv.vk.openvk.preload.geckox.model.WebResourceResponseModel;
import com.bytedance.sdk.component.VH.rJU;
import com.bytedance.sdk.component.eV.YWK;
import com.bytedance.sdk.component.utils.vDE;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.Dv.Is.Is.bTR;
import com.bytedance.sdk.openadsdk.EM.Eq;
import com.bytedance.sdk.openadsdk.EM.PLq;
import com.bytedance.sdk.openadsdk.EM.nO;
import com.bytedance.sdk.openadsdk.activity.TTCeilingLandingPageActivity;
import com.bytedance.sdk.openadsdk.common.EM;
import com.bytedance.sdk.openadsdk.common.eAq;
import com.bytedance.sdk.openadsdk.core.Bm;
import com.bytedance.sdk.openadsdk.core.Da.ySz;
import com.bytedance.sdk.openadsdk.core.DaZ;
import com.bytedance.sdk.openadsdk.core.JB;
import com.bytedance.sdk.openadsdk.core.eV.Da;
import com.bytedance.sdk.openadsdk.core.vW;
import com.bytedance.sdk.openadsdk.core.widget.Is.eV;
import com.bytedance.sdk.openadsdk.core.widget.uQ;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import com.bytedance.sdk.openadsdk.utils.Dv;
import com.bytedance.sdk.openadsdk.utils.feP;
import com.bytedance.sdk.openadsdk.utils.jT;
import com.bytedance.sdk.openadsdk.utils.sp;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.o0O0OOO.C3794eyd3OXAZgV;

public class ID implements Handler.Callback {
    /* access modifiers changed from: private */
    public ValueAnimator AE;
    /* access modifiers changed from: private */
    public PLq Ayh;
    com.bytedance.sdk.openadsdk.core.vDE.vDE Bm;
    FrameLayout Da;
    /* access modifiers changed from: private */
    public eAq DaZ;
    private int Dr;
    private TextView Dv;
    FrameLayout EM;
    TextView Eq;
    private vW HO;
    private uQ Hnc;
    private TextView ID;
    ImageView Is;
    /* access modifiers changed from: private */
    public final com.bytedance.sdk.openadsdk.core.eAq.EM.vDE JB;
    private final AtomicBoolean Ki = new AtomicBoolean(false);
    private final AtomicBoolean LD = new AtomicBoolean(false);
    /* access modifiers changed from: private */
    public AtomicBoolean Lv;
    /* access modifiers changed from: private */
    public String OD;
    ObjectAnimator PLq;
    private int SFV;
    /* access modifiers changed from: private */
    public View SSI;
    /* access modifiers changed from: private */
    public String Tf;
    private ySz UJ;
    /* access modifiers changed from: private */
    public ILoader UYW;
    ObjectAnimator VH;
    private boolean Vf;
    /* access modifiers changed from: private */
    public FrameLayout Xfp;
    private View YWK;
    /* access modifiers changed from: private */
    public EM Zc;
    private int Zgl;
    /* access modifiers changed from: private */
    public long aW;
    final feP bTR;
    /* access modifiers changed from: private */
    public final Activity by;
    /* access modifiers changed from: private */
    public LinearLayout.LayoutParams cW;
    C3794eyd3OXAZgV eAq;
    View eV;
    private final AtomicBoolean fbV = new AtomicBoolean(false);
    private TextView feP;
    private ImageView hi;
    /* access modifiers changed from: private */
    public rJU iEF;
    private final View jT;
    /* access modifiers changed from: private */
    public float lc = -1.0f;
    private vDE mKm;
    ValueAnimator nO;
    /* access modifiers changed from: private */
    public boolean oGK;
    /* access modifiers changed from: private */
    public FrameLayout pM;
    /* access modifiers changed from: private */
    public eV qE;
    /* access modifiers changed from: private */
    public volatile int qeX = 0;
    RelativeLayout rJU;
    /* access modifiers changed from: private */
    public com.bytedance.sdk.openadsdk.core.eV.EM sIi;
    /* access modifiers changed from: private */
    public volatile int sO = 0;
    /* access modifiers changed from: private */
    public Handler sWS;
    /* access modifiers changed from: private */
    public com.bytedance.sdk.openadsdk.Dv.Is.Is.rJU sp;
    private View uQ;
    FrameLayout vDE;
    private Da vH;
    /* access modifiers changed from: private */
    public volatile int vNj = 0;
    /* access modifiers changed from: private */
    public final AtomicBoolean vW = new AtomicBoolean(false);
    com.bytedance.sdk.openadsdk.core.vDE.Is vZ;
    private uQ ySz;
    /* access modifiers changed from: private */
    public View zN;
    private long zcA = -1;

    public static class Is implements com.bytedance.sdk.component.eV.Da {
        public Bitmap Is(Bitmap bitmap) {
            return com.bytedance.sdk.component.adexpress.EM.Is.Is(com.bytedance.sdk.openadsdk.core.uQ.Is(), bitmap, 25);
        }
    }

    public static class vDE implements nO {
        private final WeakReference<ID> EM;
        private final String Eq;
        private final int Is;
        private final feP vDE;

        public vDE(int i, feP fep, String str, ID id) {
            this.Is = i;
            this.vDE = fep;
            this.Eq = str;
            this.EM = new WeakReference<>(id);
        }

        public void Is(int i) {
            ID id = this.EM.get();
            if (id != null) {
                Eq.Is.Is(this.Is, id.qeX, id.vNj, id.sO - id.vNj, this.vDE, this.Eq, i);
            }
        }
    }

    public ID(Activity activity, feP fep, String str, FrameLayout frameLayout, com.bytedance.sdk.openadsdk.core.eAq.EM.vDE vde, View view) {
        Activity activity2 = activity;
        feP fep2 = fep;
        this.by = activity2;
        this.bTR = fep2;
        this.Tf = str;
        this.JB = vde;
        this.jT = view;
        this.Zgl = sp.Is(str);
        if (fep2 != null) {
            this.OD = fep.kGI();
        }
        if (!TextUtils.isEmpty(this.OD)) {
            this.UYW = com.bytedance.sdk.openadsdk.bTR.vDE.Is().vDE();
            int Is2 = com.bytedance.sdk.openadsdk.bTR.vDE.Is().Is(this.UYW, this.OD);
            this.Dr = Is2;
            this.SFV = Is2 > 0 ? 2 : 0;
        }
        boolean EM2 = EM(fep);
        boolean eV2 = eV(fep);
        boolean vDE2 = vDE(fep);
        if (vDE2) {
            this.Tf = "landingpage_split_screen";
        } else if (EM2) {
            this.Tf = "landingpage_direct";
        } else if (eV2) {
            this.Tf = "aggregate_page";
        } else if (Eq(fep)) {
            this.Tf = "landingpage_split_ceiling";
        }
        this.vZ = new com.bytedance.sdk.openadsdk.core.vDE.Is(com.bytedance.sdk.openadsdk.core.uQ.Is(), fep2, this.Tf, sp.Is(str));
        HashMap hashMap = new HashMap();
        hashMap.put("click_scence", 1);
        this.vZ.Is((Map<String, Object>) hashMap);
        View findViewById = activity2.findViewById(16908290);
        this.vZ.Is(findViewById);
        AnonymousClass1 r0 = r1;
        final feP fep3 = fep;
        AnonymousClass1 r1 = new com.bytedance.sdk.openadsdk.core.vDE.vDE(activity, fep, this.Tf, sp.Is(str), true) {
            public boolean Is(nO nOVar, Map<String, Object> map) {
                if (ID.Da(fep3) && ID.this.qE != null) {
                    ID.this.qE.Is(nOVar);
                    ID.this.qE.Is(map);
                    if (ID.bTR(ID.this.bTR) || ID.this.oGK) {
                        return true;
                    }
                }
                return super.Is(nOVar, map);
            }
        };
        this.Bm = r0;
        r0.Is((Map<String, Object>) hashMap);
        this.Bm.Is(findViewById);
        this.Da = frameLayout;
        if (vDE2 || EM2 || eV2) {
            try {
                this.sWS = new Handler(Looper.getMainLooper(), this);
            } catch (Exception e) {
                Log.e("LandingPageModel", "LandingPageModel: ", e);
                return;
            }
        }
        if (EM2 || eV2) {
            Handler handler = this.sWS;
            handler.sendMessage(handler.obtainMessage(100, 0, 0));
        }
    }

    public static /* synthetic */ int Bm(ID id) {
        int i = id.vNj;
        id.vNj = i + 1;
        return i;
    }

    public static /* synthetic */ int eAq(ID id) {
        int i = id.sO;
        id.sO = i + 1;
        return i;
    }

    public static /* synthetic */ int sWS(ID id) {
        int i = id.qeX;
        id.qeX = i + 1;
        return i;
    }

    /* access modifiers changed from: private */
    public boolean vDE(int i) {
        return i == 1 || i == 2 || i == 4 || i == 5;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x002e, code lost:
        r0 = r11.bTR;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean handleMessage(@androidx.annotation.NonNull android.os.Message r12) {
        /*
            r11 = this;
            int r0 = r12.what
            r1 = 1
            r2 = 100
            if (r0 != r2) goto L_0x0075
            int r12 = r12.arg1
            com.bytedance.sdk.openadsdk.core.model.feP r0 = r11.bTR
            boolean r0 = EM((com.bytedance.sdk.openadsdk.core.model.feP) r0)
            if (r0 == 0) goto L_0x0026
            com.bytedance.sdk.openadsdk.core.model.feP r0 = r11.bTR
            if (r0 == 0) goto L_0x0026
            com.bytedance.sdk.openadsdk.core.model.Dv r0 = r0.ID()
            if (r0 == 0) goto L_0x0026
            com.bytedance.sdk.openadsdk.core.model.feP r0 = r11.bTR
            com.bytedance.sdk.openadsdk.core.model.Dv r0 = r0.ID()
            long r3 = r0.vDE()
            goto L_0x0045
        L_0x0026:
            com.bytedance.sdk.openadsdk.core.model.feP r0 = r11.bTR
            boolean r0 = eV((com.bytedance.sdk.openadsdk.core.model.feP) r0)
            if (r0 == 0) goto L_0x0043
            com.bytedance.sdk.openadsdk.core.model.feP r0 = r11.bTR
            if (r0 == 0) goto L_0x0043
            com.bytedance.sdk.openadsdk.core.model.Dv r0 = r0.ID()
            if (r0 == 0) goto L_0x0043
            com.bytedance.sdk.openadsdk.core.model.feP r0 = r11.bTR
            com.bytedance.sdk.openadsdk.core.model.Dv r0 = r0.ID()
            long r3 = r0.EM()
            goto L_0x0045
        L_0x0043:
            r3 = 20
        L_0x0045:
            oOOO0O0O.o0O0OOO.eyd3OXAZgV r0 = r11.eAq
            r5 = 1000(0x3e8, double:4.94E-321)
            if (r0 == 0) goto L_0x0052
            long r7 = (long) r12
            long r7 = r7 * r5
            long r9 = r3 * r5
            r0.Is((long) r7, (long) r9)
        L_0x0052:
            long r7 = (long) r12
            int r0 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r0 < 0) goto L_0x0060
            oOOO0O0O.o0O0OOO.eyd3OXAZgV r12 = r11.eAq
            if (r12 == 0) goto L_0x007c
            long r3 = r3 * r5
            r12.Is((long) r3, (int) r2)
            goto L_0x007c
        L_0x0060:
            if (r0 >= 0) goto L_0x007c
            android.os.Handler r0 = r11.sWS
            if (r0 == 0) goto L_0x007c
            android.os.Message r0 = android.os.Message.obtain()
            r0.what = r2
            int r12 = r12 + r1
            r0.arg1 = r12
            android.os.Handler r12 = r11.sWS
            r12.sendMessageDelayed(r0, r5)
            goto L_0x007c
        L_0x0075:
            r12 = 101(0x65, float:1.42E-43)
            if (r0 != r12) goto L_0x007c
            r11.nO()
        L_0x007c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.model.ID.handleMessage(android.os.Message):boolean");
    }

    private void Bm() {
        this.rJU.setVisibility(8);
        if (!EM(this.bTR) && !eV(this.bTR) && EM() && !Eq(this.bTR)) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, "timeVisible", new float[]{0.0f, 1.0f});
            this.PLq = ofFloat;
            ofFloat.setDuration(100);
            this.PLq.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) ID.this.Xfp.getLayoutParams();
                    layoutParams.weight = (float) (((double) ((Float) valueAnimator.getAnimatedValue()).floatValue()) * 0.25d);
                    ID.this.Is((float) (1.0d - (((double) ((Float) valueAnimator.getAnimatedValue()).floatValue()) * 0.2d)));
                    ID.this.Xfp.setLayoutParams(layoutParams);
                }
            });
            this.PLq.start();
        }
    }

    public static boolean Da(feP fep) {
        if (fep != null) {
            return fep.SFV() == 19 || fep.SFV() == 20;
        }
        return false;
    }

    /* access modifiers changed from: private */
    public boolean Dv() {
        return feP.eV(this.bTR);
    }

    private void ID() {
        if (EM()) {
            this.SSI.setVisibility(0);
            ObjectAnimator duration = ObjectAnimator.ofFloat(this.hi, "translationY", new float[]{16.0f, 0.0f}).setDuration(500);
            this.VH = duration;
            duration.setRepeatMode(2);
            this.VH.setRepeatCount(-1);
            this.VH.start();
            this.SSI.setClickable(true);
            this.SSI.setOnTouchListener(new View.OnTouchListener() {
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    if (!ID.this.oGK) {
                        ID.this.Bm.onTouch(view, motionEvent);
                    }
                    if (motionEvent.getAction() != 3 && motionEvent.getAction() != 1) {
                        return false;
                    }
                    ID.this.nO = ObjectAnimator.ofFloat(this, "timeSlide", new float[]{0.0f, 1.0f});
                    ID.this.nO.setDuration(200);
                    ID.this.nO.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                        public void onAnimationUpdate(ValueAnimator valueAnimator) {
                            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) ID.this.Xfp.getLayoutParams();
                            layoutParams.weight = (float) (((double) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 2.07f)) + 0.25d);
                            ID.this.Is((float) (0.800000011920929d - (((double) ((Float) valueAnimator.getAnimatedValue()).floatValue()) * 0.5d)));
                            ID.this.Xfp.setLayoutParams(layoutParams);
                        }
                    });
                    if (ID.this.Bm.bTR()) {
                        ID.this.SSI.performClick();
                        boolean unused = ID.this.oGK = true;
                    }
                    ID.this.nO.start();
                    ID.this.SSI.setVisibility(8);
                    return true;
                }
            });
            this.SSI.setOnClickListener(this.Bm);
        }
        if (!Dv()) {
            this.Da.setVisibility(8);
            this.vDE.setVisibility(0);
            this.Is.setScaleType(ImageView.ScaleType.FIT_CENTER);
            this.Is.setOnClickListener(new View.OnClickListener() {
                public void onClick(View view) {
                    ID id = ID.this;
                    Eq.vDE(id.bTR, id.Tf);
                }
            });
            feP fep = this.bTR;
            if (!(fep == null || fep.ki() == null || this.bTR.ki().size() <= 0 || this.bTR.ki().get(0) == null || TextUtils.isEmpty(this.bTR.ki().get(0).Is()))) {
                com.bytedance.sdk.openadsdk.ID.vDE.Is().Is(this.bTR.ki().get(0), this.Is, this.bTR, new YWK() {
                    public void Is(com.bytedance.sdk.component.eV.PLq pLq) {
                        if (ID.this.sWS != null) {
                            ID.this.sWS.removeMessages(101);
                        }
                    }

                    public void Is(int i, String str, @Nullable Throwable th) {
                        if (ID.this.sWS != null) {
                            ID.this.sWS.removeMessages(101);
                        }
                        ID.this.nO();
                    }
                });
            }
        }
        try {
            String Is2 = this.bTR.ki().get(0).Is();
            com.bytedance.sdk.openadsdk.VH.EM.Is().Is(Is2).Is(this.bTR.ki().get(0).vDE()).vDE(this.bTR.ki().get(0).Eq()).eV(Ayh.eV(com.bytedance.sdk.openadsdk.core.uQ.Is())).EM(Ayh.Eq(com.bytedance.sdk.openadsdk.core.uQ.Is())).Eq(1).Is((com.bytedance.sdk.component.eV.Da) new Is()).Is((YWK) new com.bytedance.sdk.openadsdk.VH.vDE(this.bTR, Is2, new YWK() {
                public void Is(int i, String str, @Nullable Throwable th) {
                }

                public void Is(com.bytedance.sdk.component.eV.PLq pLq) {
                    Drawable drawable;
                    try {
                        Object vDE = pLq.vDE();
                        if (vDE == null) {
                            return;
                        }
                        if (pLq.Eq() != null) {
                            if (vDE instanceof Bitmap) {
                                drawable = new BitmapDrawable(com.bytedance.sdk.openadsdk.core.uQ.Is().getResources(), (Bitmap) vDE);
                            } else if (vDE instanceof Drawable) {
                                if (vDE instanceof AnimatedImageDrawable) {
                                    ((AnimatedImageDrawable) vDE).start();
                                }
                                drawable = (Drawable) vDE;
                            } else {
                                drawable = null;
                            }
                            if (!ID.this.Dv()) {
                                ID.this.vDE.setBackground(drawable);
                                return;
                            }
                            ID.this.EM.setBackground(drawable);
                            View sWS = ID.this.JB.sWS();
                            if (sWS != null && (sWS.getParent() instanceof View)) {
                                ((View) sWS.getParent()).setBackground(drawable);
                            }
                        }
                    } catch (Exception unused) {
                    }
                }
            }));
        } catch (Exception unused) {
        }
    }

    private void PLq() {
        rJU rju = this.iEF;
        if (!(rju == null || rju.getWebView() == null)) {
            com.bytedance.sdk.openadsdk.core.widget.Is.Eq.Is(com.bytedance.sdk.openadsdk.core.uQ.Is()).Is(false).vDE(false).Is(this.iEF.getWebView());
            rJU rju2 = this.iEF;
            if (!(rju2 == null || rju2.getWebView() == null)) {
                this.mKm = new vDE(this.Dr, this.bTR, this.Tf, this);
                if (!this.iEF.l_() || !(this.iEF.getWebViewClient() instanceof eV)) {
                    this.Ayh = new PLq(this.bTR, this.iEF.getWebView(), this.mKm, this.SFV).vDE(true);
                } else {
                    PLq vDE2 = ((eV) this.iEF.getWebViewClient()).vDE();
                    this.Ayh = vDE2;
                    if (vDE2 != null) {
                        vDE2.Is((nO) this.mKm);
                        this.Ayh.vDE(true);
                    }
                }
                this.Ayh.Is(this.Tf);
                EM Is2 = sp.Is(this.bTR, this.iEF, this.by, this.Tf);
                this.Zc = Is2;
                if (Is2 != null) {
                    Is2.Is(this.Tf);
                }
                sp.Is(this.bTR, this.iEF);
            }
            eAq();
            if (this.iEF.l_()) {
                ySz();
            }
            this.iEF.setLandingPage(true);
            this.iEF.setTag(this.Tf);
            this.iEF.setMaterialMeta(this.bTR.rIP());
            AnonymousClass12 r4 = new eV(com.bytedance.sdk.openadsdk.core.uQ.Is(), this.HO, this.bTR.GVh(), this.Zc, this.Ayh, true) {
                public void onPageFinished(WebView webView, String str) {
                    super.onPageFinished(webView, str);
                    ID.this.vZ();
                }

                public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                    super.onPageStarted(webView, str, bitmap);
                    ID.this.JB.YWK();
                    long unused = ID.this.aW = System.currentTimeMillis();
                    if (ID.vDE(ID.this.bTR) && ID.this.sWS != null && !feP.eV(ID.this.bTR)) {
                        ID.this.sWS.sendEmptyMessageDelayed(101, 2000);
                    }
                }

                public void onReceivedError(WebView webView, int i, String str, String str2) {
                    super.onReceivedError(webView, i, str, str2);
                    String EM = eV.EM(str2);
                    boolean z = false;
                    if (this.bTR != null) {
                        this.bTR.Is(webView, i, str, str2, eV.EM(str2), (webView == null || str2 == null || !str2.equals(webView.getUrl())) ? false : true);
                    }
                    boolean z2 = EM != null && EM.startsWith("image");
                    if (EM != null && EM.startsWith("mp4")) {
                        z = true;
                    }
                    if (!z2 && !z && !ID.this.vW.get()) {
                        ID.this.sWS();
                    }
                }

                public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
                    if (sslErrorHandler != null) {
                        ID.this.sWS();
                    }
                    super.onReceivedSslError(webView, sslErrorHandler, sslError);
                }

                public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
                    try {
                        if (TextUtils.isEmpty(ID.this.OD)) {
                            return super.shouldInterceptRequest(webView, str);
                        }
                        ID.eAq(ID.this);
                        WebResourceResponseModel Is2 = com.bytedance.sdk.openadsdk.bTR.vDE.Is().Is(ID.this.UYW, ID.this.OD, str);
                        if (Is2 == null || Is2.getWebResourceResponse() == null) {
                            if (Is2 != null && Is2.getMsg() == 2) {
                                ID.sWS(ID.this);
                            }
                            return super.shouldInterceptRequest(webView, str);
                        }
                        ID.Bm(ID.this);
                        return Is2.getWebResourceResponse();
                    } catch (Throwable th) {
                        com.bytedance.sdk.component.utils.ySz.Is("LandingPageModel", "shouldInterceptRequest url error", th);
                        return super.shouldInterceptRequest(webView, str);
                    }
                }

                public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                    if (!ID.Eq(ID.this.bTR) || sp.Is(webView) != 1) {
                        return super.shouldOverrideUrlLoading(webView, str);
                    }
                    Intent intent = new Intent(ID.this.by, TTCeilingLandingPageActivity.class);
                    ID.this.bTR.eV(str);
                    intent.putExtra("meta_index", DaZ.Is().Is(ID.this.bTR));
                    com.bytedance.sdk.component.utils.vDE.Is(this.eV, intent, (vDE.C0060vDE) null);
                    return true;
                }
            };
            this.qE = r4;
            this.iEF.setWebViewClient(r4);
            this.qE.Is(this.bTR);
            this.qE.Is(this.Tf);
            this.qE.Is(this.JB);
            this.iEF.setWebChromeClient(new com.bytedance.sdk.openadsdk.core.widget.Is.EM(this.HO, this.Ayh, this.Zc) {
                public void onProgressChanged(WebView webView, int i) {
                    super.onProgressChanged(webView, i);
                    if (ID.this.by != null && !ID.this.by.isFinishing() && i == 100) {
                        ID.this.vZ();
                    }
                    if (ID.this.DaZ != null) {
                        ID.this.DaZ.Is(i);
                    }
                }
            });
            if (this.sp == null) {
                this.sp = bTR.Is(com.bytedance.sdk.openadsdk.core.uQ.Is(), this.Tf);
            }
            this.iEF.setDownloadListener(new DownloadListener() {
                public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
                    if (ID.this.sp != null) {
                        ID.this.sp.Eq(ID.this.bTR);
                    }
                }
            });
            rJU rju3 = this.iEF;
            rju3.setUserAgentString(Dv.Is(rju3.getWebView(), (int) BuildConfig.VERSION_CODE));
            this.iEF.setMixedContentMode(0);
            this.iEF.getWebView().setOnScrollChangeListener(new View.OnScrollChangeListener() {
                public void onScrollChange(View view, int i, int i2, int i3, int i4) {
                    if (ID.this.Ayh != null) {
                        ID.this.Ayh.vDE(i2);
                    }
                }
            });
            this.iEF.getWebView().setOnTouchListener(new View.OnTouchListener() {
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    if (ID.this.VH()) {
                        int action = motionEvent.getAction();
                        if (action == 0) {
                            float unused = ID.this.lc = motionEvent.getY();
                        } else if (action == 1) {
                            if (Ayh.Is(ID.this.lc, motionEvent.getY(), (Context) ID.this.by)) {
                                ID.this.Is(5);
                            }
                        } else if (action == 2) {
                            motionEvent.setAction(3);
                        }
                    }
                    if ((!ID.this.oGK || ID.Da(ID.this.bTR)) && !ID.eV(ID.this.bTR)) {
                        ID.this.Bm.onTouch(view, motionEvent);
                    }
                    if ((!ID.this.oGK || ID.Da(ID.this.bTR)) && !ID.eV(ID.this.bTR) && motionEvent.getAction() == 1 && ID.this.Bm.bTR()) {
                        ID.this.iEF.getWebView().performClick();
                        boolean unused2 = ID.this.oGK = true;
                    }
                    if (ID.this.Ayh != null) {
                        ID.this.Ayh.Is(motionEvent);
                    }
                    if (ID.this.Zc == null) {
                        return false;
                    }
                    ID.this.Zc.Is(motionEvent);
                    return false;
                }
            });
            this.iEF.getWebView().setOnClickListener(this.Bm);
            Eq.Is(this.bTR, this.Tf, this.SFV);
            if (!this.iEF.l_()) {
                feP.Is(this.iEF, this.bTR.iM());
            }
            this.Vf = true;
        }
        rJU rju4 = this.iEF;
        if (rju4 != null && this.DaZ != null && !rju4.Eq()) {
            this.DaZ.Is();
        }
    }

    public static boolean VH(feP fep) {
        return fep != null && fep.SFV() == 19;
    }

    private void YWK() {
        if ((EM(this.bTR) || eV(this.bTR)) && (this.by instanceof com.bytedance.sdk.openadsdk.core.eAq.EM.vDE)) {
            this.JB.YWK();
            this.JB.uQ();
        }
    }

    public static boolean bTR(feP fep) {
        if (fep == null || fep.ww() == 1 || !Da(fep)) {
            return false;
        }
        return true;
    }

    private void eAq() {
        vW vWVar = new vW(this.by);
        this.HO = vWVar;
        vWVar.Is(this.JB);
        this.HO.vDE(this.iEF).Is(com.bytedance.sdk.openadsdk.core.Da.Is.vDE.Is(this.bTR)).Eq(this.bTR.GVh()).EM(this.bTR.TO()).Is(this.bTR).vDE(eV(this.bTR) ? this.Zgl : -1).Is(this.bTR.CM()).vDE(this.Tf).eV(this.bTR.pUl()).Is(this.iEF).Is((com.bytedance.sdk.openadsdk.core.widget.eV) new com.bytedance.sdk.openadsdk.core.widget.eV() {
            public void Is() {
                if (ID.eV(ID.this.bTR) && (ID.this.by instanceof com.bytedance.sdk.openadsdk.core.eAq.EM.vDE)) {
                    ((com.bytedance.sdk.openadsdk.core.eAq.EM.vDE) ID.this.by).e_();
                } else if (ID.this.qE != null) {
                    ID.this.qE.Eq();
                }
            }
        });
    }

    public static boolean eV(feP fep) {
        return fep != null && fep.SFV() == 33;
    }

    public static boolean nO(feP fep) {
        if (fep != null && com.bytedance.sdk.openadsdk.core.uQ.EM().ySz() && fep.uiI() && !vDE(fep) && !EM(fep) && !eV(fep)) {
            return true;
        }
        return false;
    }

    public static boolean rJU(feP fep) {
        return EM(fep) && !VH(fep);
    }

    /* access modifiers changed from: private */
    public void sWS() {
        LinearLayout.LayoutParams layoutParams;
        if (!this.vW.get()) {
            YWK();
            this.Ki.set(true);
            this.JB.PLq();
            eAq eaq = this.DaZ;
            if (eaq != null) {
                eaq.vDE();
            }
            if (eV(this.bTR)) {
                Eq.Is(System.currentTimeMillis(), this.bTR, this.Tf, "show_agg_backup");
                View view = this.uQ;
                if (view != null) {
                    view.setVisibility(0);
                    RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.uQ.getLayoutParams();
                    layoutParams2.addRule(13);
                    layoutParams2.addRule(10, 0);
                    this.uQ.setLayoutParams(layoutParams2);
                    RelativeLayout relativeLayout = this.rJU;
                    if (relativeLayout != null) {
                        relativeLayout.setOnClickListener(new View.OnClickListener() {
                            public void onClick(View view) {
                            }
                        });
                        return;
                    }
                    return;
                }
                return;
            }
            this.YWK.setVisibility(0);
            RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) this.YWK.getLayoutParams();
            layoutParams3.addRule(13);
            layoutParams3.addRule(10, 0);
            this.YWK.setLayoutParams(layoutParams3);
            if (this.bTR.Kc() != null && !TextUtils.isEmpty(this.bTR.Kc().Is())) {
                com.bytedance.sdk.openadsdk.ID.vDE.Is().Is(this.bTR.Kc().Is(), this.bTR.Kc().vDE(), this.bTR.Kc().Eq(), this.ySz, this.bTR);
            }
            this.ID.setText(this.bTR.ob());
            this.Dv.setText(this.bTR.Io());
            if (this.feP != null) {
                vDE();
                this.feP.setClickable(true);
                this.feP.setOnClickListener(this.vZ);
                this.feP.setOnTouchListener(this.vZ);
            }
            if (Eq(this.bTR) && (layoutParams = this.cW) != null) {
                if (layoutParams.weight < 30.0f) {
                    Eq(8);
                } else {
                    Eq(0);
                }
            }
        }
    }

    private void uQ() {
        com.bytedance.sdk.openadsdk.common.PLq loadingStyle;
        eAq eaq = this.DaZ;
        if (!(eaq == null || (loadingStyle = eaq.getLoadingStyle()) == null)) {
            this.Hnc = loadingStyle.vDE();
            this.vH = loadingStyle.Eq();
        }
        com.bytedance.sdk.openadsdk.core.eV.EM em = this.sIi;
        if (em != null) {
            em.setOnClickListener(new View.OnClickListener() {
                public void onClick(View view) {
                    if (ID.this.sIi.getTag() == null) {
                        return;
                    }
                    if (ID.this.sIi.getTag().equals(1)) {
                        ID.this.Is(3);
                    } else if (ID.this.sIi.getTag().equals(2)) {
                        ID.this.Is(4);
                    }
                }
            });
        }
    }

    /* access modifiers changed from: private */
    public void vZ() {
        long j;
        if (!this.vW.get() && !this.Ki.get()) {
            this.vW.set(true);
            if (this.zcA == -1) {
                j = 0;
            } else {
                j = SystemClock.elapsedRealtime() - this.zcA;
            }
            if (Eq(this.bTR)) {
                Eq.Eq(this.bTR, this.Tf, j);
            }
            Eq.Is(this.bTR, this.Tf, System.currentTimeMillis() - this.aW, true);
            Bm();
        }
    }

    private void ySz() {
        rJU rju = this.iEF;
        if (rju != null && rju.getWebView() != null) {
            this.sO = this.iEF.Is;
            this.vNj = this.iEF.vDE;
            this.qeX = this.iEF.Eq;
            if (this.iEF.vDE()) {
                this.JB.YWK();
                this.aW = System.currentTimeMillis();
            }
            if (this.iEF.EM()) {
                vZ();
            }
            if (this.iEF.Eq()) {
                vZ();
                int Is2 = sp.Is(this.iEF.getWebView());
                vDE vde = this.mKm;
                if (vde != null) {
                    int i = 1;
                    if (Is2 != 1) {
                        i = 0;
                    }
                    vde.Is(i);
                }
            }
        }
    }

    public boolean EM() {
        return this.bTR.sLi() == 15 || this.bTR.sLi() == 16;
    }

    public void Eq() {
        if (Dv()) {
            try {
                String OooOOo = this.bTR.Zs().OooOOo();
                com.bytedance.sdk.openadsdk.VH.EM.Is().Is(OooOOo).Is(this.bTR.Zs().SJowARcXwM()).vDE(this.bTR.Zs().OooOo()).eV(Ayh.eV(com.bytedance.sdk.openadsdk.core.uQ.Is())).EM(Ayh.Eq(com.bytedance.sdk.openadsdk.core.uQ.Is())).Eq(2).Is((com.bytedance.sdk.component.eV.Da) new Is()).Is((YWK) new com.bytedance.sdk.openadsdk.VH.vDE(this.bTR, OooOOo, new YWK() {
                    public void Is(int i, String str, @Nullable Throwable th) {
                    }

                    public void Is(com.bytedance.sdk.component.eV.PLq pLq) {
                        try {
                            Object vDE = pLq.vDE();
                            if (vDE == null) {
                                return;
                            }
                            if (pLq.Eq() != null) {
                                BitmapDrawable bitmapDrawable = vDE instanceof Bitmap ? new BitmapDrawable(com.bytedance.sdk.openadsdk.core.uQ.Is().getResources(), (Bitmap) vDE) : null;
                                View sWS = ID.this.JB.sWS();
                                if (bitmapDrawable != null && sWS != null && (sWS.getParent() instanceof View)) {
                                    ((View) sWS.getParent()).setBackground(bitmapDrawable);
                                }
                            }
                        } catch (Throwable th) {
                            com.bytedance.sdk.component.utils.ySz.Eq("LandingPageModel", th.getMessage());
                        }
                    }
                }));
            } catch (Exception unused) {
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0008, code lost:
        r0 = r1.Lv;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean VH() {
        /*
            r1 = this;
            com.bytedance.sdk.openadsdk.core.model.feP r0 = r1.bTR
            boolean r0 = Eq((com.bytedance.sdk.openadsdk.core.model.feP) r0)
            if (r0 == 0) goto L_0x0014
            java.util.concurrent.atomic.AtomicBoolean r0 = r1.Lv
            if (r0 == 0) goto L_0x0014
            boolean r0 = r0.get()
            if (r0 != 0) goto L_0x0014
            r0 = 1
            return r0
        L_0x0014:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.model.ID.VH():boolean");
    }

    public void eV() {
        FrameLayout frameLayout = this.Xfp;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
            View view = this.zN;
            if (view != null) {
                view.setVisibility(0);
            }
        }
    }

    public void rJU() {
        rJU rju;
        PLq pLq = this.Ayh;
        if (!(pLq == null || (rju = this.iEF) == null)) {
            pLq.Is(rju);
        }
        Handler handler = this.sWS;
        if (handler != null) {
            handler.removeCallbacksAndMessages((Object) null);
        }
        ValueAnimator valueAnimator = this.AE;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
            this.AE.cancel();
        }
        ValueAnimator valueAnimator2 = this.nO;
        if (valueAnimator2 != null) {
            valueAnimator2.removeAllUpdateListeners();
            this.nO.cancel();
        }
        ObjectAnimator objectAnimator = this.PLq;
        if (objectAnimator != null) {
            objectAnimator.removeAllUpdateListeners();
            this.PLq.cancel();
        }
        eAq eaq = this.DaZ;
        if (eaq != null) {
            eaq.vDE();
        }
        ObjectAnimator objectAnimator2 = this.VH;
        if (objectAnimator2 != null) {
            objectAnimator2.cancel();
        }
        rJU rju2 = this.iEF;
        if (rju2 != null) {
            JB.Is(rju2.getWebView());
        }
        this.iEF = null;
        vW vWVar = this.HO;
        if (vWVar != null) {
            vWVar.eAq();
        }
        PLq pLq2 = this.Ayh;
        if (pLq2 != null) {
            pLq2.EM(true);
        }
        if (!TextUtils.isEmpty(this.OD) && this.Vf) {
            Eq.Is.Is(this.vNj, this.sO, this.bTR);
        }
        com.bytedance.sdk.openadsdk.bTR.vDE.Is().Is(this.UYW);
    }

    public static boolean EM(feP fep) {
        if (fep == null) {
            return false;
        }
        if (VH(fep)) {
            return true;
        }
        return fep.tm() == 3 && fep.SFV() == 5 && !SSI.vDE(fep) && (fep.DDX() == 0.0f || fep.DDX() == 100.0f);
    }

    public void Da() {
        PLq pLq = this.Ayh;
        if (pLq != null) {
            pLq.Da();
        }
    }

    public void bTR() {
        vW vWVar = this.HO;
        if (vWVar != null) {
            vWVar.PLq();
        }
        PLq pLq = this.Ayh;
        if (pLq != null) {
            pLq.bTR();
        }
    }

    public void nO() {
        if ("landingpage_split_screen".equals(this.Tf) && com.bytedance.sdk.openadsdk.feP.Is.Is("default_split_style", false) && this.LD.compareAndSet(false, true)) {
            jT.Is((Runnable) new Runnable() {
                public void run() {
                    ValueAnimator unused = ID.this.AE = ValueAnimator.ofFloat(new float[]{1.0f, 0.0f});
                    ID.this.AE.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() {
                        public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
                            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            if (ID.this.zN != null) {
                                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) ID.this.zN.getLayoutParams();
                                layoutParams.weight = floatValue;
                                ID.this.zN.setLayoutParams(layoutParams);
                            }
                        }
                    });
                    ID.this.AE.setDuration(500);
                    ID.this.AE.start();
                    if (ID.this.SSI != null) {
                        ID.this.SSI.setVisibility(8);
                    }
                }
            });
        }
    }

    public void vDE() {
        feP fep = this.bTR;
        if (fep != null && !TextUtils.isEmpty(fep.tXw())) {
            this.feP.setText(this.bTR.tXw());
        }
    }

    public static boolean vDE(feP fep) {
        if (fep != null && fep.tm() == 3 && fep.SFV() == 6 && !SSI.vDE(fep) && fep.rXH() == 1 && (fep.DDX() == 0.0f || fep.DDX() == 100.0f)) {
            return true;
        }
        return false;
    }

    public void Is(C3794eyd3OXAZgV eyd3oxazgv) {
        this.eAq = eyd3oxazgv;
    }

    public void Is() {
        View view;
        long j;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        rJU rju = (rJU) this.jT.findViewById(com.bytedance.sdk.openadsdk.utils.YWK.feP);
        this.iEF = rju;
        if (rju == null || feP.Is(this.bTR)) {
            Ayh.Is((View) this.iEF, 8);
        } else if (!this.iEF.l_()) {
            this.iEF.eV();
        }
        this.Xfp = (FrameLayout) this.jT.findViewById(com.bytedance.sdk.openadsdk.utils.YWK.ySz);
        this.DaZ = (eAq) this.jT.findViewById(com.bytedance.sdk.openadsdk.utils.YWK.DaZ);
        this.SSI = this.jT.findViewById(com.bytedance.sdk.openadsdk.utils.YWK.HO);
        this.hi = (ImageView) this.jT.findViewById(com.bytedance.sdk.openadsdk.utils.YWK.iEF);
        this.zN = this.jT.findViewById(com.bytedance.sdk.openadsdk.utils.YWK.JB);
        this.vDE = (FrameLayout) this.jT.findViewById(com.bytedance.sdk.openadsdk.utils.YWK.ID);
        this.Is = (ImageView) this.jT.findViewById(com.bytedance.sdk.openadsdk.utils.YWK.Dv);
        this.rJU = (RelativeLayout) this.jT.findViewById(com.bytedance.sdk.openadsdk.utils.YWK.Xfp);
        this.Eq = (TextView) this.jT.findViewById(com.bytedance.sdk.openadsdk.utils.YWK.UIW);
        this.EM = (FrameLayout) this.jT.findViewById(com.bytedance.sdk.openadsdk.utils.YWK.nO);
        View findViewById = this.jT.findViewById(com.bytedance.sdk.openadsdk.utils.YWK.SSI);
        this.YWK = findViewById;
        if (findViewById == null) {
            this.YWK = this.jT.findViewById(com.bytedance.sdk.openadsdk.utils.YWK.Zgl);
        }
        this.uQ = this.by.findViewById(com.bytedance.sdk.openadsdk.utils.YWK.hi);
        this.ID = (TextView) this.jT.findViewById(com.bytedance.sdk.openadsdk.utils.YWK.aW);
        this.Dv = (TextView) this.jT.findViewById(com.bytedance.sdk.openadsdk.utils.YWK.vW);
        this.ySz = (uQ) this.jT.findViewById(com.bytedance.sdk.openadsdk.utils.YWK.zN);
        this.feP = (TextView) this.jT.findViewById(com.bytedance.sdk.openadsdk.utils.YWK.by);
        if (!(this.Eq == null || this.bTR.ID() == null)) {
            this.Eq.setText(this.bTR.ID().eV());
        }
        this.eV = this.jT.findViewById(com.bytedance.sdk.openadsdk.utils.YWK.Tf);
        this.sIi = (com.bytedance.sdk.openadsdk.core.eV.EM) this.jT.findViewById(com.bytedance.sdk.openadsdk.utils.YWK.vB);
        if ((EM(this.bTR) || vDE(this.bTR) || eV(this.bTR) || Eq(this.bTR)) && this.bTR.ID() != null) {
            View view2 = this.eV;
            if (view2 != null) {
                view2.setVisibility(8);
            }
            if (eV(this.bTR)) {
                j = this.bTR.ID().Eq();
            } else {
                j = this.bTR.ID().Is();
            }
            Bm.Eq().postDelayed(new Runnable() {
                public void run() {
                    if (!ID.this.vW.get()) {
                        ID id = ID.this;
                        Eq.Is(id.bTR, id.Tf, System.currentTimeMillis() - ID.this.aW, false);
                        ID.this.sWS();
                    }
                }
            }, j * 1000);
        }
        PLq();
        if (vDE(this.bTR)) {
            ID();
            if (!EM()) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.Xfp.getLayoutParams();
                layoutParams.weight = 2.33f;
                this.Xfp.setLayoutParams(layoutParams);
            }
        }
        if ((EM(this.bTR) || eV(this.bTR)) && (view = this.zN) != null) {
            view.setVisibility(8);
        }
        eAq eaq = this.DaZ;
        if (eaq != null) {
            eaq.Is(this.bTR);
        }
        if (Eq(this.bTR)) {
            uQ();
        }
        Eq.Is.Is(SystemClock.elapsedRealtime() - elapsedRealtime, this.bTR, this.Tf, this.UYW, this.OD);
    }

    public static boolean Eq(feP fep) {
        if (fep != null && fep.tm() == 3 && fep.Zc() == 38 && fep.rXH() == 1) {
            return true;
        }
        return false;
    }

    /* access modifiers changed from: private */
    public void Eq(int i) {
        Ayh.Is((View) this.Hnc, i);
        Ayh.Is((View) this.vH, i);
        if (this.Ki.get()) {
            Ayh.Is((View) this.ID, i);
            Ayh.Is((View) this.Dv, i);
            Ayh.Is((View) this.ySz, i);
            Ayh.Is((View) this.feP, 0);
        }
    }

    public static boolean Is(feP fep) {
        if (fep == null || VH(fep)) {
            return false;
        }
        if (EM(fep) || vDE(fep) || eV(fep)) {
            return true;
        }
        return false;
    }

    public void Is(float f) {
        try {
            this.JB.Bm();
        } catch (Throwable unused) {
        }
    }

    public void Is(@NonNull ySz ysz, FrameLayout frameLayout) {
        this.UJ = ysz;
        this.pM = frameLayout;
    }

    public void Is(int i) {
        ySz ysz = this.UJ;
        if (ysz != null) {
            ysz.eV(i);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:30:0x006a  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00e8  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00f2  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void Is(int r18, com.bytedance.sdk.component.adexpress.vDE.Bm r19) {
        /*
            r17 = this;
            r15 = r17
            r14 = r18
            r0 = 3
            if (r14 == r0) goto L_0x000e
            boolean r0 = r17.vDE((int) r18)
            if (r0 != 0) goto L_0x000e
            return
        L_0x000e:
            android.widget.FrameLayout r0 = r15.pM
            if (r0 == 0) goto L_0x0014
            if (r19 != 0) goto L_0x0017
        L_0x0014:
            r0 = r15
            goto L_0x0100
        L_0x0017:
            java.util.concurrent.atomic.AtomicBoolean r0 = r15.Lv
            r13 = 1
            if (r0 == 0) goto L_0x0029
            if (r14 != r13) goto L_0x001f
            return
        L_0x001f:
            r1 = 5
            if (r14 != r1) goto L_0x0029
            boolean r0 = r0.get()
            if (r0 == 0) goto L_0x0029
            return
        L_0x0029:
            android.view.View r0 = r15.zN
            android.view.ViewGroup$LayoutParams r0 = r0.getLayoutParams()
            r2 = r0
            android.widget.LinearLayout$LayoutParams r2 = (android.widget.LinearLayout.LayoutParams) r2
            android.widget.FrameLayout r0 = r15.Xfp
            android.view.ViewGroup$LayoutParams r0 = r0.getLayoutParams()
            android.widget.LinearLayout$LayoutParams r0 = (android.widget.LinearLayout.LayoutParams) r0
            r15.cW = r0
            float r3 = r2.weight
            com.bytedance.sdk.openadsdk.core.model.feP r0 = r15.bTR
            com.bytedance.sdk.openadsdk.core.model.uQ r0 = r0.ySz()
            boolean r1 = r17.vDE((int) r18)
            if (r1 == 0) goto L_0x0056
            if (r0 == 0) goto L_0x0053
            int r0 = r0.eV()
        L_0x0050:
            float r0 = (float) r0
        L_0x0051:
            r4 = r0
            goto L_0x0060
        L_0x0053:
            r0 = 1106247680(0x41f00000, float:30.0)
            goto L_0x0051
        L_0x0056:
            if (r0 == 0) goto L_0x005d
            int r0 = r0.rJU()
            goto L_0x0050
        L_0x005d:
            r0 = 1116471296(0x428c0000, float:70.0)
            goto L_0x0051
        L_0x0060:
            android.widget.FrameLayout r0 = r15.pM
            android.view.ViewGroup$LayoutParams r0 = r0.getLayoutParams()
            android.widget.FrameLayout$LayoutParams r0 = (android.widget.FrameLayout.LayoutParams) r0
            if (r0 != 0) goto L_0x0070
            android.widget.FrameLayout$LayoutParams r0 = new android.widget.FrameLayout$LayoutParams
            r1 = -1
            r0.<init>(r1, r1)
        L_0x0070:
            r5 = r0
            int r8 = r5.height
            int r6 = r5.width
            int r10 = r5.leftMargin
            int r12 = r5.topMargin
            android.app.Activity r0 = r15.by
            double r13 = r19.Da()
            float r1 = (float) r13
            int r7 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r0, (float) r1)
            android.app.Activity r0 = r15.by
            double r13 = r19.VH()
            float r1 = (float) r13
            int r9 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r0, (float) r1)
            android.app.Activity r0 = r15.by
            double r13 = r19.rJU()
            float r1 = (float) r13
            int r11 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r0, (float) r1)
            android.app.Activity r0 = r15.by
            double r13 = r19.bTR()
            float r1 = (float) r13
            int r13 = com.bytedance.sdk.openadsdk.utils.Ayh.vDE((android.content.Context) r0, (float) r1)
            r0 = 2
            float[] r0 = new float[r0]
            r0 = {0, 1065353216} // fill-array
            android.animation.ValueAnimator r0 = android.animation.ValueAnimator.ofFloat(r0)
            r15.nO = r0
            r19 = r13
            r13 = 500(0x1f4, double:2.47E-321)
            r0.setDuration(r13)
            android.animation.ValueAnimator r14 = r15.nO
            com.bytedance.sdk.openadsdk.core.model.ID$9 r13 = new com.bytedance.sdk.openadsdk.core.model.ID$9
            r0 = r13
            r1 = r17
            r15 = r13
            r13 = r19
            r16 = r14
            r14 = r18
            r0.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            r0 = r16
            r0.addUpdateListener(r15)
            r0 = r17
            com.bytedance.sdk.openadsdk.core.model.feP r1 = r0.bTR
            java.lang.String r2 = r0.Tf
            r3 = r18
            com.bytedance.sdk.openadsdk.EM.Eq.EM((com.bytedance.sdk.openadsdk.core.model.feP) r1, (java.lang.String) r2, (int) r3)
            android.animation.ValueAnimator r1 = r0.nO
            r1.start()
            java.util.concurrent.atomic.AtomicBoolean r1 = r0.fbV
            r2 = 0
            r3 = 1
            boolean r1 = r1.compareAndSet(r2, r3)
            if (r1 == 0) goto L_0x00ee
            long r1 = android.os.SystemClock.elapsedRealtime()
            r0.zcA = r1
        L_0x00ee:
            com.bytedance.sdk.openadsdk.EM.PLq r1 = r0.Ayh
            if (r1 == 0) goto L_0x00f9
            long r4 = android.os.SystemClock.elapsedRealtime()
            r1.Is((boolean) r3, (long) r4)
        L_0x00f9:
            com.bytedance.sdk.openadsdk.core.eV.EM r1 = r0.sIi
            r2 = 8
            com.bytedance.sdk.openadsdk.utils.Ayh.Is((android.view.View) r1, (int) r2)
        L_0x0100:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.model.ID.Is(int, com.bytedance.sdk.component.adexpress.vDE.Bm):void");
    }
}
