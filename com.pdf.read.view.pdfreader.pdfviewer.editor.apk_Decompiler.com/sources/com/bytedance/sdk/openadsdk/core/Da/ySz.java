package com.bytedance.sdk.openadsdk.core.Da;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.adexpress.dynamic.EM;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;
import com.bytedance.sdk.component.adexpress.vDE.Da;
import com.bytedance.sdk.component.adexpress.vDE.VH;
import com.bytedance.sdk.component.adexpress.vDE.YWK;
import com.bytedance.sdk.component.adexpress.vDE.eAq;
import com.bytedance.sdk.component.adexpress.vDE.nO;
import com.bytedance.sdk.component.adexpress.vDE.rJU;
import com.bytedance.sdk.component.adexpress.vDE.sWS;
import com.bytedance.sdk.component.adexpress.vDE.vZ;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.EM.EM.eV;
import com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract;
import com.bytedance.sdk.openadsdk.Xfp.vDE.eV;
import com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.Bm;
import com.bytedance.sdk.openadsdk.core.Eq.bTR;
import com.bytedance.sdk.openadsdk.core.SSI;
import com.bytedance.sdk.openadsdk.core.by;
import com.bytedance.sdk.openadsdk.core.eV.Eq;
import com.bytedance.sdk.openadsdk.core.model.ID;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.nO.Eq.vDE;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.core.vDE.Eq;
import com.bytedance.sdk.openadsdk.core.vDE.Is;
import com.bytedance.sdk.openadsdk.core.vW;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

public class ySz extends Eq implements EM, Da, sWS, sWS, Is.C0087Is {
    public static int iEF = 500;
    private float AE = -1.0f;
    private bTR.Is Ayh;
    protected boolean Bm;
    private String Da = null;
    int DaZ = -1;
    private Xfp Dr;
    protected int Dv = -1;
    private TTDislikeDialogAbstract EM;
    private com.bytedance.sdk.openadsdk.Eq.Eq Eq;
    protected ViewGroup HO;
    private vZ Hnc;
    boolean ID = true;
    private boolean Is = true;
    private eV JB;
    /* access modifiers changed from: private */
    public HO Ki;
    private long LD = 0;
    private VH Lv;
    private final ViewTreeObserver.OnScrollChangedListener OD = new ViewTreeObserver.OnScrollChangedListener() {
        public void onScrollChanged() {
            ySz ysz = ySz.this;
            if (ysz.ID && ysz.VH()) {
                ySz.this.SSI();
                ySz ysz2 = ySz.this;
                ysz2.removeCallbacks(ysz2.UYW);
                ySz ysz3 = ySz.this;
                ysz3.postDelayed(ysz3.UYW, 500);
            }
        }
    };
    protected AdSlot PLq;
    private nO.Is SFV;
    boolean SSI;
    /* access modifiers changed from: private */
    public float Tf;
    private rJU UJ;
    /* access modifiers changed from: private */
    public final Runnable UYW = new Runnable() {
        public void run() {
            if (by.Is(ySz.this, 0, 5, false)) {
                ySz ysz = ySz.this;
                ysz.rJU(ysz.getVisibility());
                return;
            }
            ySz.this.rJU(8);
        }
    };
    protected final Context VH;
    private boolean Vf = true;
    public boolean Xfp = false;
    protected com.bytedance.sdk.component.adexpress.vDE.Eq YWK;
    private com.bytedance.sdk.openadsdk.core.Eq.VH ZFE;
    private List<nO> Zc;
    private vDE Zgl;
    protected com.bytedance.sdk.component.adexpress.vDE.vDE aW;
    private VH bTR;
    /* access modifiers changed from: private */
    public float by;
    private final SparseArray<Eq.Is> cW = new SparseArray<>();
    /* access modifiers changed from: protected */
    public feP eAq;
    private PAGExpressAdWrapperListener eV;
    private float fbV = -1.0f;
    protected HashSet<String> feP;
    public com.bytedance.sdk.openadsdk.EM.bTR hi = new com.bytedance.sdk.openadsdk.EM.bTR();
    /* access modifiers changed from: private */
    public String jT = "";
    private com.bytedance.sdk.openadsdk.core.nO.rJU.Eq lc;
    private float mKm = -1.0f;
    protected String nO = "embeded_ad";
    private final AtomicBoolean oGK = new AtomicBoolean(false);
    private com.bytedance.sdk.openadsdk.core.nO.vDE.bTR pM;
    private Eq qE;
    private ThemeStatusBroadcastReceiver qeX;
    private Da rJU;
    private YWK sIi;
    private final Runnable sO = new Runnable() {
        public void run() {
            ySz.this.rJU(0);
        }
    };
    protected boolean sWS = false;
    private String sp;
    protected boolean uQ = false;
    private int vDE = 0;
    private int vH = 8;
    private final Runnable vNj = new Runnable() {
        public void run() {
            ySz.this.rJU(8);
        }
    };
    public com.bytedance.sdk.component.adexpress.vDE.EM<? extends View> vW;
    public FrameLayout vZ;
    protected String ySz;
    long zN = 0;
    private float zcA = -1.0f;

