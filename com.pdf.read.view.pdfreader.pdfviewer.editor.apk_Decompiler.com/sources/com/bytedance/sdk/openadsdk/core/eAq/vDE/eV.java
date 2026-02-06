package com.bytedance.sdk.openadsdk.core.eAq.vDE;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Message;
import android.text.TextUtils;
import android.view.SurfaceHolder;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.bytedance.sdk.component.Da.Da;
import com.bytedance.sdk.component.utils.iEF;
import com.bytedance.sdk.component.utils.zN;
import com.bytedance.sdk.openadsdk.EM.Eq;
import com.bytedance.sdk.openadsdk.ID.vDE;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.core.eAq.vDE.rJU;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.nO.EM;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.core.vDE.Is;
import com.bytedance.sdk.openadsdk.core.widget.Dv;
import com.bytedance.sdk.openadsdk.core.widget.ID;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import com.bytedance.sdk.openadsdk.utils.PLq;
import com.bytedance.sdk.openadsdk.utils.YWK;
import com.bytedance.sdk.openadsdk.utils.sp;
import java.lang.ref.WeakReference;
import oOOO0O0O.o0O0OOO.C3788BsUTWEAMAI;
import oOOO0O0O.o0O0OOO.C3791R7N8DF4OVS;
import oOOO0O0O.o0O0OOO.C3793cWbN6pumKk;
import oOOO0O0O.o0O0OOOo.Wja3o2vx62;
import oOOO0O0O.o0OooO0.C4755cWbN6pumKk;
import oOOO0O0O.o0OooO0.C4756eyd3OXAZgV;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

public class eV implements C3793cWbN6pumKk, C4756eyd3OXAZgV, zN.Is, Is.C0087Is, Dv.vDE, ID.Is {
    private final String Ayh;
    TextView Bm;
    ImageView Da;
    feP DaZ;
    int Dv;
    C4755cWbN6pumKk EM;
    ViewGroup Eq;
    boolean HO;
    int ID;
    protected final int Is;
    Is JB;
    ImageView PLq;
    Context SSI;
    Is Tf;
    View VH;
    int Xfp;
    TextView YWK;
    /* access modifiers changed from: private */
    public rJU.Is Zgl;
    boolean aW;
    View bTR;
    C3788BsUTWEAMAI by;
    View eAq;
    ImageView eV;
    boolean feP;
    Dv hi;
    int iEF;
    boolean jT;
    View nO;
    View rJU;
    TextView sWS;
    private long sp;
    int uQ;
    protected final int vDE;
    com.bytedance.sdk.openadsdk.Dv.Is.Is.rJU vW;
    com.bytedance.sdk.openadsdk.core.widget.Is vZ;
    int ySz;
    Is zN;

    public eV(Context context, ViewGroup viewGroup, boolean z, int i, feP fep, C3788BsUTWEAMAI bsUTWEAMAI, boolean z2) {
        this.Is = 228;
        this.vDE = 160;
        this.feP = true;
        this.aW = true;
        this.jT = true;
        this.Ayh = Build.MODEL;
        if (!(this instanceof EM)) {
            this.SSI = uQ.Is().getApplicationContext();
            EM(z2);
            this.Eq = viewGroup;
            this.feP = z;
            this.Xfp = i;
            this.by = bsUTWEAMAI;
            this.DaZ = fep;
            EM(8);
            Is(context, (View) this.Eq);
            EM();
            eAq();
        }
    }

    private boolean DaZ() {
        return feP.eV(this.DaZ) && (!EM.Is(this.DaZ.mKm()) ? this.DaZ.RP() == null : this.DaZ.YOp() == null) && this.DaZ.zcA() == 1;
    }

    public void Bm() {
        if (this.zN != null && this.hi == null) {
            System.currentTimeMillis();
            Dv dv = new Dv();
            this.hi = dv;
            dv.Is(this.SSI, this.Eq);
            this.hi.Is(this.zN, (Dv.vDE) this);
            System.currentTimeMillis();
        }
    }

    public void Da() {
        Ayh.eV(this.rJU);
    }

