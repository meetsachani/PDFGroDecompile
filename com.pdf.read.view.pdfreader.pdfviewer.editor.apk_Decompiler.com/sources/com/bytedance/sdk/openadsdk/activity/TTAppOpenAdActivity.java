package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.util.Pair;
import android.view.DisplayCutout;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.component.utils.zN;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.EM.bTR;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.IListenerManager;
import com.bytedance.sdk.openadsdk.Is.EM.vDE;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.Xfp.vDE.eV;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.common.sWS;
import com.bytedance.sdk.openadsdk.component.Da.Eq;
import com.bytedance.sdk.openadsdk.component.VH.Da;
import com.bytedance.sdk.openadsdk.component.rJU;
import com.bytedance.sdk.openadsdk.core.Bm;
import com.bytedance.sdk.openadsdk.core.DaZ;
import com.bytedance.sdk.openadsdk.core.Xfp;
import com.bytedance.sdk.openadsdk.core.eAq.EM.Is;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.settings.vZ;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import com.bytedance.sdk.openadsdk.utils.EM;
import com.bytedance.sdk.openadsdk.utils.Zgl;
import com.bytedance.sdk.openadsdk.utils.jT;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.ironsource.d9;
import com.ironsource.sv;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

public class TTAppOpenAdActivity extends TTBaseActivity implements zN.Is, Is.C0079Is {
    private static vDE VH;
    /* access modifiers changed from: private */
    public final AtomicBoolean Bm = new AtomicBoolean(false);
    private final AtomicBoolean DaZ = new AtomicBoolean(false);
    /* access modifiers changed from: private */
    public boolean Dv;
    final AtomicBoolean EM = new AtomicBoolean(false);
    final AtomicBoolean Eq = new AtomicBoolean(false);
    /* access modifiers changed from: private */
    public feP HO;
    /* access modifiers changed from: private */
    public float ID;
    protected final AtomicBoolean Is = new AtomicBoolean(false);
    /* access modifiers changed from: private */
    public final com.bytedance.sdk.openadsdk.component.Is JB = new com.bytedance.sdk.openadsdk.component.Is() {
        public void EM() {
            TTAppOpenAdActivity.this.finish();
        }

        public void Eq() {
            TTAppOpenAdActivity.this.rJU();
            TTAppOpenAdActivity.this.sWS.eV();
            TTAppOpenAdActivity.this.uQ();
            if (TTAppOpenAdActivity.this.Dv) {
                TTAppOpenAdActivity.this.eAq();
            }
            if (TTAppOpenAdActivity.this.vW.bTR() != null && TTAppOpenAdActivity.this.vW.bTR().vDE() != null) {
                TTAppOpenAdActivity.this.vW.bTR().vDE().Is((Is.C0079Is) TTAppOpenAdActivity.this);
            }
        }

        public void Is() {
            TTAppOpenAdActivity.this.HO();
            TTAppOpenAdActivity.this.ySz();
            TTAppOpenAdActivity.this.finish();
        }

        public void eV() {
            TTAppOpenAdActivity.this.Dv();
        }

        public void vDE(long j, int i) {
            Eq bTR;
            StringBuilder sb = new StringBuilder("onError() called with: totalPlayTime = [");
            sb.append(j);
            sb.append("], percent = [");
            sb.append(i);
            sb.append(d9.i.e);
            if (!(TTAppOpenAdActivity.this.vW == null || (bTR = TTAppOpenAdActivity.this.vW.bTR()) == null)) {
                TTAppOpenAdActivity.this.HO();
                bTR.Is(true);
            }
            TTAppOpenAdActivity.this.ySz();
            TTAppOpenAdActivity.this.finish();
        }

        public void Is(long j, long j2) {
            TTAppOpenAdActivity.this.nO.vDE(j);
            TTAppOpenAdActivity tTAppOpenAdActivity = TTAppOpenAdActivity.this;
            if (!tTAppOpenAdActivity.eV && tTAppOpenAdActivity.vW != null && TTAppOpenAdActivity.this.vW.bTR() != null && TTAppOpenAdActivity.this.vW.bTR().eV()) {
                TTAppOpenAdActivity.this.vW.bTR().Da();
            }
            TTAppOpenAdActivity.this.vZ();
            if (TTAppOpenAdActivity.this.vW instanceof com.bytedance.sdk.openadsdk.component.vDE) {
                ((com.bytedance.sdk.openadsdk.component.vDE) TTAppOpenAdActivity.this.vW).Is(j, j2);
            }
        }

        public void vDE(View view) {
            TTAppOpenAdActivity.this.Is();
        }

        public void vDE() {
            boolean unused = TTAppOpenAdActivity.this.Tf = true;
            if (com.bytedance.sdk.openadsdk.feP.Is.Is("splash_auto_close_switch", 0) == 0) {
                TTAppOpenAdActivity.this.bTR();
                TTAppOpenAdActivity.this.finish();
            }
        }

        public void Is(View view) {
            TTAppOpenAdActivity.this.feP();
        }

        public void Is(int i, boolean z) {
            if (TTAppOpenAdActivity.this.vW != null) {
                TTAppOpenAdActivity.this.vW.Is(i, z);
            }
        }
    };
    /* access modifiers changed from: private */
    public com.bytedance.sdk.openadsdk.component.rJU.vDE PLq;
    /* access modifiers changed from: private */
    public int SSI;
    /* access modifiers changed from: private */
    public volatile boolean Tf = false;
    private vDE Xfp;
    /* access modifiers changed from: private */
    public bTR YWK;
    /* access modifiers changed from: private */
    public boolean aW;
    int bTR = -1;
    private AdSlot by;
    private sWS eAq;
    protected boolean eV = false;
    /* access modifiers changed from: private */
    public String feP;
    /* access modifiers changed from: private */
    public int hi;
    private IListenerManager iEF;
    private final Runnable jT = new Runnable() {
        public void run() {
            if (!TTAppOpenAdActivity.this.Bm.get()) {
                if (!(TTAppOpenAdActivity.this.HO == null || !TTAppOpenAdActivity.this.HO.sZy() || TTAppOpenAdActivity.this.HO.LCB() == null || TTAppOpenAdActivity.this.HO.LCB().Is() == null)) {
                    TTAppOpenAdActivity.this.HO.LCB().Is().Is(0);
                }
                bTR unused = TTAppOpenAdActivity.this.YWK = new bTR();
                TTAppOpenAdActivity.this.YWK.Is(System.currentTimeMillis(), 1.0f);
                TTAppOpenAdActivity.this.sWS.eV();
                if (TTAppOpenAdActivity.this.PLq != null) {
                    TTAppOpenAdActivity.this.PLq.vDE();
                }
                if (TTAppOpenAdActivity.this.vW != null) {
                    TTAppOpenAdActivity.this.vW.eV();
                }
                TTAppOpenAdActivity.this.ID();
                View findViewById = TTAppOpenAdActivity.this.findViewById(16908290);
                JSONObject jSONObject = new JSONObject();
                if (findViewById != null) {
                    try {
                        jSONObject.put("width", findViewById.getWidth());
                        jSONObject.put("height", findViewById.getHeight());
                        jSONObject.put("alpha", (double) findViewById.getAlpha());
                    } catch (JSONException e) {
                        Log.e("TTAppOpenAdActivity", "run: ", e);
                        TTAppOpenAdActivity.this.finish();
                        return;
                    }
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("root_view", jSONObject.toString());
                jSONObject2.put("ad_root", TTAppOpenAdActivity.this.SSI);
                jSONObject2.put("openad_creative_type", TTAppOpenAdActivity.this.Dv ? "video_normal_ad" : "image_normal_ad");
                if (Da.Eq() == null) {
                    jSONObject2.put("appicon_acquirefail", "1");
                }
                if (TTAppOpenAdActivity.this.aW || TTAppOpenAdActivity.this.HO.jEv()) {
                    jSONObject2.put("dynamic_show_type", TTAppOpenAdActivity.this.YWK());
                    JSONObject unused2 = TTAppOpenAdActivity.this.Is(jSONObject2);
                }
                jSONObject2.put("is_icon_only", TTAppOpenAdActivity.this.HO.Xfp() ? 1 : 0);
                com.bytedance.sdk.openadsdk.EM.Eq.Is(TTAppOpenAdActivity.this.HO, "open_ad", jSONObject2);
                eV.Is(TTAppOpenAdActivity.this.findViewById(16908290), TTAppOpenAdActivity.this.HO, new eV.Is(TTAppOpenAdActivity.this.YWK()));
                com.bytedance.sdk.openadsdk.Xfp.Is.Eq.Is(TTAppOpenAdActivity.this.HO);
                TTAppOpenAdActivity.this.Bm.set(true);
            }
        }
    };
    /* access modifiers changed from: private */
    public final com.bytedance.sdk.openadsdk.component.Da.Is nO = new com.bytedance.sdk.openadsdk.component.Da.Is();
    long rJU = 0;
    /* access modifiers changed from: private */
    public Zgl sWS = Zgl.Eq();
    /* access modifiers changed from: private */
    public float uQ;
    protected final zN vDE = new zN(Looper.getMainLooper(), this);
    /* access modifiers changed from: private */
    public com.bytedance.sdk.openadsdk.component.Eq vW;
    private TTAdDislikeToast vZ;
    private int ySz;
    /* access modifiers changed from: private */
    public FrameLayout zN;

    public void finish() {
        super.finish();
        overridePendingTransition(0, 0);
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Ayh.Is((Activity) this);
        getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(new View.OnSystemUiVisibilityChangeListener() {
            public void onSystemUiVisibilityChange(int i) {
                if (i == 0) {
                    try {
                        if (!TTAppOpenAdActivity.this.isFinishing()) {
                            TTAppOpenAdActivity.this.getWindow().getDecorView().postDelayed(new Runnable() {
                                public void run() {
                                    Ayh.Is((Activity) TTAppOpenAdActivity.this);
                                }
                            }, 2500);
                        }
                    } catch (Exception e) {
                        ySz.Eq("TTAppOpenAdActivity", e.getMessage());
                    }
                }
            }
        });
    }

    public void onBackPressed() {
        if (uQ.EM().ySz(String.valueOf(this.ySz)) == 1) {
            if (this.nO.Eq() >= ((long) uQ.EM().feP(String.valueOf(this.ySz))) * 1000) {
                feP();
            }
        }
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        uQ.vDE(getApplicationContext());
        if (!vDE(bundle)) {
            finish();
        } else if (!Bm.eV()) {
            finish();
        } else {
            if (bundle != null) {
                com.bytedance.sdk.openadsdk.EM.Eq.eV(this.HO, "open_ad", (JSONObject) null);
            }
            this.Dv = feP.eV(this.HO);
            new StringBuilder("onCreate: isVideo is ").append(this.Dv);
            if (this.Dv) {
                this.nO.Is((float) this.HO.Zs().OooOo00());
            } else {
                this.nO.Is((float) uQ.EM().HO(String.valueOf(this.ySz)));
            }
            com.bytedance.sdk.openadsdk.component.rJU.vDE vde = new com.bytedance.sdk.openadsdk.component.rJU.vDE(this.nO);
            this.PLq = vde;
            vde.Is((com.bytedance.sdk.openadsdk.component.rJU.Is) this.JB);
            Da();
            FrameLayout frameLayout = new FrameLayout(this);
            this.zN = frameLayout;
            frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            try {
                setContentView(this.zN);
                this.zN.post(new Runnable() {
                    /* JADX WARNING: Removed duplicated region for block: B:13:0x0032 A[Catch:{ all -> 0x0023 }] */
                    /* JADX WARNING: Removed duplicated region for block: B:14:0x0067 A[Catch:{ all -> 0x0023 }] */
                    /* Code decompiled incorrectly, please refer to instructions dump. */
                    public void run() {
                        /*
                            r11 = this;
                            com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r0 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch:{ all -> 0x0023 }
                            com.bytedance.sdk.openadsdk.core.model.feP r0 = r0.HO     // Catch:{ all -> 0x0023 }
                            int r0 = r0.mKm()     // Catch:{ all -> 0x0023 }
                            com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r1 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch:{ all -> 0x0023 }
                            com.bytedance.sdk.openadsdk.core.model.feP r2 = r1.HO     // Catch:{ all -> 0x0023 }
                            if (r2 == 0) goto L_0x0026
                            com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r2 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch:{ all -> 0x0023 }
                            com.bytedance.sdk.openadsdk.core.model.feP r2 = r2.HO     // Catch:{ all -> 0x0023 }
                            int r2 = r2.Lv()     // Catch:{ all -> 0x0023 }
                            r3 = 2
                            if (r2 != r3) goto L_0x0026
                            r2 = 1
                            if (r0 == r2) goto L_0x0026
                            goto L_0x0027
                        L_0x0023:
                            r0 = move-exception
                            goto L_0x00cc
                        L_0x0026:
                            r2 = 0
                        L_0x0027:
                            boolean unused = r1.aW = r2     // Catch:{ all -> 0x0023 }
                            com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r0 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch:{ all -> 0x0023 }
                            boolean r0 = r0.aW     // Catch:{ all -> 0x0023 }
                            if (r0 == 0) goto L_0x0067
                            com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r0 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch:{ all -> 0x0023 }
                            com.bytedance.sdk.openadsdk.component.vDE r10 = new com.bytedance.sdk.openadsdk.component.vDE     // Catch:{ all -> 0x0023 }
                            com.bytedance.sdk.openadsdk.core.model.feP r3 = r0.HO     // Catch:{ all -> 0x0023 }
                            com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r1 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch:{ all -> 0x0023 }
                            android.widget.FrameLayout r4 = r1.zN     // Catch:{ all -> 0x0023 }
                            com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r1 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch:{ all -> 0x0023 }
                            com.bytedance.sdk.openadsdk.component.Is r5 = r1.JB     // Catch:{ all -> 0x0023 }
                            com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r1 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch:{ all -> 0x0023 }
                            int r6 = r1.hi     // Catch:{ all -> 0x0023 }
                            com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r1 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch:{ all -> 0x0023 }
                            boolean r7 = r1.Dv     // Catch:{ all -> 0x0023 }
                            com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r1 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch:{ all -> 0x0023 }
                            com.bytedance.sdk.openadsdk.component.Da.Is r8 = r1.nO     // Catch:{ all -> 0x0023 }
                            com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r1 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch:{ all -> 0x0023 }
                            com.bytedance.sdk.openadsdk.component.rJU.vDE r9 = r1.PLq     // Catch:{ all -> 0x0023 }
                            r1 = r10
                            r2 = r0
                            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)     // Catch:{ all -> 0x0023 }
                            com.bytedance.sdk.openadsdk.component.Eq unused = r0.vW = r10     // Catch:{ all -> 0x0023 }
                            goto L_0x00aa
                        L_0x0067:
                            com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r0 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch:{ all -> 0x0023 }
                            com.bytedance.sdk.openadsdk.component.Eq r9 = new com.bytedance.sdk.openadsdk.component.Eq     // Catch:{ all -> 0x0023 }
                            com.bytedance.sdk.openadsdk.core.model.feP r3 = r0.HO     // Catch:{ all -> 0x0023 }
                            com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r1 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch:{ all -> 0x0023 }
                            android.widget.FrameLayout r4 = r1.zN     // Catch:{ all -> 0x0023 }
                            com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r1 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch:{ all -> 0x0023 }
                            com.bytedance.sdk.openadsdk.component.Is r5 = r1.JB     // Catch:{ all -> 0x0023 }
                            com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r1 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch:{ all -> 0x0023 }
                            int r6 = r1.hi     // Catch:{ all -> 0x0023 }
                            com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r1 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch:{ all -> 0x0023 }
                            boolean r7 = r1.Dv     // Catch:{ all -> 0x0023 }
                            com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r1 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch:{ all -> 0x0023 }
                            com.bytedance.sdk.openadsdk.component.Da.Is r8 = r1.nO     // Catch:{ all -> 0x0023 }
                            r1 = r9
                            r2 = r0
                            r1.<init>(r2, r3, r4, r5, r6, r7, r8)     // Catch:{ all -> 0x0023 }
                            com.bytedance.sdk.openadsdk.component.Eq unused = r0.vW = r9     // Catch:{ all -> 0x0023 }
                            com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r0 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch:{ all -> 0x0023 }
                            com.bytedance.sdk.openadsdk.component.Eq r0 = r0.vW     // Catch:{ all -> 0x0023 }
                            com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r1 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch:{ all -> 0x0023 }
                            float r1 = r1.ID     // Catch:{ all -> 0x0023 }
                            com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r2 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch:{ all -> 0x0023 }
                            float r2 = r2.uQ     // Catch:{ all -> 0x0023 }
                            r0.Is((float) r1, (float) r2)     // Catch:{ all -> 0x0023 }
                        L_0x00aa:
                            com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r0 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch:{ all -> 0x0023 }
                            com.bytedance.sdk.openadsdk.component.Eq r0 = r0.vW     // Catch:{ all -> 0x0023 }
                            com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r1 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch:{ all -> 0x0023 }
                            android.widget.FrameLayout r1 = r1.zN     // Catch:{ all -> 0x0023 }
                            r0.Is((android.view.ViewGroup) r1)     // Catch:{ all -> 0x0023 }
                            com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r0 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch:{ all -> 0x0023 }
                            com.bytedance.sdk.openadsdk.component.Eq r0 = r0.vW     // Catch:{ all -> 0x0023 }
                            r0.Is()     // Catch:{ all -> 0x0023 }
                            com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r0 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this     // Catch:{ all -> 0x0023 }
                            com.bytedance.sdk.openadsdk.component.Eq r0 = r0.vW     // Catch:{ all -> 0x0023 }
                            r0.vDE()     // Catch:{ all -> 0x0023 }
                            return
                        L_0x00cc:
                            com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity r1 = com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.this
                            r1.finish()
                            java.lang.String r1 = "TTAppOpenAdActivity"
                            java.lang.String r0 = r0.getMessage()
                            com.bytedance.sdk.component.utils.ySz.Eq((java.lang.String) r1, (java.lang.String) r0)
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.activity.TTAppOpenAdActivity.AnonymousClass2.run():void");
                    }
                });
                try {
                    final View decorView = getWindow().getDecorView();
                    if (Build.VERSION.SDK_INT >= 35) {
                        decorView.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() {
                            public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                                List<Rect> boundingRects;
                                try {
                                    DisplayCutout displayCutout = windowInsets.getDisplayCutout();
                                    if (!(displayCutout == null || (boundingRects = displayCutout.getBoundingRects()) == null || boundingRects.isEmpty())) {
                                        decorView.setPadding(displayCutout.getSafeInsetLeft(), displayCutout.getSafeInsetTop(), displayCutout.getSafeInsetRight(), displayCutout.getSafeInsetBottom());
                                    }
                                } catch (Throwable unused) {
                                }
                                return windowInsets;
                            }
                        });
                    }
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
                com.bytedance.sdk.openadsdk.sWS.Eq.vDE();
                finish();
            }
        }
    }

    public void onDestroy() {
        super.onDestroy();
        if (this.HO != null) {
            com.bytedance.sdk.openadsdk.rJU.vDE.Is().Is("videoForceBreak", this.HO);
        }
        this.vDE.removeCallbacksAndMessages((Object) null);
        com.bytedance.sdk.openadsdk.component.rJU.vDE vde = this.PLq;
        if (vde != null) {
            vde.eV();
        }
        eV.Is(this.HO);
        com.bytedance.sdk.openadsdk.Xfp.Is.Eq.vDE(this.HO);
        if (this.Dv) {
            com.bytedance.sdk.openadsdk.component.EM.Is.Is(this.HO, this.nO.Eq(), this.nO.vDE(), true);
        } else {
            com.bytedance.sdk.openadsdk.component.EM.Is.Is(this.HO, -1, this.nO.vDE(), false);
        }
        if (this.sWS.rJU() && this.Bm.get()) {
            com.bytedance.sdk.openadsdk.EM.Eq.Is(String.valueOf(this.sWS.EM()), this.HO, "open_ad", this.YWK);
            this.sWS = Zgl.Eq();
        }
        com.bytedance.sdk.openadsdk.component.Eq eq = this.vW;
        if (eq != null) {
            eq.Eq();
        }
        if (com.bytedance.sdk.openadsdk.multipro.vDE.Eq()) {
            Is("recycleRes");
        }
        bTR();
        VH = null;
        this.Xfp = null;
        sWS sws = this.eAq;
        if (sws != null) {
            sws.setCallback((sWS.Is) null);
        }
        if (vZ.eC().Xfp(String.valueOf(this.ySz)) == 1 && !feP.bTR(this.HO) && !this.HO.ij()) {
            rJU.Is(uQ.Is()).Is(this.by);
        }
    }

    public void onPause() {
        super.onPause();
        this.eV = false;
        Eq();
    }

    public void onResume() {
        com.bytedance.sdk.openadsdk.component.Eq eq;
        super.onResume();
        this.eV = true;
        if (!this.Is.getAndSet(true)) {
            return;
        }
        if (this.DaZ.get()) {
            ySz();
            if (!(!this.Dv || (eq = this.vW) == null || eq.bTR() == null)) {
                HO();
                this.vW.bTR().Is(3);
            }
            finish();
            return;
        }
        vDE();
    }

    public void onSaveInstanceState(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        try {
            int Is2 = this.HO != null ? DaZ.Is().Is(this.HO) : -1;
            this.bTR = Is2;
            bundle.putInt("meta_index", Is2);
            bundle.putString(TTAdConstant.MULTI_PROCESS_META_MD5, this.feP);
            bundle.putInt(FirebaseAnalytics.Param.AD_SOURCE, this.SSI);
            bundle.putLong("start_show_time", this.rJU);
        } catch (Throwable th) {
            ySz.Eq("TTAppOpenAdActivity", th.getMessage());
        }
        VH = this.Xfp;
        super.onSaveInstanceState(bundle);
    }

    public void onStart() {
        super.onStart();
        if (this.bTR >= 0) {
            DaZ.Is().Eq(this.bTR);
            this.bTR = -1;
        }
        EM.Is((Activity) this, this.HO);
    }

    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z) {
            if (!this.aW) {
                this.sWS.eV();
            }
            feP fep = this.HO;
            if (fep != null && fep.nQz() && !this.HO.feP()) {
                this.HO.rJU(true);
                feP fep2 = this.HO;
                com.bytedance.sdk.openadsdk.EM.Eq.Is(fep2, "open_ad", fep2.VeN());
            }
        } else if (this.Bm.get()) {
            if (this.sWS.rJU()) {
                com.bytedance.sdk.openadsdk.EM.Eq.Is(String.valueOf(this.sWS.EM()), this.HO, "open_ad", this.YWK);
            }
            this.sWS = Zgl.Eq();
        }
        eV.Is(this.HO, z ? 4 : 8);
        com.bytedance.sdk.openadsdk.Xfp.Is.Eq.Is(this.HO, z);
    }

    private void Bm() {
        this.vZ.show(TTAdDislikeToast.getDislikeTip());
    }

    private void Da() {
        this.hi = this.HO.rXH();
        VH();
    }

    /* access modifiers changed from: private */
    public void Dv() {
        if (com.bytedance.sdk.openadsdk.multipro.vDE.Eq()) {
            Is(sv.f);
        } else {
            vDE vde = this.Xfp;
            if (vde != null) {
                vde.onAdClicked();
            }
        }
        if (vZ.eC().iEF(String.valueOf(this.ySz))) {
            this.DaZ.set(true);
        }
    }

    /* access modifiers changed from: private */
    public void HO() {
        feP fep;
        try {
            if (this.PLq != null && (fep = this.HO) != null && fep.CJq() != null) {
                int vDE2 = this.HO.CJq().vDE();
                if (vDE2 == 1 || vDE2 == 2) {
                    this.PLq.Is(vDE2, this.HO.CJq().Is(), false);
                    com.bytedance.sdk.openadsdk.component.Eq eq = this.vW;
                    if (eq != null && eq.bTR() != null) {
                        this.vW.bTR().vDE().Is(this.nO.Is());
                        this.vW.bTR().vDE().Is(1.0f);
                    }
                }
            }
        } catch (Throwable th) {
            ySz.Eq("TTAppOpenAdActivity", th.getMessage());
        }
    }

    /* access modifiers changed from: private */
    public void ID() {
        if (com.bytedance.sdk.openadsdk.multipro.vDE.Eq()) {
            Is("onAdShow");
            return;
        }
        vDE vde = this.Xfp;
        if (vde != null) {
            vde.Is();
        }
    }

    private void PLq() {
        if (this.eAq == null) {
            sWS sws = new sWS((Context) this, this.HO);
            this.eAq = sws;
            sws.setDislikeSource("video_player");
            this.eAq.setCallback(new sWS.Is() {
                public void Is(View view) {
                    TTAppOpenAdActivity.this.Eq.set(true);
                    TTAppOpenAdActivity.this.Eq();
                    com.bytedance.sdk.openadsdk.Xfp.Is.Eq.Is(TTAppOpenAdActivity.this.HO, 8);
                }

                public void vDE(View view) {
                    TTAppOpenAdActivity.this.Eq.set(false);
                    TTAppOpenAdActivity.this.vDE();
                    com.bytedance.sdk.openadsdk.Xfp.Is.Eq.Is(TTAppOpenAdActivity.this.HO, 4);
                }

                public void Is(FilterWord filterWord) {
                    if (!TTAppOpenAdActivity.this.EM.get() && filterWord != null && !filterWord.hasSecondOptions()) {
                        TTAppOpenAdActivity.this.EM.set(true);
                        TTAppOpenAdActivity.this.sWS();
                    }
                }
            });
        }
        FrameLayout frameLayout = (FrameLayout) findViewById(16908290);
        frameLayout.addView(this.eAq);
        if (this.vZ == null) {
            TTAdDislikeToast tTAdDislikeToast = new TTAdDislikeToast(this);
            this.vZ = tTAdDislikeToast;
            frameLayout.addView(tTAdDislikeToast);
        }
    }

    private void VH() {
        int i;
        int i2;
        new StringBuilder("changeScreenOrientation: mOrientation=").append(this.hi);
        nO();
        Pair<Integer, Integer> nO2 = Ayh.nO(getApplicationContext());
        if (this.hi == 2) {
            i = Math.max(((Integer) nO2.first).intValue(), ((Integer) nO2.second).intValue());
            i2 = Math.min(((Integer) nO2.first).intValue(), ((Integer) nO2.second).intValue());
        } else {
            i = Math.min(((Integer) nO2.first).intValue(), ((Integer) nO2.second).intValue());
            i2 = Math.max(((Integer) nO2.first).intValue(), ((Integer) nO2.second).intValue());
        }
        this.uQ = (float) i2;
        this.ID = (float) i;
        float Is2 = Ayh.Is();
        if (Ayh.Eq((Activity) this)) {
            int i3 = this.hi;
            if (i3 == 1) {
                this.uQ -= Is2;
            } else if (i3 == 2) {
                this.ID -= Is2;
            }
        }
        com.bytedance.sdk.openadsdk.component.Eq eq = this.vW;
        if (eq != null) {
            eq.Is(this.ID, this.uQ);
        }
    }

    /* access modifiers changed from: private */
    public int YWK() {
        if (this.HO.jEv()) {
            return 5;
        }
        if (this.aW) {
            return this.vW.EM();
        }
        return -1;
    }

    /* access modifiers changed from: private */
    public void bTR() {
        ySz.Is("TTAppOpenAdActivity", "invoke callback onAdDismiss, ".concat(String.valueOf(this)));
        if (com.bytedance.sdk.openadsdk.multipro.vDE.Eq()) {
            Is("onAdTimeOver");
            return;
        }
        vDE vde = this.Xfp;
        if (vde != null) {
            vde.Eq();
        }
    }

    /* access modifiers changed from: private */
    public void eAq() {
        if (this.Dv && !this.HO.Xfp() && !this.Tf) {
            this.vDE.sendEmptyMessageDelayed(100, 5000);
        }
    }

    /* access modifiers changed from: private */
    public void feP() {
        com.bytedance.sdk.openadsdk.component.Eq eq;
        Xfp.Eq(this.ySz);
        ySz();
        if (!(!this.Dv || (eq = this.vW) == null || eq.bTR() == null)) {
            HO();
            this.vW.bTR().Is(4);
        }
        com.bytedance.sdk.openadsdk.component.EM.Is.Is(this.HO, (int) this.nO.Eq(), this.PLq.Is(), this.nO.vDE());
        feP fep = this.HO;
        if (!(fep == null || !fep.sZy() || this.HO.LCB() == null || this.HO.LCB().Is() == null)) {
            com.bytedance.sdk.openadsdk.core.PLq.EM Is2 = this.HO.LCB().Is();
            com.bytedance.sdk.openadsdk.component.Eq eq2 = this.vW;
            long vZ2 = (eq2 == null || eq2.bTR() == null) ? 0 : this.vW.bTR().vZ();
            Is2.rJU(vZ2);
            Is2.eV(vZ2);
        }
        finish();
    }

    private void nO() {
        if (this.hi != 2) {
            setRequestedOrientation(1);
        } else if (eV()) {
            setRequestedOrientation(8);
        } else {
            setRequestedOrientation(0);
        }
        if (this.hi == 2 || !Ayh.Eq((Activity) this)) {
            getWindow().addFlags(1024);
        }
    }

    /* access modifiers changed from: private */
    public void rJU() {
        int i;
        Log.d("TTAppOpenAdActivity", "startCountDownTimer() called");
        feP fep = this.HO;
        if (fep == null || fep.Is() < 0) {
            i = uQ.EM().feP(String.valueOf(this.ySz));
        } else {
            i = this.HO.Is();
        }
        this.PLq.Is(this.nO.vDE());
        this.PLq.vDE(i);
    }

    /* access modifiers changed from: private */
    public void sWS() {
        this.vZ.show(TTAdDislikeToast.getDislikeSendTip());
    }

    /* access modifiers changed from: private */
    public void uQ() {
        if (!this.Bm.get()) {
            try {
                getWindow().getDecorView().post(this.jT);
            } catch (Throwable unused) {
                finish();
            }
        }
    }

    /* access modifiers changed from: private */
    public void vZ() {
        if (this.Dv && !this.HO.Xfp()) {
            this.vDE.removeMessages(100);
        }
    }

    /* access modifiers changed from: private */
    public void ySz() {
        if (com.bytedance.sdk.openadsdk.multipro.vDE.Eq()) {
            Is("onAdSkip");
            return;
        }
        vDE vde = this.Xfp;
        if (vde != null) {
            vde.vDE();
        }
    }

    public IListenerManager EM() {
        if (this.iEF == null) {
            this.iEF = IListenerManager.Stub.asInterface(com.bytedance.sdk.openadsdk.multipro.aidl.Is.Is().Is(7));
        }
        return this.iEF;
    }

    public void Eq() {
        if (this.Dv) {
            com.bytedance.sdk.openadsdk.component.Eq eq = this.vW;
            if (!(eq == null || eq.bTR() == null || !this.vW.bTR().eV())) {
                this.vW.bTR().Da();
            }
            vZ();
        }
        com.bytedance.sdk.openadsdk.component.rJU.vDE vde = this.PLq;
        if (vde != null) {
            vde.EM();
        }
    }

    public boolean eV() {
        try {
            if (getIntent().getIntExtra("orientation_angle", 0) == 3) {
                return true;
            }
            return false;
        } catch (Exception e) {
            ySz.Eq("TTAppOpenAdActivity", e.getMessage());
            return false;
        }
    }

    public void vDE() {
        if (!this.Eq.get()) {
            if (this.Dv) {
                com.bytedance.sdk.openadsdk.component.Eq eq = this.vW;
                if (!(eq == null || eq.bTR() == null || !this.vW.bTR().rJU())) {
                    this.vW.bTR().PLq();
                }
                eAq();
            }
            com.bytedance.sdk.openadsdk.component.rJU.vDE vde = this.PLq;
            if (vde != null) {
                vde.Eq();
            }
        }
    }

    public void Is() {
        if (!isFinishing()) {
            if (this.EM.get()) {
                Bm();
                return;
            }
            if (this.eAq == null) {
                try {
                    PLq();
                } catch (Throwable th) {
                    ApmHelper.reportCustomError("initDislike error", "TTAppOpenAdActivity", th);
                }
            }
            sWS sws = this.eAq;
            if (sws != null) {
                sws.Is();
            }
        }
    }

    private boolean vDE(Bundle bundle) {
        if (com.bytedance.sdk.openadsdk.multipro.vDE.Eq()) {
            Intent intent = getIntent();
            if (intent != null) {
                String stringExtra = intent.getStringExtra(TTAdConstant.MULTI_PROCESS_MATERIALMETA);
                if (stringExtra != null) {
                    try {
                        this.HO = com.bytedance.sdk.openadsdk.core.vDE.Is(new JSONObject(stringExtra));
                    } catch (Exception e) {
                        ySz.Eq("TTAppOpenAdActivity", "open_ad", "initData MultiGlobalInfo throws ", e);
                    }
                }
                this.feP = intent.getStringExtra(TTAdConstant.MULTI_PROCESS_META_MD5);
            }
        } else {
            this.HO = DaZ.Is().Is(DaZ.Is(getIntent()));
            this.Xfp = DaZ.Is().EM();
            DaZ.Is().eV();
        }
        Is(getIntent());
        Is(bundle);
        feP fep = this.HO;
        if (fep == null) {
            finish();
            return false;
        }
        this.by = fep.yy();
        this.HO.Is(this.rJU);
        this.ySz = this.HO.aqf();
        com.bytedance.sdk.openadsdk.utils.vDE.Is(this.HO);
        return true;
    }

    /* access modifiers changed from: private */
    public JSONObject Is(JSONObject jSONObject) {
        if (YWK() == 0) {
            return this.vW.Is(jSONObject);
        }
        return null;
    }

    private void Is(final String str) {
        jT.Eq(new com.bytedance.sdk.component.Da.Da("AppOpenAd_executeMultiProcessCallback") {
            public void run() {
                try {
                    TTAppOpenAdActivity.this.EM().executeAppOpenAdCallback(TTAppOpenAdActivity.this.feP, str);
                } catch (Throwable th) {
                    ySz.Eq("TTAppOpenAdActivity", "open_ad", "executeAppOpenAdCallback execute throw Exception : ", th);
                }
            }
        }, 5);
    }

    public void Is(Intent intent) {
        if (intent != null) {
            this.SSI = intent.getIntExtra(FirebaseAnalytics.Param.AD_SOURCE, 0);
            this.rJU = intent.getLongExtra("start_show_time", 0);
        }
    }

    public void Is(Bundle bundle) {
        if (bundle != null) {
            if (this.Xfp == null) {
                this.Xfp = VH;
                VH = null;
            }
            try {
                int i = bundle.getInt("meta_index", -1);
                this.feP = bundle.getString(TTAdConstant.MULTI_PROCESS_META_MD5);
                this.SSI = bundle.getInt(FirebaseAnalytics.Param.AD_SOURCE, 0);
                this.rJU = bundle.getLong("start_show_time", 0);
                this.HO = DaZ.Is().Is(i);
            } catch (Throwable th) {
                ySz.Eq("TTAppOpenAdActivity", th.getMessage());
            }
        }
    }

    public void Is(Message message) {
        com.bytedance.sdk.openadsdk.component.Eq eq;
        if (message.what == 100) {
            if (!(!this.Dv || (eq = this.vW) == null || eq.bTR() == null)) {
                HO();
                this.vW.bTR().Is(1);
            }
            ySz();
            finish();
        }
    }

    public void Is(int i) {
        if (i == 2 || i == 3 || i == 4) {
            HO();
        }
    }
}
