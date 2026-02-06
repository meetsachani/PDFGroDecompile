package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.AsyncTask;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.Nullable;
import com.bykv.vk.openvk.preload.falconx.loader.ILoader;
import com.bytedance.sdk.component.VH.rJU;
import com.bytedance.sdk.component.utils.SSI;
import com.bytedance.sdk.component.utils.iEF;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.Dv.Is.Is.bTR;
import com.bytedance.sdk.openadsdk.EM.Eq;
import com.bytedance.sdk.openadsdk.EM.PLq;
import com.bytedance.sdk.openadsdk.ID.vDE;
import com.bytedance.sdk.openadsdk.common.Bm;
import com.bytedance.sdk.openadsdk.core.DaZ;
import com.bytedance.sdk.openadsdk.core.JB;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.core.vW;
import com.bytedance.sdk.openadsdk.core.widget.Is.rJU;
import com.bytedance.sdk.openadsdk.nO.EM;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import com.bytedance.sdk.openadsdk.utils.YWK;
import com.bytedance.sdk.openadsdk.utils.jT;
import com.bytedance.sdk.openadsdk.utils.sp;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.o0O0OOO.C3788BsUTWEAMAI;
import oOOO0O0O.o0O0OOO.C3789DxDJysLV5r;
import oOOO0O0O.o0O0OOO.C3793cWbN6pumKk;
import org.json.JSONArray;
import org.json.JSONObject;