    public void Dv() {
        try {
            Ayh.Is(this.nO, 8);
            Ayh.Is((View) this.PLq, 8);
            Ayh.Is(this.eAq, 8);
            Ayh.Is((View) this.vZ, 8);
            Ayh.Is((View) this.Bm, 8);
            Ayh.Is((View) this.sWS, 8);
            Ayh.Is((View) this.YWK, 8);
        } catch (Exception unused) {
        }
    }

    public void EM() {
        this.EM.HISPj7KHQ7(this);
        this.eV.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                if (eV.this.YWK()) {
                    TextView textView = eV.this.YWK;
                    if (textView == null || textView.getVisibility() != 0) {
                        eV eVVar = eV.this;
                        eVVar.zN.Is((C3793cWbN6pumKk) eVVar, view);
                    }
                }
            }
        });
    }

    public void Eq(boolean z) {
    }

    public boolean HO() {
        return this.HO;
    }

    public void ID() {
        Ayh.Is((View) this.Eq, 0);
        C4755cWbN6pumKk cwbn6pumkk = this.EM;
        if (cwbn6pumkk != null) {
            Ayh.Is(cwbn6pumkk.getView(), 0);
        }
    }

    public void Is(int i) {
    }

    public void PLq() {
        Is(true, false);
    }

    public void VH() {
        EM(8);
        if (Xfp()) {
            this.EM.setVisibility(8);
        }
        ImageView imageView = this.Da;
        if (imageView != null) {
            imageView.setImageDrawable((Drawable) null);
        }
        EM(8);
        Ayh.Is(this.nO, 8);
        Ayh.Is((View) this.PLq, 8);
        Ayh.Is(this.eAq, 8);
        Ayh.Is((View) this.vZ, 8);
        Ayh.Is((View) this.Bm, 8);
        Ayh.Is((View) this.sWS, 8);
        Dv dv = this.hi;
        if (dv != null) {
            dv.Is(true);
        }
    }

    public boolean Xfp() {
        return (this.Xfp & 4) != 4 || this.feP;
    }

    public boolean YWK() {
        return this.zN != null;
    }

    public void bTR() {
        feP fep;
        Ayh.rJU(this.rJU);
        Ayh.rJU(this.bTR);
        if (!(this.Da == null || (fep = this.DaZ) == null || fep.Zs() == null || this.DaZ.Zs().OooOOo() == null)) {
            Ayh.rJU((View) this.Da);
            vDE.Is().Is(this.DaZ.Zs().OooOOo(), this.DaZ.Zs().SJowARcXwM(), this.DaZ.Zs().OooOo(), this.Da, this.DaZ);
        }
        if (this.eV.getVisibility() == 0) {
            Ayh.Is((View) this.eV, 8);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x003b  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x005a  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0060  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0092  */
    /* JADX WARNING: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void eAq() {
        /*
            r9 = this;
            boolean r0 = r9.aW
            if (r0 == 0) goto L_0x0007
            java.lang.String r0 = "embeded_ad"
            goto L_0x0009
        L_0x0007:
            java.lang.String r0 = "embeded_ad_landingpage"
        L_0x0009:
            com.bytedance.sdk.openadsdk.core.model.feP r1 = r9.DaZ
            boolean r1 = r1.hD()
            r2 = 1
            if (r1 == 0) goto L_0x0018
            java.lang.String r0 = "rewarded_video"
            r1 = 7
        L_0x0015:
            r7 = r0
            r8 = r1
            goto L_0x0032
        L_0x0018:
            com.bytedance.sdk.openadsdk.core.model.feP r1 = r9.DaZ
            boolean r1 = r1.FDC()
            if (r1 == 0) goto L_0x0024
            java.lang.String r0 = "fullscreen_interstitial_ad"
            r1 = 5
            goto L_0x0015
        L_0x0024:
            com.bytedance.sdk.openadsdk.core.model.feP r1 = r9.DaZ
            boolean r1 = r1.ly()
            if (r1 == 0) goto L_0x0030
            java.lang.String r0 = "banner_ad"
            r1 = 2
            goto L_0x0015
        L_0x0030:
            r7 = r0
            r8 = r2
        L_0x0032:
            com.bytedance.sdk.openadsdk.core.model.feP r0 = r9.DaZ
            int r0 = r0.tm()
            r1 = 4
            if (r0 != r1) goto L_0x0043
            android.content.Context r0 = r9.SSI
            com.bytedance.sdk.openadsdk.Dv.Is.Is.rJU r0 = com.bytedance.sdk.openadsdk.Dv.Is.Is.bTR.Is(r0, r7)
            r9.vW = r0
        L_0x0043:
            com.bytedance.sdk.openadsdk.core.vDE.Is r0 = new com.bytedance.sdk.openadsdk.core.vDE.Is
            android.content.Context r1 = r9.SSI
            com.bytedance.sdk.openadsdk.core.model.feP r3 = r9.DaZ
            r0.<init>(r1, r3, r7, r8)
            r9.Tf = r0
            r0.Is((com.bytedance.sdk.openadsdk.core.vDE.Is.C0087Is) r9)
            com.bytedance.sdk.openadsdk.core.vDE.Is r0 = r9.Tf
            r0.vDE((boolean) r2)
            boolean r0 = r9.aW
            if (r0 == 0) goto L_0x0060
            com.bytedance.sdk.openadsdk.core.vDE.Is r0 = r9.Tf
            r0.Is((boolean) r2)
            goto L_0x006b
        L_0x0060:
            com.bytedance.sdk.openadsdk.core.vDE.Is r0 = r9.Tf
            r1 = 0
            r0.Is((boolean) r1)
            com.bytedance.sdk.openadsdk.core.vDE.Is r0 = r9.Tf
            r0.Eq(r2)
        L_0x006b:
            com.bytedance.sdk.openadsdk.core.vDE.Is r0 = r9.Tf
            oOOO0O0O.o0O0OOO.BsUTWEAMAI r1 = r9.by
            r0.Is((oOOO0O0O.o0O0OOO.C3788BsUTWEAMAI) r1)
            com.bytedance.sdk.openadsdk.core.vDE.Is r0 = r9.Tf
            r0.eV(r2)
            com.bytedance.sdk.openadsdk.core.vDE.Is r0 = r9.Tf
            com.bytedance.sdk.openadsdk.core.eAq.vDE.eV$1 r1 = new com.bytedance.sdk.openadsdk.core.eAq.vDE.eV$1
            r1.<init>()
            r0.Is((com.bytedance.sdk.openadsdk.core.vDE.vDE.Is) r1)
            com.bytedance.sdk.openadsdk.Dv.Is.Is.rJU r0 = r9.vW
            if (r0 == 0) goto L_0x008c
            com.bytedance.sdk.openadsdk.core.vDE.Is r1 = r9.Tf
            if (r1 == 0) goto L_0x008c
            r1.Is((com.bytedance.sdk.openadsdk.Dv.Is.Is.rJU) r0)
        L_0x008c:
            boolean r0 = r9.DaZ()
            if (r0 == 0) goto L_0x00cd
            com.bytedance.sdk.openadsdk.core.eAq.vDE.eV$2 r0 = new com.bytedance.sdk.openadsdk.core.eAq.vDE.eV$2
            android.content.Context r5 = r9.SSI
            com.bytedance.sdk.openadsdk.core.model.feP r6 = r9.DaZ
            r3 = r0
            r4 = r9
            r3.<init>(r5, r6, r7, r8)
            r9.JB = r0
            com.bytedance.sdk.openadsdk.core.eAq.vDE.eV$3 r1 = new com.bytedance.sdk.openadsdk.core.eAq.vDE.eV$3
            r1.<init>()
            r0.Is((com.bytedance.sdk.openadsdk.core.vDE.vDE.Is) r1)
            com.bytedance.sdk.openadsdk.core.vDE.Is r0 = r9.JB
            r0.vDE((boolean) r2)
            com.bytedance.sdk.openadsdk.core.vDE.Is r0 = r9.JB
            boolean r1 = r9.aW
            r0.Is((boolean) r1)
            com.bytedance.sdk.openadsdk.core.vDE.Is r0 = r9.JB
            oOOO0O0O.o0O0OOO.BsUTWEAMAI r1 = r9.by
            r0.Is((oOOO0O0O.o0O0OOO.C3788BsUTWEAMAI) r1)
            com.bytedance.sdk.openadsdk.core.vDE.Is r0 = r9.JB
            r0.eV(r2)
            com.bytedance.sdk.openadsdk.Dv.Is.Is.rJU r0 = r9.vW
            if (r0 == 0) goto L_0x00c8
            com.bytedance.sdk.openadsdk.core.vDE.Is r1 = r9.JB
            r1.Is((com.bytedance.sdk.openadsdk.Dv.Is.Is.rJU) r0)
        L_0x00c8:
            com.bytedance.sdk.openadsdk.core.vDE.Is r0 = r9.JB
            r0.Is((com.bytedance.sdk.openadsdk.core.vDE.Is.C0087Is) r9)
        L_0x00cd:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.eAq.vDE.eV.eAq():void");
    }

    public void eV() {
    }

    public boolean feP() {
        return this.feP;
    }

    public long getVideoProgress() {
        if (this.sp <= 0) {
            feP fep = this.DaZ;
            if (!(fep == null || fep.Zs() == null)) {
                this.sp = (long) (this.DaZ.Zs().OooOo00() * 1000.0d);
            }
            C3788BsUTWEAMAI bsUTWEAMAI = this.by;
            if (bsUTWEAMAI != null) {
                this.sp = bsUTWEAMAI.VH();
            }
        }
        return this.sp;
    }

    public boolean iEF() {
        Dv dv = this.hi;
        return dv != null && dv.Is();
    }

    public boolean nO() {
        return false;
    }

    public void rJU() {
    }

    public void sWS() {
        Dv dv = this.hi;
        if (dv != null) {
            dv.Is(false);
        }
    }

    public void uQ() {
        Ayh.rJU(this.rJU);
        Ayh.rJU(this.bTR);
        if (this.eV.getVisibility() == 0) {
            Ayh.Is((View) this.eV, 8);
        }
    }

    public void vDE(@Nullable ViewGroup viewGroup) {
    }

    public C4755cWbN6pumKk vZ() {
        return this.EM;
    }

    public void ySz() {
        ImageView imageView = this.PLq;
        if (imageView != null) {
            imageView.setImageBitmap((Bitmap) null);
        }
        com.bytedance.sdk.openadsdk.core.widget.Is is = this.vZ;
        if (is != null) {
            is.setImageBitmap((Bitmap) null);
        }
    }

    private int eV(int i) {
        if (this.Dv <= 0 || this.ySz <= 0) {
            return 0;
        }
        int vDE2 = Ayh.vDE(this.SSI, 228.0f);
        int vDE3 = Ayh.vDE(this.SSI, 160.0f);
        int i2 = (int) (((float) this.ySz) * ((((float) i) * 1.0f) / ((float) this.Dv)));
        if (i2 > vDE2) {
            return vDE2;
        }
        return i2 < vDE3 ? vDE3 : i2;
    }

    private void rJU(int i) {
        Ayh.Is(this.eAq, i);
    }

    public void Eq(int i) {
        Ayh.Is((View) this.Eq, 0);
        C4755cWbN6pumKk cwbn6pumkk = this.EM;
        if (cwbn6pumkk != null) {
            cwbn6pumkk.setVisibility(i);
        }
    }

    public void Is(long j) {
    }

    public void vDE(boolean z) {
    }

    public void EM(boolean z) {
        this.aW = z;
        if (z) {
            Is is = this.Tf;
            if (is != null) {
                is.Is(true);
            }
            Is is2 = this.JB;
            if (is2 != null) {
                is2.Is(true);
                return;
            }
            return;
        }
        Is is3 = this.Tf;
        if (is3 != null) {
            is3.Is(false);
        }
        Is is4 = this.JB;
        if (is4 != null) {
            is4.Is(false);
        }
    }

    public void Is(long j, long j2) {
    }

    public boolean vDE(int i) {
        return false;
    }

    public void Is(Message message) {
    }

    public void vDE(boolean z, boolean z2) {
        ImageView imageView = this.eV;
        if (imageView == null) {
            return;
        }
        if (z) {
            imageView.setImageDrawable(PLq.Is(this.SSI, "tt_play_movebar_textpage"));
        } else {
            imageView.setImageDrawable(PLq.Is(this.SSI, "tt_stop_movebar_textpage"));
        }
    }

    public void Eq(int i, int i2) {
        this.Dv = i;
        this.ySz = i2;
    }

    public void Is(View view, boolean z) {
    }

    public void Is(@Nullable ViewGroup viewGroup) {
    }

    public void Eq(@Nullable ViewGroup viewGroup) {
        if (viewGroup != null) {
            if (this.Eq.getParent() == null) {
                viewGroup.addView(this.Eq);
            }
            EM(0);
        }
    }

    public void Is(String str) {
    }

    public void vDE(int i, int i2) {
        ViewGroup.LayoutParams layoutParams = this.Eq.getLayoutParams();
        if (layoutParams != null) {
            if (i == -1 || i == -2 || i > 0) {
                layoutParams.width = i;
            }
            if (i2 == -1 || i2 == -2 || i2 > 0) {
                layoutParams.height = i2;
            }
            this.Eq.setLayoutParams(layoutParams);
        }
    }

    public View Eq() {
        return this.Eq;
    }

    public void Is(rJU.Is is) {
        this.Zgl = is;
    }

    public void vDE() {
        Ayh.eV(this.rJU);
        Ayh.eV(this.bTR);
        ImageView imageView = this.Da;
        if (imageView != null) {
            Ayh.eV((View) imageView);
        }
    }

    public void EM(int i) {
        this.iEF = i;
        Ayh.Is((View) this.Eq, i);
    }

    public void Is(PAGNativeAd pAGNativeAd) {
        Is is = this.Tf;
        if (is != null) {
            is.Is(pAGNativeAd);
        }
        Is is2 = this.JB;
        if (is2 != null) {
            is2.Is(pAGNativeAd);
        }
    }

    public void vDE(SurfaceHolder surfaceHolder) {
        if (surfaceHolder == this.EM.getHolder()) {
            this.HO = false;
            if (YWK()) {
                this.zN.vDE((C3793cWbN6pumKk) this, surfaceHolder);
            }
        }
    }

    /* JADX WARNING: type inference failed for: r4v18, types: [android.view.TextureView] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void Is(android.content.Context r4, android.view.View r5) {
        /*
            r3 = this;
            java.lang.System.currentTimeMillis()
            com.bytedance.sdk.openadsdk.core.model.feP r4 = r3.DaZ
            if (r4 == 0) goto L_0x001f
            boolean r4 = r4.rFS()
            if (r4 != 0) goto L_0x0015
            com.bytedance.sdk.openadsdk.core.model.feP r4 = r3.DaZ
            boolean r4 = r4.ly()
            if (r4 == 0) goto L_0x001f
        L_0x0015:
            com.bytedance.sdk.openadsdk.core.settings.rJU r4 = com.bytedance.sdk.openadsdk.core.settings.vZ.eC()
            boolean r4 = r4.RP()
            if (r4 == 0) goto L_0x0025
        L_0x001f:
            if (r5 == 0) goto L_0x0025
            r4 = 1
            r5.setKeepScreenOn(r4)
        L_0x0025:
            oOOO0O0O.o0O0OOO.BsUTWEAMAI r4 = r3.by
            if (r4 == 0) goto L_0x0038
            boolean r4 = r4.sWS()
            if (r4 == 0) goto L_0x0038
            oOOO0O0O.o0OooO0.HISPj7KHQ7 r4 = new oOOO0O0O.o0OooO0.HISPj7KHQ7
            android.content.Context r0 = r3.SSI
            r1 = 0
            r4.<init>(r0, r1)
            goto L_0x003f
        L_0x0038:
            oOOO0O0O.o0OooO0.Wja3o2vx62 r4 = new oOOO0O0O.o0OooO0.Wja3o2vx62
            android.content.Context r0 = r3.SSI
            r4.<init>(r0)
        L_0x003f:
            boolean r0 = r5 instanceof android.widget.RelativeLayout
            if (r0 == 0) goto L_0x0051
            r0 = -2
            r1 = 13
            android.widget.RelativeLayout$LayoutParams r0 = oOOO0O0O.o00oO0o.C3038OoooO.BsUTWEAMAI(r0, r0, r1)
            r1 = r5
            android.widget.RelativeLayout r1 = (android.widget.RelativeLayout) r1
            r2 = 0
            r1.addView(r4, r2, r0)
        L_0x0051:
            r0 = 8
            com.bytedance.sdk.openadsdk.utils.Ayh.Is((android.view.View) r4, (int) r0)
            r3.EM = r4
            int r4 = com.bytedance.sdk.openadsdk.utils.YWK.Kc
            android.view.View r4 = r5.findViewById(r4)
            android.widget.ImageView r4 = (android.widget.ImageView) r4
            r3.eV = r4
            int r4 = com.bytedance.sdk.openadsdk.utils.YWK.rmy
            android.view.View r4 = r5.findViewById(r4)
            r3.rJU = r4
            int r4 = com.bytedance.sdk.openadsdk.utils.YWK.zA
            android.view.View r4 = r5.findViewById(r4)
            r3.bTR = r4
            int r4 = com.bytedance.sdk.openadsdk.utils.YWK.sBS
            android.view.View r4 = r5.findViewById(r4)
            android.widget.ImageView r4 = (android.widget.ImageView) r4
            r3.Da = r4
            int r4 = com.bytedance.sdk.openadsdk.utils.YWK.tm
            android.view.View r4 = r5.findViewById(r4)
            r3.VH = r4
            java.lang.System.currentTimeMillis()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.eAq.vDE.eV.Is(android.content.Context, android.view.View):void");
    }

    public eV(Context context, ViewGroup viewGroup, boolean z, int i, feP fep, C3788BsUTWEAMAI bsUTWEAMAI) {
        this(context, viewGroup, z, i, fep, bsUTWEAMAI, true);
    }

    public void Is(View view, Context context) {
        View view2;
        if (view != null && context != null && (view2 = this.VH) != null && view2.getParent() != null && this.nO == null) {
            this.nO = this.VH;
            this.PLq = (ImageView) view.findViewById(YWK.wt);
            this.eAq = view.findViewById(YWK.nr);
            this.vZ = (com.bytedance.sdk.openadsdk.core.widget.Is) view.findViewById(YWK.Ki);
            this.Bm = (TextView) view.findViewById(YWK.oGK);
            this.sWS = (TextView) view.findViewById(YWK.qE);
            this.YWK = (TextView) view.findViewById(YWK.OD);
        }
    }

    public boolean Is(int i, Wja3o2vx62 wja3o2vx62, boolean z) {
        Dv dv = this.hi;
        return dv == null || dv.Is(i, wja3o2vx62, z);
    }

    public void Is(C3791R7N8DF4OVS r7n8df4ovs) {
        if (r7n8df4ovs instanceof Is) {
            this.zN = (Is) r7n8df4ovs;
            Bm();
        }
    }

    public void Is(int i, int i2) {
        if (i == -1) {
            i = Ayh.Eq(this.SSI);
        }
        if (i > 0) {
            this.uQ = i;
            if (feP() || nO() || (this.Xfp & 8) == 8) {
                this.ID = i2;
            } else {
                this.ID = eV(i);
            }
            vDE(this.uQ, this.ID);
        }
    }

    public void Is() {
        Is(false, this.feP);
        Dv();
    }

    public void Is(boolean z) {
        this.jT = z;
    }

    public void Is(final feP fep, WeakReference<Context> weakReference, boolean z) {
        String str;
        feP fep2;
        feP fep3;
        if (fep != null) {
            Is(false, this.feP);
            Is((View) this.Eq, uQ.Is());
            View view = this.nO;
            if (view != null) {
                Ayh.Is(view, 0);
            }
            ImageView imageView = this.PLq;
            if (imageView != null) {
                Ayh.Is((View) imageView, 0);
            }
            Ayh.Is(this.eAq, 0);
            if (!(this.PLq == null || (fep3 = this.DaZ) == null || fep3.Zs() == null || this.DaZ.Zs().OooOOo() == null)) {
                vDE.Is().Is(this.DaZ.Zs().OooOOo(), this.DaZ.Zs().SJowARcXwM(), this.DaZ.Zs().OooOo(), this.PLq, fep);
            }
            if (!TextUtils.isEmpty(fep.ob())) {
                str = fep.ob();
            } else if (!TextUtils.isEmpty(fep.qw())) {
                str = fep.qw();
            } else if (!TextUtils.isEmpty(fep.Io())) {
                str = fep.Io();
            } else {
                str = "";
            }
            if (this.vZ != null && (fep2 = this.DaZ) != null && fep2.Kc() != null && this.DaZ.Kc().Is() != null) {
                Ayh.Is((View) this.vZ, 0);
                Ayh.Is((View) this.Bm, 4);
                feP fep4 = this.DaZ;
                if (fep4 == null || !fep4.sZy()) {
                    vDE.Is().Is(this.DaZ.Kc(), (ImageView) this.vZ, fep);
                } else {
                    com.bytedance.sdk.openadsdk.VH.EM.Is(this.DaZ.Kc()).Eq(1).Is((com.bytedance.sdk.component.eV.YWK) new com.bytedance.sdk.openadsdk.VH.vDE(fep, this.DaZ.Kc().Is(), new com.bytedance.sdk.component.eV.YWK() {
                        public void Is(com.bytedance.sdk.component.eV.PLq pLq) {
                            Object vDE2 = pLq.vDE();
                            if (vDE2 != null) {
                                if (vDE2 instanceof Bitmap) {
                                    com.bytedance.sdk.openadsdk.core.widget.Is is = eV.this.vZ;
                                    if (is != null) {
                                        is.setImageBitmap((Bitmap) vDE2);
                                    }
                                } else if ((vDE2 instanceof Drawable) && eV.this.vZ != null) {
                                    if (vDE2 instanceof AnimatedImageDrawable) {
                                        ((AnimatedImageDrawable) vDE2).start();
                                    }
                                    eV.this.vZ.setImageDrawable((Drawable) vDE2);
                                }
                                Eq.vDE(eV.this.DaZ, eV.this.DaZ != null ? sp.Eq(fep.WE()) : null, "load_vast_icon_success", (JSONObject) null);
                            }
                        }

                        public void Is(int i, String str, @Nullable Throwable th) {
                            eV.this.Is(i, str, fep);
                        }
                    }));
                    if (!(this.DaZ.LCB() == null || this.DaZ.LCB().vDE() == null)) {
                        this.DaZ.LCB().vDE().vDE(0);
                    }
                }
                feP fep5 = this.DaZ;
                if (fep5 != null && fep5.sZy()) {
                    try {
                        this.vZ.setTag(570425345, "VAST_ICON");
                    } catch (Throwable unused) {
                    }
                }
                feP fep6 = this.DaZ;
                if (!(fep6 == null || fep6.LCB() == null || this.DaZ.LCB().vDE() == null)) {
                    final com.bytedance.sdk.openadsdk.core.PLq.vDE vDE2 = this.DaZ.LCB().vDE();
                    com.bytedance.sdk.openadsdk.core.widget.Is is = this.vZ;
                    if (is != null) {
                        is.post(new Runnable() {
                            public void run() {
                                com.bytedance.sdk.openadsdk.core.PLq.vDE vde;
                                com.bytedance.sdk.openadsdk.core.widget.Is is = eV.this.vZ;
                                if (is != null && is.isShown() && (vde = vDE2) != null) {
                                    vde.vDE(eV.this.getVideoProgress());
                                }
                            }
                        });
                    }
                }
                if (DaZ()) {
                    this.vZ.setOnClickListener(this.JB);
                    this.vZ.setOnTouchListener(this.JB);
                } else {
                    this.vZ.setOnClickListener(this.Tf);
                    this.vZ.setOnTouchListener(this.Tf);
                }
            } else if (!TextUtils.isEmpty(str)) {
                Ayh.Is((View) this.vZ, 4);
                Ayh.Is((View) this.Bm, 0);
                TextView textView = this.Bm;
                if (textView != null) {
                    textView.setText(str.substring(0, 1));
                    if (DaZ()) {
                        this.Bm.setOnClickListener(this.JB);
                        this.Bm.setOnTouchListener(this.JB);
                    } else {
                        this.Bm.setOnClickListener(this.Tf);
                        this.Bm.setOnTouchListener(this.Tf);
                    }
                }
            }
            if (this.sWS != null && !TextUtils.isEmpty(str)) {
                this.sWS.setText(str);
                this.sWS.setTag(570425345, "VAST_TITLE");
            }
            Ayh.Is((View) this.sWS, 0);
            Ayh.Is((View) this.YWK, 0);
            String tXw = fep.tXw();
            if (TextUtils.isEmpty(tXw)) {
                int tm = fep.tm();
                if (!(tm == 2 || tm == 3)) {
                    if (tm == 4) {
                        tXw = iEF.Is(this.SSI, "tt_video_download_apk");
                    } else if (tm == 5) {
                        tXw = iEF.Is(this.SSI, "tt_video_dial_phone");
                    } else if (tm != 8) {
                        tXw = iEF.Is(this.SSI, "tt_video_mobile_go_detail");
                    }
                }
                tXw = iEF.Is(this.SSI, "tt_video_mobile_go_detail");
            }
            TextView textView2 = this.YWK;
            if (textView2 != null) {
                textView2.setText(tXw);
                this.YWK.setOnClickListener(this.Tf);
                this.YWK.setOnTouchListener(this.Tf);
            }
            if (!this.jT) {
                rJU(4);
            }
        }
    }

    /* access modifiers changed from: private */
    public void Is(int i, String str, feP fep) {
        final int i2 = i;
        final String str2 = str;
        final feP fep2 = fep;
        Eq.Is((Da) new Da("load_vast_icon_fail") {
            public void run() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("error_code", i2);
                    jSONObject.put("description", i2 + ":" + str2);
                    jSONObject.put("url", eV.this.DaZ.Kc().Is());
                } catch (Throwable unused) {
                }
                Eq.vDE(eV.this.DaZ, eV.this.DaZ != null ? sp.Eq(fep2.WE()) : null, "load_vast_icon_fail", jSONObject);
            }
        });
    }

    public void Is(SurfaceHolder surfaceHolder) {
        if (surfaceHolder == this.EM.getHolder()) {
            this.HO = true;
            if (YWK()) {
                this.zN.Is((C3793cWbN6pumKk) this, surfaceHolder);
            }
        }
    }

    public void Is(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        if (surfaceHolder == this.EM.getHolder()) {
            YWK();
        }
    }

    public void Is(SurfaceTexture surfaceTexture, int i, int i2) {
        this.HO = true;
        if (YWK()) {
            this.zN.Is((C3793cWbN6pumKk) this, surfaceTexture);
        }
    }

    public boolean Is(SurfaceTexture surfaceTexture) {
        this.HO = false;
        if (!YWK()) {
            return true;
        }
        this.zN.vDE((C3793cWbN6pumKk) this, surfaceTexture);
        return true;
    }

    public void Is(boolean z, boolean z2, boolean z3) {
        Ayh.Is((View) this.eV, (!z || this.rJU.getVisibility() == 0) ? 8 : 0);
    }

    public void Is(boolean z, boolean z2) {
        Ayh.Is((View) this.eV, 8);
    }

    public void Is(Drawable drawable) {
        ViewGroup viewGroup = this.Eq;
        if (viewGroup != null) {
            viewGroup.setBackgroundDrawable(drawable);
        }
    }
}