    public ySz(@NonNull Context context, feP fep, AdSlot adSlot, String str) {
        super(context);
        this.nO = str;
        this.VH = context;
        this.eAq = fep;
        this.PLq = adSlot;
        this.Xfp = false;
        bTR();
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x0055  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0057  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0098  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00af  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x00ce  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x00d4  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void Bm() {
        /*
            r12 = this;
            com.bytedance.sdk.openadsdk.EM.uQ r0 = new com.bytedance.sdk.openadsdk.EM.uQ
            java.lang.String r1 = r12.nO
            com.bytedance.sdk.openadsdk.core.model.feP r2 = r12.eAq
            r3 = 1
            r0.<init>(r3, r1, r2)
            r12.JB = r0
            com.bytedance.sdk.openadsdk.core.Da.vZ r1 = new com.bytedance.sdk.openadsdk.core.Da.vZ
            java.lang.String r2 = r12.nO
            com.bytedance.sdk.openadsdk.core.model.feP r4 = r12.eAq
            java.lang.String r5 = r12.Da
            r1.<init>(r0, r2, r4, r5)
            r12.Lv = r1
            com.bytedance.sdk.openadsdk.core.model.feP r0 = r12.eAq
            boolean r0 = r0.Gj()
            r1 = 0
            com.bytedance.sdk.openadsdk.core.model.feP r4 = r12.eAq     // Catch:{ Exception -> 0x003f }
            com.bytedance.sdk.openadsdk.core.model.feP$Is r4 = r4.RP()     // Catch:{ Exception -> 0x003f }
            if (r4 == 0) goto L_0x003f
            java.lang.String r4 = r4.PLq()     // Catch:{ Exception -> 0x003f }
            boolean r5 = android.text.TextUtils.isEmpty(r4)     // Catch:{ Exception -> 0x003f }
            if (r5 != 0) goto L_0x003f
            org.json.JSONObject r5 = new org.json.JSONObject     // Catch:{ Exception -> 0x003f }
            r5.<init>(r4)     // Catch:{ Exception -> 0x003f }
            java.lang.String r4 = "render_delay_time"
            long r4 = r5.optLong(r4)     // Catch:{ Exception -> 0x003f }
            goto L_0x0040
        L_0x003f:
            r4 = r1
        L_0x0040:
            r6 = 0
            com.bytedance.sdk.openadsdk.core.model.feP r7 = r12.eAq     // Catch:{ Exception -> 0x0081 }
            boolean r7 = com.bytedance.sdk.openadsdk.core.model.feP.eV((com.bytedance.sdk.openadsdk.core.model.feP) r7)     // Catch:{ Exception -> 0x0081 }
            if (r7 != 0) goto L_0x0057
            com.bytedance.sdk.openadsdk.core.settings.rJU r7 = com.bytedance.sdk.openadsdk.core.uQ.EM()     // Catch:{ Exception -> 0x0081 }
            java.lang.String r8 = r12.Da     // Catch:{ Exception -> 0x0081 }
            int r7 = r7.eAq(r8)     // Catch:{ Exception -> 0x0081 }
            if (r7 != r3) goto L_0x0057
            r7 = r3
            goto L_0x0058
        L_0x0057:
            r7 = r6
        L_0x0058:
            com.bytedance.sdk.openadsdk.core.settings.rJU r8 = com.bytedance.sdk.openadsdk.core.settings.vZ.eC()     // Catch:{ Exception -> 0x0082 }
            java.lang.String r9 = r12.Da     // Catch:{ Exception -> 0x0082 }
            boolean r8 = r8.vZ(r9)     // Catch:{ Exception -> 0x0082 }
            if (r8 == 0) goto L_0x007f
            com.bytedance.sdk.openadsdk.core.model.feP r8 = r12.eAq     // Catch:{ Exception -> 0x0082 }
            int r8 = r8.SFV()     // Catch:{ Exception -> 0x0082 }
            r9 = 5
            if (r8 == r9) goto L_0x007f
            com.bytedance.sdk.openadsdk.core.model.feP r8 = r12.eAq     // Catch:{ Exception -> 0x0082 }
            int r8 = r8.SFV()     // Catch:{ Exception -> 0x0082 }
            r9 = 6
            if (r8 == r9) goto L_0x007f
            com.bytedance.sdk.openadsdk.core.model.feP r8 = r12.eAq     // Catch:{ Exception -> 0x0082 }
            int r8 = r8.sYD()     // Catch:{ Exception -> 0x0082 }
            r9 = 3
            if (r8 != r9) goto L_0x0082
        L_0x007f:
            r7 = r3
            goto L_0x0082
        L_0x0081:
            r7 = r6
        L_0x0082:
            long r1 = java.lang.Math.max(r4, r1)
            r4 = 10000(0x2710, double:4.9407E-320)
            long r1 = java.lang.Math.min(r1, r4)
            int r4 = r12.getRenderTimeout()
            com.bytedance.sdk.openadsdk.core.model.feP r5 = r12.eAq
            oOOO0O0O.o0O0OOOo.Wja3o2vx62 r5 = r5.Zs()
            if (r5 == 0) goto L_0x00af
            com.bytedance.sdk.openadsdk.core.model.feP r5 = r12.eAq
            oOOO0O0O.o0O0OOOo.Wja3o2vx62 r5 = r5.Zs()
            double r8 = r5.OooOo00()
            com.bytedance.sdk.openadsdk.core.model.feP r5 = r12.eAq
            oOOO0O0O.o0O0OOOo.Wja3o2vx62 r5 = r5.Zs()
            int r5 = r5.OooO0O0()
            double r10 = (double) r5
            double r8 = r8 * r10
            goto L_0x00b1
        L_0x00af:
            r8 = 0
        L_0x00b1:
            int r5 = r12.DaZ
            r10 = -1
            if (r5 == r10) goto L_0x00ba
            int r10 = (int) r8
            if (r5 >= r10) goto L_0x00ba
            goto L_0x00bb
        L_0x00ba:
            r3 = r6
        L_0x00bb:
            r12.SSI = r3
            com.bytedance.sdk.openadsdk.core.model.feP r3 = r12.eAq
            boolean r3 = com.bytedance.sdk.openadsdk.core.nO.EM.Is((com.bytedance.sdk.openadsdk.core.model.feP) r3)
            if (r3 != 0) goto L_0x00d4
            com.bytedance.sdk.openadsdk.core.model.feP r3 = r12.eAq
            boolean r3 = com.bytedance.sdk.openadsdk.core.nO.EM.vDE(r3)
            if (r3 == 0) goto L_0x00ce
            goto L_0x00d4
        L_0x00ce:
            com.bytedance.sdk.component.adexpress.vDE.vZ$Is r3 = new com.bytedance.sdk.component.adexpress.vDE.vZ$Is
            r3.<init>()
            goto L_0x00fd
        L_0x00d4:
            com.bytedance.sdk.openadsdk.core.nO.rJU.Is$Is r3 = new com.bytedance.sdk.openadsdk.core.nO.rJU.Is$Is
            r3.<init>()
            com.bytedance.sdk.openadsdk.core.model.feP r5 = r12.eAq
            boolean r5 = com.bytedance.sdk.openadsdk.core.nO.EM.Is((com.bytedance.sdk.openadsdk.core.model.feP) r5)
            if (r5 == 0) goto L_0x00ec
            com.bytedance.sdk.openadsdk.core.model.feP r5 = r12.eAq
            java.lang.String r10 = r12.nO
            org.json.JSONObject r5 = com.bytedance.sdk.openadsdk.core.nO.EM.Is((com.bytedance.sdk.openadsdk.core.model.feP) r5, (java.lang.String) r10)
            r3.Is((org.json.JSONObject) r5)
        L_0x00ec:
            com.bytedance.sdk.component.adexpress.vDE.VH r5 = r12.Lv
            com.bytedance.adsdk.ugeno.core.ID r5 = (com.bytedance.adsdk.ugeno.core.ID) r5
            r3.Is((com.bytedance.adsdk.ugeno.core.ID) r5)
            float r5 = r12.by
            r3.Is((float) r5)
            float r5 = r12.Tf
            r3.vDE((float) r5)
        L_0x00fd:
            r3.eV((boolean) r0)
            java.lang.String r5 = r12.nO
            com.bytedance.sdk.component.adexpress.vDE.vZ$Is r5 = r3.Is((java.lang.String) r5)
            com.bytedance.sdk.openadsdk.core.model.feP r10 = r12.eAq
            java.lang.String r10 = r10.GVh()
            com.bytedance.sdk.component.adexpress.vDE.vZ$Is r5 = r5.vDE((java.lang.String) r10)
            com.bytedance.sdk.openadsdk.core.model.feP r10 = r12.eAq
            java.lang.String r10 = r10.pUl()
            com.bytedance.sdk.component.adexpress.vDE.vZ$Is r5 = r5.Eq((java.lang.String) r10)
            com.bytedance.sdk.openadsdk.core.model.feP r10 = r12.eAq
            java.lang.String r10 = r10.TO()
            com.bytedance.sdk.component.adexpress.vDE.vZ$Is r5 = r5.EM((java.lang.String) r10)
            com.bytedance.sdk.component.adexpress.vDE.VH r10 = r12.Lv
            com.bytedance.sdk.component.adexpress.vDE.vZ$Is r5 = r5.Is((com.bytedance.sdk.component.adexpress.vDE.VH) r10)
            com.bytedance.sdk.openadsdk.core.model.feP r10 = r12.eAq
            int r10 = r10.HvB()
            com.bytedance.sdk.component.adexpress.vDE.vZ$Is r5 = r5.EM((int) r10)
            com.bytedance.sdk.component.adexpress.vDE.vZ$Is r4 = r5.Is((int) r4)
            com.bytedance.sdk.openadsdk.core.model.feP r5 = r12.eAq
            boolean r5 = r5.BI()
            com.bytedance.sdk.component.adexpress.vDE.vZ$Is r4 = r4.vDE((boolean) r5)
            boolean r5 = r12.Vf
            com.bytedance.sdk.component.adexpress.vDE.vZ$Is r4 = r4.Eq((boolean) r5)
            com.bytedance.sdk.openadsdk.core.model.feP r5 = r12.eAq
            int r5 = r5.ZFE()
            com.bytedance.sdk.component.adexpress.vDE.vZ$Is r4 = r4.vDE((int) r5)
            com.bytedance.sdk.component.adexpress.vDE.vZ$Is r1 = r4.Is((long) r1)
            com.bytedance.sdk.openadsdk.core.model.feP r2 = r12.eAq
            int r2 = r2.tm()
            com.bytedance.sdk.component.adexpress.vDE.vZ$Is r1 = r1.Eq((int) r2)
            com.bytedance.sdk.openadsdk.core.model.feP r2 = r12.eAq
            java.util.Map r2 = com.bytedance.sdk.openadsdk.core.Da.Is.vDE.vDE((com.bytedance.sdk.openadsdk.core.model.feP) r2)
            com.bytedance.sdk.component.adexpress.vDE.vZ$Is r1 = r1.Is((java.util.Map<java.lang.String, java.lang.String>) r2)
            com.bytedance.sdk.component.adexpress.vDE.vZ$Is r1 = r1.EM((boolean) r7)
            int r2 = r12.DaZ
            com.bytedance.sdk.component.adexpress.vDE.vZ$Is r1 = r1.eV((int) r2)
            boolean r2 = r12.SSI
            com.bytedance.sdk.component.adexpress.vDE.vZ$Is r1 = r1.Is((boolean) r2)
            com.bytedance.sdk.component.adexpress.vDE.vZ$Is r1 = r1.Is((double) r8)
            com.bytedance.sdk.openadsdk.core.settings.rJU r2 = com.bytedance.sdk.openadsdk.core.settings.vZ.eC()
            java.lang.String r2 = r2.AE()
            com.bytedance.sdk.component.adexpress.vDE.vZ$Is r1 = r1.rJU((java.lang.String) r2)
            java.lang.String r2 = "inject_data_reuse_open"
            int r2 = com.bytedance.sdk.openadsdk.feP.Is.Is((java.lang.String) r2, (int) r6)
            com.bytedance.sdk.component.adexpress.vDE.vZ$Is r1 = r1.rJU((int) r2)
            com.bytedance.sdk.openadsdk.core.model.feP r2 = r12.eAq
            com.bytedance.sdk.openadsdk.core.model.vDE r2 = r2.ff()
            java.lang.String r2 = r2.Is()
            com.bytedance.sdk.component.adexpress.vDE.vZ$Is r1 = r1.bTR((java.lang.String) r2)
            com.bytedance.sdk.openadsdk.core.model.feP r2 = r12.eAq
            com.bytedance.sdk.openadsdk.core.model.vDE r2 = r2.ff()
            java.lang.String r2 = r2.vDE()
            com.bytedance.sdk.component.adexpress.vDE.vZ$Is r1 = r1.Da((java.lang.String) r2)
            com.bytedance.sdk.openadsdk.core.Da.ySz$5 r2 = new com.bytedance.sdk.openadsdk.core.Da.ySz$5
            r2.<init>(r0)
            r1.Is((com.bytedance.sdk.component.adexpress.vDE.eV) r2)
            r12.Is((com.bytedance.sdk.component.adexpress.vDE.vZ.Is) r3)
            com.bytedance.sdk.component.adexpress.vDE.vZ r0 = r3.Is()
            r12.Hnc = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.Da.ySz.Bm():void");
    }

    private void DaZ() {
        feP fep = this.eAq;
        if (fep == null || fep.WE() != 1 || this.eAq.Lv() == 2) {
            com.bytedance.sdk.openadsdk.core.rJU.Is.Is is = new com.bytedance.sdk.openadsdk.core.rJU.Is.Is();
            int i = this.vDE;
            if (i != 0) {
                if (i == 3) {
                    com.bytedance.sdk.component.adexpress.dynamic.eV.bTR btr = new com.bytedance.sdk.component.adexpress.dynamic.eV.bTR();
                    Context applicationContext = this.VH.getApplicationContext();
                    vZ vZVar = this.Hnc;
                    ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver = this.qeX;
                    boolean z = this.Xfp;
                    com.bytedance.sdk.component.adexpress.vDE.vDE vde = new com.bytedance.sdk.component.adexpress.vDE.vDE(applicationContext, vZVar, themeStatusBroadcastReceiver, z, btr, this, is, new rJU(this.VH, themeStatusBroadcastReceiver, z, btr, vZVar, is));
                    this.aW = vde;
                    this.Zc.add(vde);
                    return;
                } else if (i == 7) {
                    com.bytedance.sdk.openadsdk.core.nO.rJU.Eq eq = new com.bytedance.sdk.openadsdk.core.nO.rJU.Eq(this.VH, this.eAq, this.Xfp, (com.bytedance.sdk.openadsdk.core.nO.rJU.Is) this.Hnc, this);
                    this.lc = eq;
                    com.bytedance.sdk.openadsdk.core.nO.vDE.bTR btr2 = new com.bytedance.sdk.openadsdk.core.nO.vDE.bTR(this.VH, eq, this, this.Hnc);
                    this.pM = btr2;
                    btr2.Is((sWS) this);
                    this.Zc.add(this.pM);
                    return;
                } else if (i != 9) {
                    if (i == 10) {
                        com.bytedance.sdk.openadsdk.core.nO.rJU.rJU rju = new com.bytedance.sdk.openadsdk.core.nO.rJU.rJU(this.VH, this.eAq, this.Xfp, (com.bytedance.sdk.openadsdk.core.nO.rJU.Is) this.Hnc, this);
                        this.lc = rju;
                        com.bytedance.sdk.openadsdk.core.nO.vDE.bTR btr3 = new com.bytedance.sdk.openadsdk.core.nO.vDE.bTR(this.VH, rju, this, this.Hnc);
                        this.pM = btr3;
                        btr3.Is((sWS) this);
                        this.Zc.add(this.pM);
                        return;
                    }
                    return;
                }
            }
            Xfp xfp = new Xfp(this.VH, this.Hnc, this.qeX, this.JB, this.eAq);
            this.Dr = xfp;
            YWK ywk = new YWK(this.VH, this.Hnc, xfp, this);
            this.sIi = ywk;
            this.Zc.add(ywk);
        }
    }

    /* access modifiers changed from: private */
    public void SSI() {
        if (this.oGK.get()) {
            this.hi.Is(System.currentTimeMillis(), by.Is(this));
        }
    }

    private void YWK() {
        this.vDE = this.eAq.mKm();
        try {
            uQ();
            DaZ();
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.ySz.Is("NativeExpressView", "NativeExpressView dynamicRender fail", e);
        }
        boolean z = true;
        if (this.eAq.AE() != 1) {
            z = false;
        }
        this.Is = z;
        if (z) {
            rJU rju = new rJU(this.VH, this.Hnc, new feP(this, this.qeX, this.Hnc));
            this.UJ = rju;
            this.Zc.add(rju);
        }
        Objects.toString(this.Zc);
        this.SFV = new eAq(this.Zc, this.Lv);
    }

    private void aW() {
        List<nO> list = this.Zc;
        if (list != null) {
            Iterator<nO> it2 = list.iterator();
            while (it2.hasNext()) {
                it2.next();
            }
        }
    }

    private int getAdSlotType() {
        String str = this.nO;
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -1695837674:
                if (str.equals("banner_ad")) {
                    c = 0;
                    break;
                }
                break;
            case -1364000502:
                if (str.equals("rewarded_video")) {
                    c = 1;
                    break;
                }
                break;
            case -1263194568:
                if (str.equals("open_ad")) {
                    c = 2;
                    break;
                }
                break;
            case -764631662:
                if (str.equals("fullscreen_interstitial_ad")) {
                    c = 3;
                    break;
                }
                break;
            case 1844104722:
                if (str.equals("interaction")) {
                    c = 4;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return 1;
            case 1:
                return 7;
            case 2:
                return 3;
            case 3:
                return 8;
            case 4:
                return 2;
            default:
                return 5;
        }
    }

    private boolean hi() {
        return feP.eV(this.eAq);
    }

    private void sWS() {
        if (this.eAq.WE() == 1 && this.eAq.sZy()) {
            rJU rju = new rJU(this.VH, this.Hnc, new feP(this, this.qeX, this.Hnc));
            this.UJ = rju;
            this.Zc.add(rju);
            this.SFV = new eAq(this.Zc, this.Lv);
        } else if (vW()) {
            YWK();
        } else {
            try {
                uQ();
                Xfp xfp = new Xfp(this.VH, this.Hnc, this.qeX, this.JB, this.eAq);
                this.Dr = xfp;
                YWK ywk = new YWK(this.VH, this.Hnc, xfp, this);
                this.sIi = ywk;
                this.Zc.add(ywk);
            } catch (Exception e) {
                com.bytedance.sdk.component.utils.ySz.Is("NativeExpressView", "NativeExpressView dynamicRender fail", e);
            }
            rJU rju2 = new rJU(this.VH, this.Hnc, new feP(this, this.qeX, this.Hnc));
            this.UJ = rju2;
            this.Zc.add(rju2);
            this.SFV = new eAq(this.Zc, this.Lv);
        }
    }

    private void uQ() {
        if (!Bm.eV()) {
            eAq.Is();
        }
    }

    private boolean vW() {
        return TextUtils.equals(this.nO, "fullscreen_interstitial_ad") || TextUtils.equals(this.nO, "rewarded_video") || TextUtils.equals("open_ad", this.nO) || Xfp.vDE(this.nO) || TextUtils.equals(this.nO, "embeded_ad");
    }

    private void vZ() {
        feP.Is RP = this.eAq.RP();
        if (TextUtils.equals(this.nO, "embeded_ad") && RP != null) {
            String eAq2 = RP.eAq();
            if (!TextUtils.isEmpty(eAq2)) {
                try {
                    JSONObject jSONObject = new JSONObject(eAq2);
                    int optInt = jSONObject.optInt("width");
                    int optInt2 = jSONObject.optInt("height");
                    if (optInt != 0 && optInt2 != 0) {
                        this.Tf = (float) optInt2;
                        this.by = (float) optInt;
                    }
                } catch (Exception unused) {
                }
            }
        }
    }

    private void zN() {
        List<nO> list = this.Zc;
        if (list != null) {
            Iterator<nO> it2 = list.iterator();
            while (it2.hasNext()) {
                it2.next();
            }
        }
    }

    public boolean Da() {
        return true;
    }

    public void Dv() {
        if (this.eAq != null) {
            this.zN = SystemClock.elapsedRealtime();
            if (this.eAq.jEv()) {
                Eq eq = this.qE;
                if (eq == null) {
                    a_(106);
                    return;
                }
                eq.Is((sWS) this);
                this.qE.Is();
                return;
            }
            this.JB.Is();
            nO.Is is = this.SFV;
            if (is != null) {
                is.Is((sWS) this);
            }
            try {
                this.SFV.Is();
            } catch (Throwable unused) {
            }
        }
    }

    public long EM() {
        return 0;
    }

    public long Eq() {
        return 0;
    }

    public void HO() {
        feP fep = this.eAq;
        if (fep != null && fep.LCB() != null && this.eAq.LCB().Is() != null) {
            this.eAq.LCB().Is().eV(getVideoProgress());
        }
    }

    public void ID() {
        com.bytedance.sdk.component.adexpress.vDE.EM<? extends View> em = this.vW;
        if (em instanceof Xfp) {
            if (em != null) {
                ((Xfp) em).Da();
                feP fep = this.eAq;
                com.bytedance.sdk.component.utils.VH.vDE().postDelayed(new Runnable() {
                    public void run() {
                        ySz.this.eV(1);
                    }
                }, ((long) (fep != null ? fep.ySz().EM() : 5)) * 1000);
            } else {
                return;
            }
        } else if (em instanceof com.bytedance.sdk.openadsdk.core.nO.rJU.rJU) {
            ((com.bytedance.sdk.openadsdk.core.nO.rJU.rJU) em).PLq();
        }
        feP fep2 = this.eAq;
        if (!(fep2 == null || fep2.LCB() == null || this.eAq.LCB().Is() == null)) {
            this.eAq.LCB().Is().Is(0);
        }
        if ((this.vW instanceof com.bytedance.sdk.openadsdk.core.nO.rJU.rJU) && com.bytedance.sdk.openadsdk.core.model.sWS.Is(this.eAq)) {
            Is((com.bytedance.sdk.component.adexpress.vDE.EM) this.vW);
        }
    }

    public void Is() {
    }

    public void PLq() {
    }

    public boolean VH() {
        return true;
    }

    public void Xfp() {
        vDE vde = new vDE(this.VH, this.eAq);
        this.Zgl = vde;
        vde.Is((sWS) this);
        this.Zgl.Is((com.bytedance.sdk.openadsdk.core.nO.Eq.Is) new com.bytedance.sdk.openadsdk.core.nO.Eq.Is() {
        });
    }

    public void a_(int i) {
        VH vh = this.Lv;
        if (vh != null) {
            if (!this.Is) {
                vh.Da();
            }
            this.Lv.VH();
            ((vZ) this.Lv).PLq();
        }
        PAGExpressAdWrapperListener pAGExpressAdWrapperListener = this.eV;
        if (pAGExpressAdWrapperListener != null) {
            pAGExpressAdWrapperListener.onRenderFail(this, com.bytedance.sdk.openadsdk.core.Da.Is(i), i);
        }
        HO ho = this.Ki;
        if (ho != null) {
            ho.Is(this.eAq, this.nO);
        }
    }

    public void bTR() {
        this.feP = new HashSet<>();
        this.qeX = new ThemeStatusBroadcastReceiver();
        AdSlot adSlot = this.PLq;
        if (adSlot != null) {
            this.by = adSlot.getExpressViewAcceptedWidth();
            this.Tf = this.PLq.getExpressViewAcceptedHeight();
            vZ();
            this.Da = this.PLq.getCodeId();
            if (TextUtils.equals(this.nO, "fullscreen_interstitial_ad")) {
                this.DaZ = this.eAq.TWC();
            } else if (TextUtils.equals(this.nO, "rewarded_video")) {
                this.DaZ = this.eAq.IU();
            } else if (TextUtils.equals(this.nO, "open_ad")) {
                feP fep = this.eAq;
                if (fep == null || fep.Is() < 0) {
                    this.DaZ = uQ.EM().feP(this.Da);
                } else {
                    this.DaZ = this.eAq.Is();
                }
                if (this.DaZ < 0) {
                    this.DaZ = 5;
                }
            }
        }
        setBackgroundColor(0);
        if (this.eAq.jEv()) {
            this.qE = new Eq(this.VH, this, this.eAq, this.nO);
            return;
        }
        Bm();
        this.Zc = new ArrayList();
        sWS();
        YWK ywk = this.sIi;
        if (ywk != null) {
            this.Dr = (Xfp) ywk.vDE();
        }
        vW jsObject = getJsObject();
        if (jsObject != null) {
            jsObject.rJU(this.nO);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:27:0x00b1  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean dispatchTouchEvent(android.view.MotionEvent r13) {
        /*
            r12 = this;
            com.bytedance.sdk.openadsdk.core.Da.Da r0 = r12.rJU
            r1 = 0
            if (r0 == 0) goto L_0x001e
            int r2 = r13.getDeviceId()
            r0.vDE((int) r2)
            com.bytedance.sdk.openadsdk.core.Da.Da r0 = r12.rJU
            int r2 = r13.getSource()
            r0.Is((int) r2)
            com.bytedance.sdk.openadsdk.core.Da.Da r0 = r12.rJU
            int r2 = r13.getToolType(r1)
            r0.Eq((int) r2)
        L_0x001e:
            com.bytedance.sdk.openadsdk.core.Da.VH r0 = r12.bTR
            if (r0 == 0) goto L_0x003b
            int r2 = r13.getDeviceId()
            r0.vDE((int) r2)
            com.bytedance.sdk.openadsdk.core.Da.VH r0 = r12.bTR
            int r2 = r13.getSource()
            r0.Is((int) r2)
            com.bytedance.sdk.openadsdk.core.Da.VH r0 = r12.bTR
            int r2 = r13.getToolType(r1)
            r0.Eq((int) r2)
        L_0x003b:
            int r0 = r13.getActionMasked()
            if (r0 == 0) goto L_0x009a
            r1 = 3
            r2 = 1
            if (r0 == r2) goto L_0x004b
            r3 = 2
            if (r0 == r3) goto L_0x004f
            if (r0 == r1) goto L_0x004d
            r1 = -1
        L_0x004b:
            r5 = r1
            goto L_0x00ad
        L_0x004d:
            r1 = 4
            goto L_0x004b
        L_0x004f:
            float r0 = r12.mKm
            float r1 = r13.getX()
            float r4 = r12.fbV
            float r1 = r1 - r4
            float r1 = java.lang.Math.abs(r1)
            float r1 = r1 + r0
            r12.mKm = r1
            float r0 = r12.AE
            float r1 = r13.getY()
            float r4 = r12.zcA
            float r1 = r1 - r4
            float r1 = java.lang.Math.abs(r1)
            float r1 = r1 + r0
            r12.AE = r1
            float r0 = r13.getX()
            r12.fbV = r0
            float r0 = r13.getY()
            r12.zcA = r0
            long r0 = java.lang.System.currentTimeMillis()
            long r4 = r12.LD
            long r0 = r0 - r4
            r4 = 200(0xc8, double:9.9E-322)
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 <= 0) goto L_0x0098
            float r0 = r12.mKm
            r1 = 1090519040(0x41000000, float:8.0)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 > 0) goto L_0x0096
            float r0 = r12.AE
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 <= 0) goto L_0x0098
        L_0x0096:
            r5 = r2
            goto L_0x00ad
        L_0x0098:
            r5 = r3
            goto L_0x00ad
        L_0x009a:
            float r0 = r13.getRawX()
            r12.fbV = r0
            float r0 = r13.getRawY()
            r12.zcA = r0
            long r2 = java.lang.System.currentTimeMillis()
            r12.LD = r2
            goto L_0x004b
        L_0x00ad:
            android.util.SparseArray<com.bytedance.sdk.openadsdk.core.vDE.Eq$Is> r0 = r12.cW
            if (r0 == 0) goto L_0x00cc
            int r1 = r13.getActionMasked()
            com.bytedance.sdk.openadsdk.core.vDE.Eq$Is r2 = new com.bytedance.sdk.openadsdk.core.vDE.Eq$Is
            float r3 = r13.getSize()
            double r6 = (double) r3
            float r3 = r13.getPressure()
            double r8 = (double) r3
            long r10 = java.lang.System.currentTimeMillis()
            r4 = r2
            r4.<init>(r5, r6, r8, r10)
            r0.put(r1, r2)
        L_0x00cc:
            boolean r13 = super.dispatchTouchEvent(r13)
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.Da.ySz.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public void eAq() {
        try {
            Eq eq = this.qE;
            if (eq != null) {
                eq.vDE();
            }
            HO();
            removeAllViews();
            if (getParent() != null) {
                ((ViewGroup) getParent()).removeView(this);
            }
            List<nO> list = this.Zc;
            if (list != null) {
                for (nO Is2 : list) {
                    Is2.Is();
                }
            }
            com.bytedance.sdk.openadsdk.Xfp.vDE.eV.Is(this.eAq);
            com.bytedance.sdk.openadsdk.Xfp.Is.Eq.vDE(this.eAq);
            this.Eq = null;
            this.EM = null;
            this.PLq = null;
            this.eAq = null;
            this.eV = null;
            this.rJU = null;
            this.YWK = null;
            this.bTR = null;
            vDE vde = this.Zgl;
            if (vde != null) {
                vde.Eq();
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.ySz.Is("NativeExpressView", "detach error", th);
        }
    }

    public int eV() {
        return 0;
    }

    public boolean feP() {
        com.bytedance.sdk.component.adexpress.vDE.EM<? extends View> em = this.vW;
        return em != null && (em instanceof feP);
    }

    public com.bytedance.sdk.openadsdk.EM.bTR getAdShowTime() {
        return this.hi;
    }

    public Eq getBrandBannerController() {
        return this.qE;
    }

    public Da getClickCreativeListener() {
        return this.rJU;
    }

    public VH getClickListener() {
        return this.bTR;
    }

    public String getClosedListenerKey() {
        return this.sp;
    }

    public int getDynamicShowType() {
        com.bytedance.sdk.component.adexpress.vDE.EM<? extends View> em = this.vW;
        if (em != null) {
            return em.Eq();
        }
        return 0;
    }

    public int getExpectExpressHeight() {
        return Float.valueOf(this.Tf).intValue();
    }

    public int getExpectExpressWidth() {
        return Float.valueOf(this.by).intValue();
    }

    public vW getJsObject() {
        Xfp xfp = this.Dr;
        if (xfp != null) {
            return xfp.YWK();
        }
        return null;
    }

    public int getRenderEngineCacheType() {
        nO sWS2;
        com.bytedance.sdk.component.adexpress.vDE.EM<? extends View> em = this.vW;
        if (!(em instanceof Xfp) || (sWS2 = ((Xfp) em).sWS()) == null) {
            return 0;
        }
        return sWS2.Is();
    }

    public int getRenderTimeout() {
        return uQ.EM().DaZ();
    }

    public String getUgenTemplateErrorReason() {
        return this.jT;
    }

    public long getVideoProgress() {
        com.bytedance.sdk.openadsdk.core.Eq.VH vh = this.ZFE;
        if (vh != null) {
            return vh.getVideoProgress();
        }
        return 0;
    }

    public com.bytedance.sdk.component.VH.rJU getWebView() {
        Xfp xfp = this.Dr;
        if (xfp == null) {
            return null;
        }
        return xfp.Is();
    }

    public boolean iEF() {
        return this.oGK.get();
    }

    public void nO() {
        Xfp xfp = this.Dr;
        if (xfp != null && xfp.eV() != null) {
            this.Dr.rJU();
        }
    }

    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        SSI();
        zN();
        getViewTreeObserver().addOnScrollChangedListener(this.OD);
        com.bytedance.sdk.openadsdk.core.VH.vDE().Is(this.sp, this.Ayh);
    }

    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnScrollChangedListener(this.OD);
        com.bytedance.sdk.openadsdk.core.VH.vDE().rJU(this.sp);
        aW();
        Is(8, true, true);
    }

    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
    }

    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        SSI();
    }

    public void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
    }

    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        SSI();
        com.bytedance.sdk.openadsdk.Xfp.Is.Eq.Is(this.eAq, z);
        if (z) {
            com.bytedance.sdk.openadsdk.Xfp.vDE.eV.Is(this.eAq, 4);
        } else {
            com.bytedance.sdk.openadsdk.Xfp.vDE.eV.Is(this.eAq, 8);
        }
    }

    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        Is(i, true, false);
    }

    public void onvideoComplate() {
    }

    public void rJU() {
    }

    public void setBackupListener(com.bytedance.sdk.component.adexpress.vDE.Eq eq) {
        this.YWK = eq;
        rJU rju = this.UJ;
        if (rju != null) {
            rju.Is(eq);
        }
    }

    public void setBannerClickClosedListener(bTR.Is is) {
        this.Ayh = is;
    }

    public void setClickCreativeListener(Da da) {
        this.rJU = da;
        if (da != null) {
            da.Is((Is.C0087Is) this);
        }
    }

    public void setClickListener(VH vh) {
        this.bTR = vh;
    }

    public void setClosedListenerKey(String str) {
        this.sp = str;
        Eq eq = this.qE;
        if (eq != null) {
            eq.Is(str);
        }
    }

    public void setDislike(com.bytedance.sdk.openadsdk.Eq.Eq eq) {
        Is is;
        com.bytedance.sdk.component.adexpress.vDE.EM<? extends View> em = this.vW;
        if (!(em == null || !(em instanceof feP) || (is = (Is) em.eV()) == null)) {
            is.setDislikeInner(eq);
        }
        Eq eq2 = this.qE;
        if (eq2 != null) {
            eq2.Is((SSI) eq);
        }
        this.Eq = eq;
    }

    public void setExpressInteractionListener(PAGExpressAdWrapperListener pAGExpressAdWrapperListener) {
        this.eV = pAGExpressAdWrapperListener;
        Eq eq = this.qE;
        if (eq != null) {
            eq.Is(pAGExpressAdWrapperListener);
        }
    }

    public void setJsbLandingPageOpenListener(com.bytedance.sdk.openadsdk.core.widget.eV eVVar) {
        if (!(this.Dr == null || getJsObject() == null)) {
            getJsObject().Is(eVVar);
        }
        com.bytedance.sdk.openadsdk.core.nO.rJU.Eq eq = this.lc;
        if (eq != null) {
            eq.Is(eVVar);
        }
    }

    public void setOuterDislike(TTDislikeDialogAbstract tTDislikeDialogAbstract) {
        Is is;
        com.bytedance.sdk.component.adexpress.vDE.EM<? extends View> em = this.vW;
        if (!(em == null || !(em instanceof feP) || (is = (Is) em.eV()) == null)) {
            is.setDislikeOuter(tTDislikeDialogAbstract);
        }
        Eq eq = this.qE;
        if (eq != null) {
            eq.Is(tTDislikeDialogAbstract);
        }
        this.EM = tTDislikeDialogAbstract;
    }

    public void setSoundMute(boolean z) {
        this.Xfp = z;
        com.bytedance.sdk.component.adexpress.vDE.vDE vde = this.aW;
        if (!(vde == null || vde.vDE() == null)) {
            this.aW.vDE().setSoundMute(z);
        }
        com.bytedance.sdk.component.adexpress.vDE.EM<? extends View> em = this.vW;
        if (em instanceof com.bytedance.sdk.openadsdk.core.nO.rJU.Eq) {
            ((com.bytedance.sdk.openadsdk.core.nO.rJU.Eq) em).setSoundMute(z);
        }
    }

    public void setTime(CharSequence charSequence, int i, int i2, boolean z) {
        try {
            int parseInt = Integer.parseInt(String.valueOf(charSequence));
            vDE(parseInt, i);
            vDE vde = this.Zgl;
            if (vde != null) {
                vde.Is(parseInt);
            }
        } catch (NumberFormatException unused) {
        }
    }

    public void setTimeUpdate(int i) {
    }

    public void setVastVideoHelper(com.bytedance.sdk.openadsdk.core.Eq.VH vh) {
        this.ZFE = vh;
    }

    public void setVideoBusiness(com.bytedance.sdk.openadsdk.core.eAq.EM.vDE vde) {
        Xfp xfp = this.Dr;
        if (xfp != null) {
            xfp.Is(vde);
        }
    }

    public void setVideoFrameChangeListener(com.bytedance.sdk.openadsdk.eAq.bTR btr) {
        if (this.Dr != null && getJsObject() != null) {
            getJsObject().Is(btr);
        }
    }

    public void vDE() {
    }

    public void ySz() {
        try {
            FrameLayout frameLayout = this.vZ;
            if (frameLayout != null && frameLayout.getParent() != null) {
                removeView(this.vZ);
            }
        } catch (Throwable unused) {
        }
    }

    public void Eq(JSONObject jSONObject) {
    }

    public void Is(int i) {
    }

    public void rJU(int i) {
        com.bytedance.sdk.component.adexpress.vDE.EM<? extends View> em = this.vW;
        if (em != null && (em instanceof Xfp)) {
            ((Xfp) em).Is(i);
            this.vH = i;
        }
    }

    public void vDE(int i) {
    }

    public void Is(int i, com.bytedance.sdk.component.adexpress.vDE.Bm bm) {
    }

    public void eV(int i) {
        if (ID.Eq(this.eAq)) {
            com.bytedance.sdk.component.adexpress.vDE.EM<? extends View> em = this.vW;
            if (em instanceof Xfp) {
                ((Xfp) em).vDE(i);
            }
        }
    }

    public boolean vDE(JSONObject jSONObject) {
        return false;
    }

    public eV.Is Eq(int i) {
        return new eV.Is(i);
    }

    public void Is(int i, String str) {
    }

    public void Is(vZ.Is is) {
    }

    public void vDE(int i, int i2) {
        int i3;
        if (!TextUtils.equals(this.nO, "banner_ad")) {
            int i4 = this.DaZ;
            int i5 = ((i2 < i4 || i4 < 0 || (!this.SSI && !TextUtils.equals(this.nO, "open_ad"))) && (i != 0 || !TextUtils.equals(this.nO, "open_ad")) && eV() != 5) ? 0 : 1;
            if (i2 <= this.DaZ) {
                feP fep = this.eAq;
                i3 = (fep == null || fep.Zs() == null) ? this.DaZ - i2 : (int) (Math.min((double) this.DaZ, this.eAq.Zs().OooOo00() * ((double) this.eAq.Zs().OooO0O0())) - ((double) i2));
            } else {
                i3 = 0;
            }
            com.bytedance.sdk.component.adexpress.vDE.vDE vde = this.aW;
            if (!(vde == null || vde.vDE() == null)) {
                this.aW.vDE().setTime(String.valueOf(i), i5, i3, false);
            }
            com.bytedance.sdk.component.adexpress.vDE.EM<? extends View> em = this.vW;
            if (em instanceof com.bytedance.sdk.openadsdk.core.nO.rJU.Eq) {
                ((com.bytedance.sdk.openadsdk.core.nO.rJU.Eq) em).setTime(String.valueOf(i), i5, i3, false);
            }
        }
    }

    public void Is(String str, JSONObject jSONObject) {
    }

    public void Is(boolean z, String str) {
    }

    public boolean Is(com.bytedance.sdk.component.adexpress.vDE.Bm bm) {
        return true;
    }

    public boolean Is(JSONObject jSONObject) {
        return false;
    }

    public void Is(int i, boolean z, boolean z2) {
        this.ID = z;
        removeCallbacks(this.vNj);
        removeCallbacks(this.sO);
        if (i == 0) {
            if (z2) {
                this.sO.run();
            } else {
                postDelayed(this.sO, 50);
            }
        } else if (z2) {
            this.vNj.run();
        } else {
            postDelayed(this.vNj, 50);
        }
    }

    public void vDE(int i, String str) {
        vW YWK2;
        com.bytedance.sdk.component.adexpress.vDE.EM<? extends View> em = this.vW;
        if (em != null && (em instanceof Xfp) && (YWK2 = ((Xfp) em).YWK()) != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("time", i);
                jSONObject.put("flag", str);
                YWK2.Is("onVideoPaused", jSONObject);
            } catch (JSONException unused) {
            }
        }
    }

    /* JADX WARNING: type inference failed for: r25v0, types: [android.view.View] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void Is(android.view.View r25, int r26, com.bytedance.sdk.component.adexpress.Eq r27) {
        /*
            r24 = this;
            r1 = r24
            r2 = r25
            r3 = r26
            java.lang.String r0 = "click_type"
            java.lang.Integer r4 = java.lang.Integer.valueOf(r26)
            java.lang.String r5 = "trigger Class2 method1"
            java.lang.Object[] r4 = new java.lang.Object[]{r5, r4}
            java.lang.String r5 = "ClickCreativeListener"
            com.bytedance.sdk.component.utils.ySz.Is((java.lang.String) r5, (java.lang.Object[]) r4)
            r4 = -1
            if (r3 == r4) goto L_0x020c
            if (r27 != 0) goto L_0x001e
            goto L_0x020c
        L_0x001e:
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
            com.bytedance.sdk.openadsdk.core.model.feP r5 = r1.eAq
            boolean r5 = com.bytedance.sdk.openadsdk.core.model.SSI.Eq(r5)
            java.lang.String r6 = "click_scence"
            r7 = 1
            if (r5 == 0) goto L_0x0037
            r5 = 3
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r4.put(r6, r5)
            goto L_0x003e
        L_0x0037:
            java.lang.Integer r5 = java.lang.Integer.valueOf(r7)
            r4.put(r6, r5)
        L_0x003e:
            r5 = r27
            com.bytedance.sdk.openadsdk.core.model.Bm r5 = (com.bytedance.sdk.openadsdk.core.model.Bm) r5
            com.bytedance.sdk.openadsdk.core.model.feP r6 = r1.eAq
            boolean r6 = com.bytedance.sdk.openadsdk.core.model.ID.Eq((com.bytedance.sdk.openadsdk.core.model.feP) r6)
            r8 = 0
            if (r6 == 0) goto L_0x006f
            org.json.JSONObject r6 = r5.uQ     // Catch:{ all -> 0x0065 }
            if (r6 == 0) goto L_0x006f
            int r6 = r6.optInt(r0, r8)     // Catch:{ all -> 0x0065 }
            org.json.JSONObject r9 = new org.json.JSONObject     // Catch:{ all -> 0x0065 }
            r9.<init>()     // Catch:{ all -> 0x0065 }
            r9.put(r0, r6)     // Catch:{ all -> 0x0065 }
            java.lang.String r0 = "pag_json_data"
            java.lang.String r6 = r9.toString()     // Catch:{ all -> 0x0065 }
            r4.put(r0, r6)     // Catch:{ all -> 0x0065 }
            goto L_0x006f
        L_0x0065:
            r0 = move-exception
            java.lang.String r0 = r0.toString()
            java.lang.Object[] r6 = new java.lang.Object[r8]
            com.bytedance.sdk.component.utils.ySz.Eq((java.lang.String) r0, (java.lang.Object[]) r6)
        L_0x006f:
            com.bytedance.sdk.openadsdk.core.Da.Da r0 = r1.rJU
            if (r0 == 0) goto L_0x007f
            int r6 = r24.getDynamicShowType()
            r0.EM(r6)
            com.bytedance.sdk.openadsdk.core.Da.Da r0 = r1.rJU
            r0.Is((java.util.Map<java.lang.String, java.lang.Object>) r4)
        L_0x007f:
            com.bytedance.sdk.openadsdk.core.Da.VH r0 = r1.bTR
            if (r0 == 0) goto L_0x008f
            int r6 = r24.getDynamicShowType()
            r0.EM(r6)
            com.bytedance.sdk.openadsdk.core.Da.VH r0 = r1.bTR
            r0.Is((java.util.Map<java.lang.String, java.lang.Object>) r4)
        L_0x008f:
            float r11 = r5.Is
            float r12 = r5.vDE
            float r13 = r5.Eq
            float r14 = r5.EM
            boolean r0 = r5.sWS
            android.util.SparseArray<com.bytedance.sdk.openadsdk.core.vDE.Eq$Is> r4 = r5.Bm
            if (r4 == 0) goto L_0x00a6
            int r6 = r4.size()
            if (r6 != 0) goto L_0x00a4
            goto L_0x00a6
        L_0x00a4:
            r15 = r4
            goto L_0x00a9
        L_0x00a6:
            android.util.SparseArray<com.bytedance.sdk.openadsdk.core.vDE.Eq$Is> r4 = r1.cW
            goto L_0x00a4
        L_0x00a9:
            java.lang.String r4 = r5.PLq
            r6 = 0
            if (r2 != 0) goto L_0x00b0
            r10 = r1
            goto L_0x00b7
        L_0x00b0:
            if (r2 == r1) goto L_0x00b6
            org.json.JSONObject r6 = Is((android.view.View) r25)
        L_0x00b6:
            r10 = r2
        L_0x00b7:
            r5.eAq = r3
            if (r6 == 0) goto L_0x00c1
            org.json.JSONObject r2 = r5.vZ
            if (r2 != 0) goto L_0x00c1
            r5.vZ = r6
        L_0x00c1:
            r2 = 13
            if (r3 == r2) goto L_0x01fb
            switch(r3) {
                case 1: goto L_0x01b8;
                case 2: goto L_0x0171;
                case 3: goto L_0x0159;
                case 4: goto L_0x00e1;
                case 5: goto L_0x00d8;
                case 6: goto L_0x00d4;
                case 7: goto L_0x00ca;
                default: goto L_0x00c8;
            }
        L_0x00c8:
            goto L_0x020c
        L_0x00ca:
            android.content.Context r0 = r1.VH
            com.bytedance.sdk.openadsdk.core.model.feP r2 = r1.eAq
            java.lang.String r3 = r1.nO
            com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity.Is(r0, r2, r3)
            return
        L_0x00d4:
            r24.Is()
            return
        L_0x00d8:
            boolean r0 = r1.Xfp
            r0 = r0 ^ r7
            java.lang.String r2 = "dynamicClick"
            r1.Is((boolean) r0, (java.lang.String) r2)
            return
        L_0x00e1:
            android.widget.FrameLayout r2 = r1.vZ
            if (r2 == 0) goto L_0x00f8
            r22 = 0
            r23 = 0
            r16 = 0
            r18 = 0
            r20 = 0
            r21 = 0
            android.view.MotionEvent r3 = android.view.MotionEvent.obtain(r16, r18, r20, r21, r22, r23)
            r2.dispatchTouchEvent(r3)
        L_0x00f8:
            com.bytedance.sdk.openadsdk.core.model.feP r2 = r1.eAq
            if (r2 == 0) goto L_0x0105
            int r2 = r2.sIi()
            if (r2 != r7) goto L_0x0105
            if (r0 != 0) goto L_0x0105
            return
        L_0x0105:
            com.bytedance.sdk.openadsdk.core.model.feP r2 = r1.eAq
            com.bytedance.sdk.openadsdk.utils.sp.Eq((com.bytedance.sdk.openadsdk.core.model.feP) r2)
            java.lang.String r2 = "embeded_ad"
            java.lang.String r3 = r1.nO
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L_0x013a
            boolean r2 = r24.hi()
            if (r2 == 0) goto L_0x013a
            boolean r2 = r1.Bm
            if (r2 != 0) goto L_0x013a
            com.bytedance.sdk.openadsdk.core.model.feP r2 = r1.eAq
            boolean r2 = com.bytedance.sdk.openadsdk.utils.sp.Eq((com.bytedance.sdk.openadsdk.core.model.feP) r2)
            if (r2 == 0) goto L_0x013a
            com.bytedance.sdk.openadsdk.core.Da.Da r2 = r1.rJU
            if (r2 == 0) goto L_0x014d
            r2.Is(r5)
            com.bytedance.sdk.openadsdk.core.Da.Da r2 = r1.rJU
            r2.Is((java.lang.String) r4)
            com.bytedance.sdk.openadsdk.core.Da.Da r9 = r1.rJU
            r16 = r0
            r9.Is(r10, r11, r12, r13, r14, r15, r16)
            goto L_0x014d
        L_0x013a:
            com.bytedance.sdk.openadsdk.core.Da.VH r2 = r1.bTR
            if (r2 == 0) goto L_0x014d
            r2.Is(r5)
            com.bytedance.sdk.openadsdk.core.Da.VH r2 = r1.bTR
            r2.Is((java.lang.String) r4)
            com.bytedance.sdk.openadsdk.core.Da.VH r9 = r1.bTR
            r16 = r0
            r9.Is(r10, r11, r12, r13, r14, r15, r16)
        L_0x014d:
            com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener r0 = r1.eV
            if (r0 == 0) goto L_0x020c
            boolean r2 = r5.ID
            if (r2 != 0) goto L_0x020c
            r0.onAdClicked()
            return
        L_0x0159:
            com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract r0 = r1.EM
            if (r0 == 0) goto L_0x0161
            r0.show()
            return
        L_0x0161:
            com.bytedance.sdk.openadsdk.Eq.Eq r0 = r1.Eq
            if (r0 == 0) goto L_0x0169
            r0.Is()
            return
        L_0x0169:
            com.bytedance.sdk.openadsdk.core.model.feP r0 = r1.eAq
            java.lang.String r2 = r1.sp
            com.bytedance.sdk.openadsdk.activity.TTDelegateActivity.Is((com.bytedance.sdk.openadsdk.core.model.feP) r0, (java.lang.String) r2)
            return
        L_0x0171:
            int r2 = r5.YWK
            if (r2 <= 0) goto L_0x0178
            com.bytedance.sdk.openadsdk.core.Tf.Is((boolean) r7)
        L_0x0178:
            com.bytedance.sdk.openadsdk.core.Da.Da r2 = r1.rJU
            if (r2 == 0) goto L_0x01a2
            r2.Is(r5)
            com.bytedance.sdk.openadsdk.core.Da.Da r2 = r1.rJU
            r2.Is((java.lang.String) r4)
            com.bytedance.sdk.openadsdk.core.model.feP r2 = r1.eAq
            boolean r2 = com.bytedance.sdk.openadsdk.core.model.ID.Eq((com.bytedance.sdk.openadsdk.core.model.feP) r2)
            if (r2 == 0) goto L_0x019b
            org.json.JSONObject r2 = r5.uQ
            if (r2 == 0) goto L_0x019b
            java.lang.String r3 = "is_ceiling_page"
            boolean r2 = r2.optBoolean(r3, r8)
            com.bytedance.sdk.openadsdk.core.Da.Da r3 = r1.rJU
            r3.EM((boolean) r2)
        L_0x019b:
            com.bytedance.sdk.openadsdk.core.Da.Da r9 = r1.rJU
            r16 = r0
            r9.Is(r10, r11, r12, r13, r14, r15, r16)
        L_0x01a2:
            com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener r0 = r1.eV
            if (r0 == 0) goto L_0x01ad
            boolean r2 = r5.ID
            if (r2 != 0) goto L_0x01ad
            r0.onAdClicked()
        L_0x01ad:
            com.bytedance.sdk.openadsdk.core.Tf.Is((boolean) r8)
            com.bytedance.sdk.openadsdk.core.model.feP r0 = r1.eAq
            r2 = 9
            com.bytedance.sdk.openadsdk.Xfp.vDE.eV.Is((com.bytedance.sdk.openadsdk.core.model.feP) r0, (int) r2)
            return
        L_0x01b8:
            android.widget.FrameLayout r2 = r1.vZ
            if (r2 == 0) goto L_0x01cf
            r22 = 0
            r23 = 0
            r16 = 0
            r18 = 0
            r20 = 0
            r21 = 0
            android.view.MotionEvent r3 = android.view.MotionEvent.obtain(r16, r18, r20, r21, r22, r23)
            r2.dispatchTouchEvent(r3)
        L_0x01cf:
            com.bytedance.sdk.openadsdk.core.model.feP r2 = r1.eAq
            if (r2 == 0) goto L_0x01dc
            int r2 = r2.sIi()
            if (r2 != r7) goto L_0x01dc
            if (r0 != 0) goto L_0x01dc
            return
        L_0x01dc:
            com.bytedance.sdk.openadsdk.core.Da.VH r2 = r1.bTR
            if (r2 == 0) goto L_0x01ef
            r2.Is(r5)
            com.bytedance.sdk.openadsdk.core.Da.VH r2 = r1.bTR
            r2.Is((java.lang.String) r4)
            com.bytedance.sdk.openadsdk.core.Da.VH r9 = r1.bTR
            r16 = r0
            r9.Is(r10, r11, r12, r13, r14, r15, r16)
        L_0x01ef:
            com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener r0 = r1.eV
            if (r0 == 0) goto L_0x020c
            boolean r2 = r5.ID
            if (r2 != 0) goto L_0x020c
            r0.onAdClicked()
            return
        L_0x01fb:
            int r0 = r5.Dv
            if (r0 < 0) goto L_0x020c
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
            java.lang.String r3 = "switch"
            r2.put(r3, r0)     // Catch:{ all -> 0x020c }
            r1.Is((org.json.JSONObject) r2)     // Catch:{ all -> 0x020c }
        L_0x020c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.Da.ySz.Is(android.view.View, int, com.bytedance.sdk.component.adexpress.Eq):void");
    }

    public void bTR(int i) {
        com.bytedance.sdk.component.adexpress.vDE.EM<? extends View> em = this.vW;
        if ((em instanceof com.bytedance.sdk.openadsdk.core.nO.rJU.rJU) && i == 4) {
            ((com.bytedance.sdk.openadsdk.core.nO.rJU.rJU) em).nO();
        }
    }

    public ySz(@NonNull Context context, feP fep, AdSlot adSlot, String str, boolean z, boolean z2) {
        super(context);
        this.nO = str;
        this.VH = context;
        this.eAq = fep;
        this.PLq = adSlot;
        this.Xfp = z;
        this.Vf = z2;
        bTR();
    }

    public static JSONObject Is(View view) {
        try {
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("width", view.getWidth());
            jSONObject.put("height", view.getHeight());
            jSONObject.put("left", iArr[0]);
            jSONObject.put(ViewHierarchyConstants.DIMENSION_TOP_KEY, iArr[1]);
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARNING: type inference failed for: r8v0, types: [com.bytedance.sdk.component.adexpress.vDE.EM, com.bytedance.sdk.component.adexpress.vDE.EM<? extends android.view.View>] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void Is(com.bytedance.sdk.component.adexpress.vDE.EM<? extends android.view.View> r8, com.bytedance.sdk.component.adexpress.vDE.Bm r9) {
        /*
            r7 = this;
            java.util.concurrent.atomic.AtomicBoolean r0 = r7.oGK
            r1 = 1
            r0.set(r1)
            r7.vW = r8
            r8.Eq()
            int r0 = r7.vH
            int r2 = r7.getWindowVisibility()
            if (r0 == r2) goto L_0x0020
            boolean r0 = r7.Da()
            if (r0 == 0) goto L_0x0020
            int r0 = r7.getWindowVisibility()
            r7.rJU(r0)
        L_0x0020:
            int r0 = r8.Eq()
            r2 = 3
            r3 = 0
            if (r0 != r2) goto L_0x0037
            com.bytedance.sdk.openadsdk.core.model.feP r0 = r7.eAq
            if (r0 == 0) goto L_0x0037
            int r0 = r0.SFV()
            if (r0 != r1) goto L_0x0037
            com.bytedance.sdk.openadsdk.core.model.feP r0 = r7.eAq
            r0.bTR((int) r3)
        L_0x0037:
            int r0 = r8.Eq()
            if (r0 == r1) goto L_0x009d
            android.view.View r0 = r8.eV()
            android.view.ViewParent r1 = r0.getParent()
            if (r1 == 0) goto L_0x0050
            android.view.ViewParent r1 = r0.getParent()
            android.view.ViewGroup r1 = (android.view.ViewGroup) r1
            r1.removeView(r0)
        L_0x0050:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1 = r3
        L_0x0056:
            int r2 = r7.getChildCount()
            if (r1 >= r2) goto L_0x0066
            android.view.View r2 = r7.getChildAt(r1)
            r0.add(r2)
            int r1 = r1 + 1
            goto L_0x0056
        L_0x0066:
            int r1 = r0.size()
            if (r3 >= r1) goto L_0x0080
            java.lang.Object r1 = r0.get(r3)
            boolean r1 = r1 instanceof com.bytedance.sdk.component.VH.rJU
            if (r1 == 0) goto L_0x007d
            java.lang.Object r1 = r0.get(r3)
            android.view.View r1 = (android.view.View) r1
            r7.removeView(r1)
        L_0x007d:
            int r3 = r3 + 1
            goto L_0x0066
        L_0x0080:
            com.bytedance.sdk.openadsdk.core.model.feP r0 = r7.eAq
            boolean r0 = com.bytedance.sdk.openadsdk.core.model.ID.Eq((com.bytedance.sdk.openadsdk.core.model.feP) r0)
            if (r0 == 0) goto L_0x0096
            android.view.View r0 = r8.eV()
            android.widget.FrameLayout$LayoutParams r1 = new android.widget.FrameLayout$LayoutParams
            r2 = -1
            r1.<init>(r2, r2)
            r7.addView(r0, r1)
            goto L_0x009d
        L_0x0096:
            android.view.View r0 = r8.eV()
            r7.addView(r0)
        L_0x009d:
            com.bytedance.sdk.openadsdk.core.model.feP r0 = r7.eAq
            if (r0 == 0) goto L_0x00b0
            long r1 = r0.rJU()
            long r3 = r7.zN
            java.lang.String r5 = r7.nO
            int r6 = r8.Eq()
            com.bytedance.sdk.openadsdk.sWS.Eq.Is((long) r1, (long) r3, (java.lang.String) r5, (int) r6)
        L_0x00b0:
            com.bytedance.sdk.component.adexpress.vDE.VH r8 = r7.Lv
            if (r8 == 0) goto L_0x00b9
            com.bytedance.sdk.openadsdk.core.Da.vZ r8 = (com.bytedance.sdk.openadsdk.core.Da.vZ) r8
            r8.PLq()
        L_0x00b9:
            com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener r8 = r7.eV
            if (r8 == 0) goto L_0x00ca
            double r0 = r9.EM()
            float r0 = (float) r0
            double r1 = r9.eV()
            float r1 = (float) r1
            r8.onRenderSuccess(r7, r0, r1)
        L_0x00ca:
            com.bytedance.sdk.component.adexpress.vDE.EM<? extends android.view.View> r8 = r7.vW
            boolean r8 = r8 instanceof com.bytedance.sdk.openadsdk.core.nO.rJU.rJU
            if (r8 == 0) goto L_0x00db
            com.bytedance.sdk.openadsdk.core.model.feP r8 = r7.eAq
            boolean r8 = com.bytedance.sdk.openadsdk.core.model.sWS.Is(r8)
            if (r8 == 0) goto L_0x00db
            r7.Xfp()
        L_0x00db:
            boolean r8 = r7.Is((com.bytedance.sdk.component.adexpress.vDE.Bm) r9)
            if (r8 == 0) goto L_0x00ee
            com.bytedance.sdk.openadsdk.core.model.feP r8 = r7.eAq
            int r9 = r7.getDynamicShowType()
            com.bytedance.sdk.openadsdk.Xfp.vDE.eV$Is r9 = r7.Eq((int) r9)
            com.bytedance.sdk.openadsdk.Xfp.vDE.eV.Is(r7, r8, r9)
        L_0x00ee:
            com.bytedance.sdk.openadsdk.core.Da.HO r8 = r7.Ki
            if (r8 == 0) goto L_0x00f9
            com.bytedance.sdk.openadsdk.core.model.feP r9 = r7.eAq
            java.lang.String r0 = r7.nO
            r8.Is(r9, r0)
        L_0x00f9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.Da.ySz.Is(com.bytedance.sdk.component.adexpress.vDE.EM, com.bytedance.sdk.component.adexpress.vDE.Bm):void");
    }

    public JSONObject Is(JSONObject jSONObject, feP fep) {
        if (!(this.vW instanceof Xfp)) {
            return null;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            int renderEngineCacheType = getRenderEngineCacheType();
            if (fep != null) {
                if (fep.RP() != null) {
                    if (fep.RP().Bm()) {
                        jSONObject.put("engine_version", fep.RP().vZ());
                    }
                }
                if (fep.YOp() != null) {
                    jSONObject.put("engine_version", "v3");
                } else {
                    jSONObject.put("engine_version", "v1");
                }
            }
            jSONObject.put("engine_type", renderEngineCacheType);
        } catch (Exception e) {
            e.getMessage();
        }
        return jSONObject;
    }

    public void Is(com.bytedance.sdk.component.adexpress.vDE.EM em) {
        if (this.Zgl != null) {
            try {
                if (em instanceof com.bytedance.sdk.openadsdk.core.nO.rJU.rJU) {
                    ViewGroup viewGroup = (ViewGroup) ((com.bytedance.sdk.openadsdk.core.nO.rJU.rJU) em).rJU().PLq();
                    this.HO = viewGroup;
                    if (viewGroup != null) {
                        this.Zgl.Is();
                        View vDE2 = this.Zgl.vDE();
                        if (vDE2 != null) {
                            ViewGroup viewGroup2 = (ViewGroup) vDE2.getParent();
                            if (viewGroup2 != null) {
                                viewGroup2.removeView(vDE2);
                            }
                            this.HO.addView(vDE2, new ViewGroup.LayoutParams(-1, -1));
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }
}