public abstract class TTVideoLandingPageActivity extends TTBaseLandingPageActivity implements EM {
    protected PLq Ayh;
    protected long Bm;
    protected TextView DaZ;
    /* access modifiers changed from: private */
    public final AtomicInteger Dr = new AtomicInteger(0);
    protected int Dv = 0;
    protected TextView EM;
    protected ImageView Eq;
    protected TextView HO;
    protected int ID = 0;
    protected rJU Is;
    protected boolean JB = false;
    protected JSONArray Ki = null;
    int OD = -1;
    protected FrameLayout PLq;
    /* access modifiers changed from: private */
    public int SFV;
    protected Bm SSI;
    protected boolean Tf = true;
    private final SSI.Is UJ = new SSI.Is() {
        public void Is(Context context, Intent intent, boolean z, final int i) {
            jT.Is((Runnable) new Runnable() {
                public void run() {
                    AnonymousClass2.this.Is(i);
                }
            });
        }

        /* access modifiers changed from: private */
        public void Is(int i) {
            rJU rju;
            String str;
            TTVideoLandingPageActivity tTVideoLandingPageActivity = TTVideoLandingPageActivity.this;
            if (!(tTVideoLandingPageActivity.Zgl != 0 || i == 0 || (rju = tTVideoLandingPageActivity.Is) == null || (str = tTVideoLandingPageActivity.jT) == null)) {
                rju.a_(str);
            }
            com.bytedance.sdk.openadsdk.core.eAq.vDE.rJU rju2 = TTVideoLandingPageActivity.this.vZ;
            if (!(rju2 == null || rju2.getNativeVideoController() == null)) {
                TTVideoLandingPageActivity tTVideoLandingPageActivity2 = TTVideoLandingPageActivity.this;
                if (!tTVideoLandingPageActivity2.by && tTVideoLandingPageActivity2.Zgl != i) {
                    tTVideoLandingPageActivity2.vZ.getNativeVideoController().Eq(i);
                }
            }
            TTVideoLandingPageActivity.this.Zgl = i;
        }
    };
    protected com.bytedance.sdk.openadsdk.core.vDE.Is UYW = null;
    protected vW VH;
    protected AtomicBoolean Vf = new AtomicBoolean(true);
    protected TextView Xfp;
    protected int YWK = 0;
    private int Zc;
    protected int Zgl;
    protected boolean aW = false;
    protected String bTR;
    protected boolean by = false;
    protected int eAq = -1;
    protected Context eV;
    protected RelativeLayout feP;
    protected Button hi;
    protected com.bytedance.sdk.openadsdk.core.widget.Is iEF;
    protected String jT = null;
    protected int nO;
    protected String oGK;
    protected rJU.Is qE;
    /* access modifiers changed from: private */
    public final AtomicInteger qeX = new AtomicInteger(0);
    protected String rJU;
    private final C3789DxDJysLV5r sIi = new C3789DxDJysLV5r() {
        public void Is(boolean z) {
            TTVideoLandingPageActivity tTVideoLandingPageActivity = TTVideoLandingPageActivity.this;
            tTVideoLandingPageActivity.aW = z;
            if (tTVideoLandingPageActivity.isFinishing()) {
                return;
            }
            if (z) {
                Ayh.Is((View) TTVideoLandingPageActivity.this.Is, 8);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) TTVideoLandingPageActivity.this.PLq.getLayoutParams();
                TTVideoLandingPageActivity tTVideoLandingPageActivity2 = TTVideoLandingPageActivity.this;
                tTVideoLandingPageActivity2.uQ = marginLayoutParams.leftMargin;
                tTVideoLandingPageActivity2.YWK = marginLayoutParams.topMargin;
                tTVideoLandingPageActivity2.ID = marginLayoutParams.width;
                tTVideoLandingPageActivity2.Dv = marginLayoutParams.height;
                marginLayoutParams.width = -1;
                marginLayoutParams.height = -1;
                marginLayoutParams.topMargin = 0;
                marginLayoutParams.leftMargin = 0;
                tTVideoLandingPageActivity2.PLq.setLayoutParams(marginLayoutParams);
                return;
            }
            Ayh.Is((View) TTVideoLandingPageActivity.this.Is, 0);
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) TTVideoLandingPageActivity.this.PLq.getLayoutParams();
            TTVideoLandingPageActivity tTVideoLandingPageActivity3 = TTVideoLandingPageActivity.this;
            marginLayoutParams2.width = tTVideoLandingPageActivity3.ID;
            marginLayoutParams2.height = tTVideoLandingPageActivity3.Dv;
            marginLayoutParams2.leftMargin = tTVideoLandingPageActivity3.uQ;
            marginLayoutParams2.topMargin = tTVideoLandingPageActivity3.YWK;
            tTVideoLandingPageActivity3.PLq.setLayoutParams(marginLayoutParams2);
        }
    };
    /* access modifiers changed from: private */
    public ILoader sO;
    protected feP sWS;
    protected com.bytedance.sdk.openadsdk.multipro.vDE.Is sp;
    protected int uQ = 0;
    protected ImageView vDE;
    /* access modifiers changed from: private */
    public final AtomicInteger vNj = new AtomicInteger(0);
    protected String vW;
    protected com.bytedance.sdk.openadsdk.core.eAq.vDE.rJU vZ;
    protected String ySz = "ダウンロード";
    protected com.bytedance.sdk.openadsdk.Dv.Is.Is.rJU zN;

    public static class Is extends AsyncTask<Void, Void, Drawable> {
        private final Bitmap Is;
        private final WeakReference<C3793cWbN6pumKk> vDE;

        /* renamed from: Is */
        public Drawable doInBackground(Void... voidArr) {
            try {
                Bitmap Is2 = com.bytedance.sdk.component.adexpress.EM.Is.Is(uQ.Is(), this.Is, 25);
                if (Is2 == null) {
                    return null;
                }
                return new BitmapDrawable(uQ.Is().getResources(), Is2);
            } catch (Throwable th) {
                ySz.Eq("TTVideoLandingPage", th.getMessage());
                return null;
            }
        }

        private Is(Bitmap bitmap, C3793cWbN6pumKk cwbn6pumkk) {
            this.Is = bitmap;
            this.vDE = new WeakReference<>(cwbn6pumkk);
        }

        /* renamed from: Is */
        public void onPostExecute(Drawable drawable) {
            WeakReference<C3793cWbN6pumKk> weakReference;
            if (drawable != null && (weakReference = this.vDE) != null && weakReference.get() != null) {
                this.vDE.get().Is(drawable);
            }
        }
    }

    private void Bm() {
        com.bytedance.sdk.openadsdk.core.eAq.vDE.rJU rju = this.vZ;
        if (rju != null && rju.getNativeVideoController() != null && !YWK()) {
            this.vZ.Bm();
        }
    }

    private void ID() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("isBackIntercept", true);
            this.VH.Is("temai_back_event", jSONObject);
        } catch (Exception unused) {
        }
    }

    private boolean YWK() {
        com.bytedance.sdk.openadsdk.core.eAq.vDE.rJU rju = this.vZ;
        if (rju == null || rju.getNativeVideoController() == null) {
            return true;
        }
        return this.vZ.getNativeVideoController().vZ();
    }

    private void eAq() {
        feP fep = this.sWS;
        if (fep != null && fep.tm() == 4) {
            this.SSI.setVisibility(0);
            Button button = (Button) findViewById(YWK.yy);
            this.hi = button;
            if (button != null) {
                Is(vDE());
                this.hi.setOnClickListener(this.UYW);
                this.hi.setOnTouchListener(this.UYW);
            }
        }
    }

    private void sWS() {
        if (this.vZ != null && !YWK()) {
            this.vZ.Bm();
        }
    }

    /* access modifiers changed from: private */
    public boolean uQ() {
        return !TextUtils.isEmpty(this.jT) && this.jT.contains("__luban_sdk");
    }

    private void vZ() {
        vW vWVar = new vW(this);
        this.VH = vWVar;
        vWVar.vDE(this.Is).Eq(this.rJU).EM(this.bTR).vDE(this.nO).Is(this.sWS).Is(this.sWS.CM()).Is(this.Is).vDE("landingpage_split_screen").eV(this.sWS.pUl());
    }

    public void Da() {
        feP fep = this.sWS;
        if (fep != null && fep.tm() == 4) {
            Ayh.Is((View) this.feP, 0);
            String qw = !TextUtils.isEmpty(this.sWS.qw()) ? this.sWS.qw() : !TextUtils.isEmpty(this.sWS.Io()) ? this.sWS.Io() : !TextUtils.isEmpty(this.sWS.ob()) ? this.sWS.ob() : "";
            if (this.sWS.Kc() != null && this.sWS.Kc().Is() != null) {
                Ayh.Is((View) this.iEF, 0);
                Ayh.Is((View) this.HO, 4);
                vDE.Is().Is(this.sWS.Kc(), (ImageView) this.iEF, this.sWS);
            } else if (!TextUtils.isEmpty(qw)) {
                Ayh.Is((View) this.iEF, 4);
                Ayh.Is((View) this.HO, 0);
                this.HO.setText(qw.substring(0, 1));
            }
            if (!TextUtils.isEmpty(this.sWS.tXw())) {
                this.DaZ.setText(this.sWS.tXw());
            }
            if (!TextUtils.isEmpty(qw)) {
                this.Xfp.setText(qw);
            }
            Ayh.Is((View) this.Xfp, 0);
            Ayh.Is((View) this.DaZ, 0);
        }
    }

    public abstract View Is();

    public void PLq() {
        try {
            SSI.Is(this.UJ);
        } catch (Exception unused) {
        }
    }

    public void VH() {
        if (this.sWS != null) {
            this.zN = bTR.Is(this, this.vW);
            com.bytedance.sdk.openadsdk.core.vDE.Is is = new com.bytedance.sdk.openadsdk.core.vDE.Is(this, this.sWS, this.vW, this.nO);
            this.UYW = is;
            is.Is(false);
            this.UYW.Eq(true);
            this.DaZ.setOnClickListener(this.UYW);
            this.DaZ.setOnTouchListener(this.UYW);
            this.UYW.Is(this.zN);
        }
    }

    public int bTR() {
        com.bytedance.sdk.openadsdk.core.eAq.vDE.rJU rju = this.vZ;
        if (rju == null || rju.getNativeVideoController() == null) {
            return 0;
        }
        return this.vZ.getNativeVideoController().nO();
    }

    public abstract boolean eV();

    public void nO() {
        SSI.Is(this.UJ, this.eV);
    }

    public void onBackPressed() {
        com.bytedance.sdk.openadsdk.core.eAq.vDE.rJU rju;
        if (this.aW && (rju = this.vZ) != null && rju.getNativeVideoController() != null) {
            this.vZ.getNativeVideoController().eV((C3793cWbN6pumKk) null, (View) null);
            this.aW = false;
        } else if (!uQ() || this.Vf.getAndSet(true)) {
            super.onBackPressed();
        } else {
            ID();
            Is(0);
        }
    }

    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        eAq();
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(7:4|5|6|7|8|9|(8:11|12|13|(1:17)|18|(5:20|(2:22|23)|24|(1:27)|28)(2:29|(1:31)(1:32))|33|(2:35|36)(14:37|(3:39|(1:41)(1:42)|43)|(4:45|46|47|(1:50))|(2:52|(1:54))|55|(1:57)|58|(1:60)|61|(1:63)|64|(3:66|(1:68)|69)|70|71))) */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x001e */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0062  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x00b6  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x0108  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x010c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onCreate(@androidx.annotation.Nullable android.os.Bundle r17) {
        /*
            r16 = this;
            r7 = r16
            r0 = r17
            super.onCreate(r17)
            boolean r1 = com.bytedance.sdk.openadsdk.core.Bm.eV()
            if (r1 != 0) goto L_0x0011
            r16.finish()
            return
        L_0x0011:
            long r8 = android.os.SystemClock.elapsedRealtime()
            android.view.Window r1 = r16.getWindow()     // Catch:{ all -> 0x001e }
            r2 = 16777216(0x1000000, float:2.3509887E-38)
            r1.addFlags(r2)     // Catch:{ all -> 0x001e }
        L_0x001e:
            com.bytedance.sdk.openadsdk.core.uQ.vDE(r16)     // Catch:{ all -> 0x0021 }
        L_0x0021:
            android.content.Context r1 = r16.getApplicationContext()
            int r1 = com.bytedance.sdk.component.utils.ID.Eq(r1)
            r7.Zgl = r1
            android.view.View r1 = r16.Is()     // Catch:{ all -> 0x0247 }
            r7.setContentView(r1)     // Catch:{ all -> 0x0247 }
            r7.eV = r7
            android.content.Intent r1 = r16.getIntent()
            java.lang.String r2 = "video_is_auto_play"
            r3 = 1
            boolean r2 = r1.getBooleanExtra(r2, r3)
            r7.JB = r2
            r4 = 0
            java.lang.String r2 = "video_play_position"
            if (r0 == 0) goto L_0x0055
            long r10 = r0.getLong(r2)
            int r6 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r6 <= 0) goto L_0x0055
            long r10 = r0.getLong(r2, r4)
            r7.Bm = r10
        L_0x0055:
            java.lang.String r6 = "multi_process_data"
            java.lang.String r6 = r1.getStringExtra(r6)
            boolean r10 = com.bytedance.sdk.openadsdk.multipro.vDE.Eq()
            r11 = -1
            if (r10 == 0) goto L_0x00b6
            java.lang.String r10 = "multi_process_materialmeta"
            java.lang.String r10 = r1.getStringExtra(r10)
            if (r10 == 0) goto L_0x0075
            org.json.JSONObject r12 = new org.json.JSONObject     // Catch:{ Exception -> 0x0075 }
            r12.<init>(r10)     // Catch:{ Exception -> 0x0075 }
            com.bytedance.sdk.openadsdk.core.model.feP r10 = com.bytedance.sdk.openadsdk.core.vDE.Is((org.json.JSONObject) r12)     // Catch:{ Exception -> 0x0075 }
            r7.sWS = r10     // Catch:{ Exception -> 0x0075 }
        L_0x0075:
            com.bytedance.sdk.openadsdk.core.model.feP r10 = r7.sWS
            if (r10 == 0) goto L_0x007f
            int r10 = r10.sLi()
            r7.eAq = r10
        L_0x007f:
            java.lang.String r10 = "adid"
            java.lang.String r10 = r1.getStringExtra(r10)
            r7.rJU = r10
            java.lang.String r10 = "log_extra"
            java.lang.String r10 = r1.getStringExtra(r10)
            r7.bTR = r10
            java.lang.String r10 = "web_title"
            java.lang.String r10 = r1.getStringExtra(r10)
            java.lang.String r12 = "gecko_id"
            java.lang.String r12 = r1.getStringExtra(r12)
            r7.oGK = r12
            java.lang.String r12 = "event_tag"
            java.lang.String r12 = r1.getStringExtra(r12)
            r7.vW = r12
            java.lang.String r12 = "source"
            int r12 = r1.getIntExtra(r12, r11)
            r7.nO = r12
            java.lang.String r12 = "url"
            java.lang.String r1 = r1.getStringExtra(r12)
            r7.jT = r1
            goto L_0x0104
        L_0x00b6:
            com.bytedance.sdk.openadsdk.core.DaZ r10 = com.bytedance.sdk.openadsdk.core.DaZ.Is()
            int r1 = com.bytedance.sdk.openadsdk.core.DaZ.Is((android.content.Intent) r1)
            com.bytedance.sdk.openadsdk.core.model.feP r1 = r10.Is((int) r1)
            r7.sWS = r1
            if (r1 == 0) goto L_0x0103
            int r1 = r1.sLi()
            r7.eAq = r1
            com.bytedance.sdk.openadsdk.core.model.feP r1 = r7.sWS
            java.lang.String r1 = r1.GVh()
            r7.rJU = r1
            com.bytedance.sdk.openadsdk.core.model.feP r1 = r7.sWS
            java.lang.String r1 = r1.TO()
            r7.bTR = r1
            com.bytedance.sdk.openadsdk.core.model.feP r1 = r7.sWS
            java.lang.String r10 = r1.qw()
            com.bytedance.sdk.openadsdk.core.model.feP r1 = r7.sWS
            java.lang.String r1 = r1.kGI()
            r7.oGK = r1
            com.bytedance.sdk.openadsdk.core.model.feP r1 = r7.sWS
            java.lang.String r1 = r1.bTR()
            r7.jT = r1
            com.bytedance.sdk.openadsdk.core.model.feP r1 = r7.sWS
            int r1 = r1.VH()
            r7.nO = r1
            com.bytedance.sdk.openadsdk.core.model.feP r1 = r7.sWS
            java.lang.String r1 = r1.Da()
            r7.vW = r1
            goto L_0x0104
        L_0x0103:
            r10 = 0
        L_0x0104:
            com.bytedance.sdk.openadsdk.core.model.feP r1 = r7.sWS
            if (r1 != 0) goto L_0x010c
            r16.finish()
            return
        L_0x010c:
            java.lang.String r1 = r7.oGK
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            r12 = 0
            if (r1 != 0) goto L_0x0134
            com.bytedance.sdk.openadsdk.bTR.vDE r1 = com.bytedance.sdk.openadsdk.bTR.vDE.Is()
            com.bykv.vk.openvk.preload.falconx.loader.ILoader r1 = r1.vDE()
            r7.sO = r1
            com.bytedance.sdk.openadsdk.bTR.vDE r1 = com.bytedance.sdk.openadsdk.bTR.vDE.Is()
            com.bykv.vk.openvk.preload.falconx.loader.ILoader r13 = r7.sO
            java.lang.String r14 = r7.oGK
            int r1 = r1.Is(r13, r14)
            r7.SFV = r1
            if (r1 <= 0) goto L_0x0131
            r1 = 2
            goto L_0x0132
        L_0x0131:
            r1 = r12
        L_0x0132:
            r7.Zc = r1
        L_0x0134:
            if (r6 == 0) goto L_0x0149
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch:{ Exception -> 0x0141 }
            r1.<init>(r6)     // Catch:{ Exception -> 0x0141 }
            com.bytedance.sdk.openadsdk.multipro.vDE.Is r1 = com.bytedance.sdk.openadsdk.multipro.vDE.Is.Is((org.json.JSONObject) r1)     // Catch:{ Exception -> 0x0141 }
            r7.sp = r1     // Catch:{ Exception -> 0x0141 }
        L_0x0141:
            com.bytedance.sdk.openadsdk.multipro.vDE.Is r1 = r7.sp
            if (r1 == 0) goto L_0x0149
            long r13 = r1.bTR
            r7.Bm = r13
        L_0x0149:
            if (r0 == 0) goto L_0x0165
            com.bytedance.sdk.openadsdk.core.DaZ r1 = com.bytedance.sdk.openadsdk.core.DaZ.Is()
            java.lang.String r6 = "meta_index"
            int r6 = r0.getInt(r6, r11)
            com.bytedance.sdk.openadsdk.core.model.feP r1 = r1.Is((int) r6)
            r7.sWS = r1
            long r0 = r0.getLong(r2)
            int r2 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r2 <= 0) goto L_0x0165
            r7.Bm = r0
        L_0x0165:
            r16.Eq()
            r16.VH()
            r16.vZ()
            r0 = 4
            r7.Is((int) r0)
            com.bytedance.sdk.component.VH.rJU r0 = r7.Is
            java.lang.String r11 = "landingpage_split_screen"
            if (r0 == 0) goto L_0x01b0
            android.content.Context r0 = r7.eV
            com.bytedance.sdk.openadsdk.core.widget.Is.Eq r0 = com.bytedance.sdk.openadsdk.core.widget.Is.Eq.Is((android.content.Context) r0)
            com.bytedance.sdk.openadsdk.core.widget.Is.Eq r0 = r0.Is((boolean) r3)
            com.bytedance.sdk.openadsdk.core.widget.Is.Eq r0 = r0.vDE((boolean) r12)
            com.bytedance.sdk.component.VH.rJU r1 = r7.Is
            android.webkit.WebView r1 = r1.getWebView()
            r0.Is((android.webkit.WebView) r1)
            com.bytedance.sdk.openadsdk.EM.PLq r0 = new com.bytedance.sdk.openadsdk.EM.PLq
            com.bytedance.sdk.openadsdk.core.model.feP r1 = r7.sWS
            com.bytedance.sdk.component.VH.rJU r2 = r7.Is
            android.webkit.WebView r2 = r2.getWebView()
            com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity$1 r4 = new com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity$1
            r4.<init>()
            int r5 = r7.Zc
            r0.<init>(r1, r2, r4, r5)
            com.bytedance.sdk.openadsdk.EM.PLq r0 = r0.vDE((boolean) r3)
            r7.Ayh = r0
            com.bytedance.sdk.openadsdk.core.widget.Is.rJU$Is r1 = r0.Is
            r7.qE = r1
            r0.Is((java.lang.String) r11)
        L_0x01b0:
            com.bytedance.sdk.component.VH.rJU r0 = r7.Is
            if (r0 == 0) goto L_0x01ec
            r0.setLandingPage(r3)
            com.bytedance.sdk.component.VH.rJU r0 = r7.Is
            r0.setTag(r11)
            com.bytedance.sdk.component.VH.rJU r0 = r7.Is
            com.bytedance.sdk.openadsdk.core.model.feP r1 = r7.sWS
            com.bytedance.sdk.component.VH.vDE.Is r1 = r1.rIP()
            r0.setMaterialMeta(r1)
            com.bytedance.sdk.component.VH.rJU r13 = r7.Is
            com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity$4 r14 = new com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity$4
            android.content.Context r2 = r7.eV
            com.bytedance.sdk.openadsdk.core.vW r3 = r7.VH
            java.lang.String r4 = r7.rJU
            com.bytedance.sdk.openadsdk.EM.PLq r5 = r7.Ayh
            r6 = 1
            r0 = r14
            r1 = r16
            r0.<init>(r2, r3, r4, r5, r6)
            r13.setWebViewClient(r14)
            com.bytedance.sdk.component.VH.rJU r0 = r7.Is
            android.webkit.WebView r1 = r0.getWebView()
            r2 = 7304(0x1c88, float:1.0235E-41)
            java.lang.String r1 = com.bytedance.sdk.openadsdk.utils.Dv.Is((android.webkit.WebView) r1, (int) r2)
            r0.setUserAgentString(r1)
        L_0x01ec:
            com.bytedance.sdk.component.VH.rJU r0 = r7.Is
            if (r0 == 0) goto L_0x01f3
            r0.setMixedContentMode(r12)
        L_0x01f3:
            com.bytedance.sdk.openadsdk.core.model.feP r0 = r7.sWS
            int r1 = r7.Zc
            com.bytedance.sdk.openadsdk.EM.Eq.Is((com.bytedance.sdk.openadsdk.core.model.feP) r0, (java.lang.String) r11, (int) r1)
            com.bytedance.sdk.component.VH.rJU r0 = r7.Is
            java.lang.String r1 = r7.jT
            com.bytedance.sdk.openadsdk.utils.feP.Is(r0, r1)
            com.bytedance.sdk.component.VH.rJU r0 = r7.Is
            com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity$5 r1 = new com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity$5
            com.bytedance.sdk.openadsdk.core.vW r2 = r7.VH
            com.bytedance.sdk.openadsdk.EM.PLq r3 = r7.Ayh
            r1.<init>(r2, r3)
            r0.setWebChromeClient(r1)
            com.bytedance.sdk.component.VH.rJU r0 = r7.Is
            com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity$6 r1 = new com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity$6
            r1.<init>()
            r0.setDownloadListener(r1)
            android.widget.TextView r0 = r7.EM
            if (r0 == 0) goto L_0x022c
            boolean r1 = android.text.TextUtils.isEmpty(r10)
            if (r1 == 0) goto L_0x0229
            java.lang.String r1 = "tt_web_title_default"
            java.lang.String r10 = com.bytedance.sdk.component.utils.iEF.Is((android.content.Context) r7, (java.lang.String) r1)
        L_0x0229:
            r0.setText(r10)
        L_0x022c:
            r16.nO()
            r16.EM()
            r16.eAq()
            long r0 = android.os.SystemClock.elapsedRealtime()
            long r10 = r0 - r8
            com.bytedance.sdk.openadsdk.core.model.feP r12 = r7.sWS
            com.bykv.vk.openvk.preload.falconx.loader.ILoader r14 = r7.sO
            java.lang.String r15 = r7.oGK
            java.lang.String r13 = "landingpage_split_screen"
            com.bytedance.sdk.openadsdk.EM.Eq.Is.Is(r10, r12, r13, r14, r15)
            return
        L_0x0247:
            r16.finish()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageActivity.onCreate(android.os.Bundle):void");
    }

    public void onDestroy() {
        super.onDestroy();
        PLq();
        try {
            if (getWindow() != null) {
                ((ViewGroup) getWindow().getDecorView()).removeAllViews();
            }
            this.sWS.nO(false);
        } catch (Throwable unused) {
        }
        com.bytedance.sdk.component.VH.rJU rju = this.Is;
        if (rju != null) {
            JB.Is(rju.getWebView());
        }
        this.Is = null;
        vW vWVar = this.VH;
        if (vWVar != null) {
            vWVar.eAq();
        }
        com.bytedance.sdk.openadsdk.core.eAq.vDE.rJU rju2 = this.vZ;
        if (!(rju2 == null || rju2.getNativeVideoController() == null)) {
            this.vZ.getNativeVideoController().eV();
        }
        this.vZ = null;
        this.sWS = null;
        PLq pLq = this.Ayh;
        if (pLq != null) {
            pLq.EM(true);
        }
        if (!TextUtils.isEmpty(this.oGK)) {
            Eq.Is.Is(this.qeX.get(), this.vNj.get(), this.sWS);
        }
        com.bytedance.sdk.openadsdk.bTR.vDE.Is().Is(this.sO);
    }

    public void onPause() {
        super.onPause();
        sWS();
        com.bytedance.sdk.openadsdk.core.eAq.vDE.rJU rju = this.vZ;
        if (rju != null && rju.getNativeVideoController() != null) {
            Is((C3788BsUTWEAMAI) this.vZ.getNativeVideoController());
        }
    }

    public void onResume() {
        super.onResume();
        if (!this.Tf) {
            Bm();
        }
        this.Tf = false;
        vW vWVar = this.VH;
        if (vWVar != null) {
            vWVar.PLq();
        }
        PLq pLq = this.Ayh;
        if (pLq != null) {
            pLq.bTR();
        }
    }

    public void onSaveInstanceState(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        int Is2 = this.sWS != null ? DaZ.Is().Is(this.sWS) : -1;
        this.OD = Is2;
        bundle.putInt("meta_index", Is2);
        bundle.putLong("video_play_position", this.Bm);
        bundle.putBoolean("is_complete", this.by);
        long j = this.Bm;
        com.bytedance.sdk.openadsdk.core.eAq.vDE.rJU rju = this.vZ;
        if (!(rju == null || rju.getNativeVideoController() == null)) {
            j = this.vZ.getNativeVideoController().rJU();
        }
        bundle.putLong("video_play_position", j);
        super.onSaveInstanceState(bundle);
    }

    public void onStart() {
        super.onStart();
        if (this.OD >= 0) {
            DaZ.Is().Eq(this.OD);
            this.OD = -1;
        }
        com.bytedance.sdk.openadsdk.utils.EM.Is((Activity) this, this.sWS);
    }

    public void onStop() {
        super.onStop();
        PLq pLq = this.Ayh;
        if (pLq != null) {
            pLq.Da();
        }
    }

    private void Is(final String str) {
        Button button;
        if (!TextUtils.isEmpty(str) && (button = this.hi) != null) {
            button.post(new Runnable() {
                public void run() {
                    TTVideoLandingPageActivity tTVideoLandingPageActivity = TTVideoLandingPageActivity.this;
                    if (tTVideoLandingPageActivity.hi != null && !tTVideoLandingPageActivity.isFinishing()) {
                        TTVideoLandingPageActivity.this.hi.setText(str);
                    }
                }
            });
        }
    }

    public void EM() {
        if (eV()) {
            try {
                com.bytedance.sdk.openadsdk.core.eAq.vDE.rJU rju = new com.bytedance.sdk.openadsdk.core.eAq.vDE.rJU(this.eV, this.sWS, true, (com.bytedance.sdk.openadsdk.EM.bTR) null);
                this.vZ = rju;
                if (rju.getNativeVideoController() != null) {
                    this.vZ.getNativeVideoController().Is(false);
                }
                if (this.by) {
                    this.PLq.setVisibility(0);
                    this.PLq.removeAllViews();
                    this.PLq.addView(this.vZ);
                    this.vZ.vDE(true);
                } else {
                    if (!this.JB) {
                        this.Bm = 0;
                    }
                    if (!(this.sp == null || this.vZ.getNativeVideoController() == null)) {
                        this.vZ.getNativeVideoController().Eq(this.sp.bTR);
                        this.vZ.getNativeVideoController().EM(this.sp.eV);
                        this.vZ.Is(uQ.EM().vDE(String.valueOf(this.sWS.aqf())), "landingPageInit");
                    }
                    if (this.vZ.Is(this.Bm, this.Tf, this.by)) {
                        this.PLq.setVisibility(0);
                        this.PLq.removeAllViews();
                        this.PLq.addView(this.vZ);
                    }
                    if (this.vZ.getNativeVideoController() != null) {
                        this.vZ.getNativeVideoController().Is(false);
                        this.vZ.getNativeVideoController().Is(this.sIi);
                    }
                }
                String Is2 = this.sWS.ki().get(0).Is();
                com.bytedance.sdk.openadsdk.VH.EM.Is().Is(Is2).Is(this.sWS.ki().get(0).vDE()).vDE(this.sWS.ki().get(0).Eq()).eV(Ayh.eV(uQ.Is())).EM(Ayh.Eq(uQ.Is())).Eq(2).Is(new com.bytedance.sdk.openadsdk.VH.vDE(this.sWS, Is2, new com.bytedance.sdk.component.eV.YWK() {
                    public void Is(int i, String str, @Nullable Throwable th) {
                    }

                    public void Is(com.bytedance.sdk.component.eV.PLq pLq) {
                        try {
                            Object vDE = pLq.vDE();
                            if (vDE instanceof Bitmap) {
                                new Is((Bitmap) vDE, TTVideoLandingPageActivity.this.vZ.getNativeVideoController().eAq()).execute(new Void[0]);
                            }
                        } catch (Exception unused) {
                        }
                    }
                }), 4);
                this.vZ.findViewById(520093726).setOnTouchListener((View.OnTouchListener) null);
                this.vZ.findViewById(520093726).setOnClickListener((View.OnClickListener) null);
            } catch (Exception e) {
                ySz.Eq("TTVideoLandingPage", e.getMessage());
                if (this.vZ == null) {
                    ApmHelper.reportCustomError("mNativeVideoTsView is null", "FUNCTION EXCEPTION", e);
                }
            }
            if (this.Zgl == 0) {
                try {
                    Toast.makeText(this, iEF.Is((Context) this, "tt_no_network"), 0).show();
                } catch (Throwable unused) {
                }
            }
        }
    }

    public void Eq() {
        this.SSI = (Bm) findViewById(YWK.UJ);
        this.Is = (com.bytedance.sdk.component.VH.rJU) findViewById(YWK.UYW);
        ImageView imageView = (ImageView) findViewById(520093720);
        this.vDE = imageView;
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() {
                public void onClick(View view) {
                    JSONObject jSONObject;
                    TTVideoLandingPageActivity tTVideoLandingPageActivity = TTVideoLandingPageActivity.this;
                    if (tTVideoLandingPageActivity.Is != null) {
                        rJU.Is is = tTVideoLandingPageActivity.qE;
                        if (is != null) {
                            is.Is();
                        }
                        if (TTVideoLandingPageActivity.this.Is.VH()) {
                            TTVideoLandingPageActivity.this.Is.nO();
                        } else if (TTVideoLandingPageActivity.this.uQ()) {
                            TTVideoLandingPageActivity.this.onBackPressed();
                        } else {
                            com.bytedance.sdk.openadsdk.core.eAq.vDE.rJU rju = TTVideoLandingPageActivity.this.vZ;
                            if (rju == null || rju.getNativeVideoController() == null) {
                                jSONObject = null;
                            } else {
                                TTVideoLandingPageActivity tTVideoLandingPageActivity2 = TTVideoLandingPageActivity.this;
                                jSONObject = sp.Is(tTVideoLandingPageActivity2.sWS, tTVideoLandingPageActivity2.vZ.getNativeVideoController().bTR(), TTVideoLandingPageActivity.this.vZ.getNativeVideoController().PLq());
                            }
                            JSONObject jSONObject2 = jSONObject;
                            TTVideoLandingPageActivity tTVideoLandingPageActivity3 = TTVideoLandingPageActivity.this;
                            Eq.Is(tTVideoLandingPageActivity3.sWS, "embeded_ad", "detail_back", tTVideoLandingPageActivity3.rJU(), TTVideoLandingPageActivity.this.bTR(), jSONObject2, (com.bytedance.sdk.openadsdk.EM.bTR) null);
                            TTVideoLandingPageActivity.this.finish();
                        }
                    }
                }
            });
        }
        com.bytedance.sdk.openadsdk.core.eAq.vDE.rJU rju = this.vZ;
        if (rju != null) {
            rju.setIsAutoPlay(this.JB);
        }
        ImageView imageView2 = (ImageView) findViewById(YWK.Ayh);
        this.Eq = imageView2;
        if (imageView2 != null) {
            imageView2.setOnClickListener(new View.OnClickListener() {
                public void onClick(View view) {
                    JSONObject jSONObject;
                    com.bytedance.sdk.openadsdk.core.eAq.vDE.rJU rju = TTVideoLandingPageActivity.this.vZ;
                    if (rju != null) {
                        if (rju.getNativeVideoController() != null) {
                            TTVideoLandingPageActivity tTVideoLandingPageActivity = TTVideoLandingPageActivity.this;
                            jSONObject = sp.Is(tTVideoLandingPageActivity.sWS, tTVideoLandingPageActivity.vZ.getNativeVideoController().bTR(), TTVideoLandingPageActivity.this.vZ.getNativeVideoController().PLq());
                        } else {
                            jSONObject = null;
                        }
                        JSONObject jSONObject2 = jSONObject;
                        TTVideoLandingPageActivity tTVideoLandingPageActivity2 = TTVideoLandingPageActivity.this;
                        Eq.Is(tTVideoLandingPageActivity2.sWS, "embeded_ad", "detail_skip", tTVideoLandingPageActivity2.rJU(), TTVideoLandingPageActivity.this.bTR(), jSONObject2, (com.bytedance.sdk.openadsdk.EM.bTR) null);
                    }
                    TTVideoLandingPageActivity.this.finish();
                }
            });
        }
        this.EM = (TextView) findViewById(YWK.sJ);
        this.PLq = (FrameLayout) findViewById(YWK.sp);
        this.feP = (RelativeLayout) findViewById(YWK.Vf);
        this.HO = (TextView) findViewById(YWK.oGK);
        this.Xfp = (TextView) findViewById(YWK.qE);
        this.DaZ = (TextView) findViewById(YWK.OD);
        this.iEF = (com.bytedance.sdk.openadsdk.core.widget.Is) findViewById(YWK.Ki);
        Da();
    }

    public long rJU() {
        com.bytedance.sdk.openadsdk.core.eAq.vDE.rJU rju = this.vZ;
        if (rju == null || rju.getNativeVideoController() == null) {
            return 0;
        }
        return this.vZ.getNativeVideoController().VH();
    }

    public String vDE() {
        feP fep = this.sWS;
        if (fep != null && !TextUtils.isEmpty(fep.tXw())) {
            this.ySz = this.sWS.tXw();
        }
        return this.ySz;
    }

    private void Is(C3788BsUTWEAMAI bsUTWEAMAI) {
        this.by = this.by || bsUTWEAMAI.vZ();
        Boolean bool = Boolean.TRUE;
        com.bytedance.sdk.openadsdk.multipro.EM.Is.Is("sp_multi_native_video_data", "key_video_is_update_flag", bool);
        com.bytedance.sdk.openadsdk.multipro.EM.Is.Is("sp_multi_native_video_data", "key_video_isfromvideodetailpage", bool);
        com.bytedance.sdk.openadsdk.multipro.EM.Is.Is("sp_multi_native_video_data", "key_native_video_complete", Boolean.valueOf(this.by));
        com.bytedance.sdk.openadsdk.multipro.EM.Is.Is("sp_multi_native_video_data", "key_video_current_play_position", Long.valueOf(bsUTWEAMAI.rJU()));
        com.bytedance.sdk.openadsdk.multipro.EM.Is.Is("sp_multi_native_video_data", "key_video_total_play_duration", Long.valueOf(bsUTWEAMAI.bTR() + bsUTWEAMAI.VH()));
        com.bytedance.sdk.openadsdk.multipro.EM.Is.Is("sp_multi_native_video_data", "key_video_duration", Long.valueOf(bsUTWEAMAI.VH()));
    }

    private void Is(final int i) {
        if (this.Eq != null && uQ()) {
            jT.Is((Runnable) new Runnable() {
                public void run() {
                    Ayh.Is((View) TTVideoLandingPageActivity.this.Eq, i);
                }
            });
        }
    }

    public void Is(boolean z, JSONArray jSONArray) {
        if (z && jSONArray != null && jSONArray.length() > 0) {
            this.Ki = jSONArray;
        }
    }
}
