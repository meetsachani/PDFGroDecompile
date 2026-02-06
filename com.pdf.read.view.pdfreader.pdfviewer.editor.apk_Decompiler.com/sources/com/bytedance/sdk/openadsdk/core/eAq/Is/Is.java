package com.bytedance.sdk.openadsdk.core.eAq.Is;

import android.app.Activity;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Looper;
import android.os.Message;
import android.view.SurfaceHolder;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.zN;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.EM.Is.EM;
import com.bytedance.sdk.openadsdk.EM.bTR;
import com.bytedance.sdk.openadsdk.EM.eV.vDE.sWS;
import com.bytedance.sdk.openadsdk.core.PLq.rJU;
import com.bytedance.sdk.openadsdk.core.eAq.EM.Eq;
import com.bytedance.sdk.openadsdk.core.eAq.vDE.eV;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.core.widget.Dv;
import com.bytedance.sdk.openadsdk.rJU.vDE;
import com.bytedance.sdk.openadsdk.utils.sp;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.o0O0OOO.C3788BsUTWEAMAI;
import oOOO0O0O.o0O0OOO.C3789DxDJysLV5r;
import oOOO0O0O.o0O0OOO.C3790HISPj7KHQ7;
import oOOO0O0O.o0O0OOO.C3793cWbN6pumKk;
import oOOO0O0O.o0O0OOO.C3794eyd3OXAZgV;
import oOOO0O0O.o0O0OOO0.eyd3OXAZgV;
import oOOO0O0O.o0O0OOOo.HISPj7KHQ7;
import oOOO0O0O.o0O0Oo0.C3816HISPj7KHQ7;
import oOOO0O0O.o0O0Oo0o.C3818HISPj7KHQ7;
import oOOO0O0O.o0OooO0.C4752HISPj7KHQ7;

public abstract class Is implements C3788BsUTWEAMAI, zN.Is, com.bytedance.sdk.openadsdk.core.eAq.vDE.Is {
    private int Ayh = 1;
    protected boolean Bm = false;
    /* access modifiers changed from: protected */
    @NonNull
    public final feP Da;
    /* access modifiers changed from: protected */
    public boolean DaZ;
    protected boolean Dv = false;
    protected SurfaceHolder EM;
    /* access modifiers changed from: protected */
    public final zN Eq = new zN(Looper.getMainLooper(), this);
    protected boolean HO;
    protected boolean ID = false;
    /* access modifiers changed from: protected */
    public String Is = "TTAD.VideoController";
    protected Runnable JB = new Runnable() {
        public void run() {
            boolean z = Is.this.vZ;
            Is.this.ySz();
        }
    };
    @NonNull
    protected final Context PLq;
    protected final ViewGroup SSI;
    /* access modifiers changed from: protected */
    public long Tf;
    /* access modifiers changed from: protected */
    public long VH = 0;
    private final AtomicBoolean Vf = new AtomicBoolean(false);
    /* access modifiers changed from: protected */
    public vDE Xfp;
    /* access modifiers changed from: protected */
    public boolean YWK;
    private long Zgl = 0;
    /* access modifiers changed from: protected */
    public rJU aW;
    /* access modifiers changed from: protected */
    public eV bTR;
    protected boolean by = false;
    protected final List<Runnable> eAq = new ArrayList();
    protected SurfaceTexture eV;
    /* access modifiers changed from: protected */
    public AtomicBoolean feP = new AtomicBoolean(false);
    protected WeakReference<C3789DxDJysLV5r> hi;
    protected boolean iEF = true;
    private long jT;
    protected long nO = 0;
    /* access modifiers changed from: protected */
    public Eq rJU;
    /* access modifiers changed from: protected */
    public boolean sWS = true;
    private boolean sp = true;
    protected boolean uQ = false;
    protected final int vDE = 100;
    protected long vW;
    protected boolean vZ = false;
    /* access modifiers changed from: protected */
    public AtomicBoolean ySz = new AtomicBoolean(false);
    /* access modifiers changed from: protected */
    public C3794eyd3OXAZgV zN;

    /* renamed from: com.bytedance.sdk.openadsdk.core.eAq.Is.Is$6  reason: invalid class name */
    public static /* synthetic */ class AnonymousClass6 {
        static final /* synthetic */ int[] Is;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|(3:5|6|8)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        static {
            /*
                com.bytedance.sdk.openadsdk.core.widget.Dv$Is[] r0 = com.bytedance.sdk.openadsdk.core.widget.Dv.Is.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                Is = r0
                com.bytedance.sdk.openadsdk.core.widget.Dv$Is r1 = com.bytedance.sdk.openadsdk.core.widget.Dv.Is.PAUSE_VIDEO     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = Is     // Catch:{ NoSuchFieldError -> 0x001d }
                com.bytedance.sdk.openadsdk.core.widget.Dv$Is r1 = com.bytedance.sdk.openadsdk.core.widget.Dv.Is.RELEASE_VIDEO     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = Is     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.bytedance.sdk.openadsdk.core.widget.Dv$Is r1 = com.bytedance.sdk.openadsdk.core.widget.Dv.Is.START_VIDEO     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.eAq.Is.Is.AnonymousClass6.<clinit>():void");
        }
    }

    public Is(Context context, @NonNull feP fep, ViewGroup viewGroup) {
        this.Da = fep;
        this.PLq = context;
        this.SSI = viewGroup;
        this.Is += hashCode();
    }

    private boolean YWK() {
        eV eVVar = this.bTR;
        if (eVVar != null) {
            return eVVar.vZ() instanceof C4752HISPj7KHQ7;
        }
        return false;
    }

    private void Zgl() {
        eV eVVar = this.bTR;
        if (eVVar != null) {
            eVVar.EM(0);
            this.bTR.Is(false, false);
            this.bTR.Eq(false);
            this.bTR.eV();
            this.bTR.bTR();
        }
    }

    public final boolean Bm() {
        return this.DaZ;
    }

    public final int Da() {
        Eq eq = this.rJU;
        if (eq == null) {
            return 0;
        }
        return eq.sWS();
    }

    public boolean DaZ() {
        return this.sp;
    }

    public void Dv() {
        if (!this.eAq.isEmpty()) {
            Iterator it2 = new ArrayList(this.eAq).iterator();
            while (it2.hasNext()) {
                ((Runnable) it2.next()).run();
            }
            this.eAq.clear();
        }
    }

    public abstract /* synthetic */ void EM();

    public void EM(long j) {
        this.Tf = j;
    }

    public abstract /* synthetic */ void Eq();

    public void Eq(long j) {
        this.Zgl = j;
    }

    public boolean HO() {
        return this.sWS;
    }

    public void ID() {
        if (this.rJU != null) {
            if (YWK()) {
                SurfaceTexture surfaceTexture = this.eV;
                if (surfaceTexture != null && surfaceTexture != this.rJU.Dv()) {
                    this.rJU.Is(this.eV);
                    return;
                }
                return;
            }
            SurfaceHolder surfaceHolder = this.EM;
            if (surfaceHolder != null && surfaceHolder != this.rJU.ID()) {
                this.rJU.Is(this.EM);
            }
        }
    }

    public abstract /* synthetic */ void Is();

    public void Is(Message message) {
    }

    public abstract /* synthetic */ void Is(C3793cWbN6pumKk cwbn6pumkk, View view);

    public abstract /* synthetic */ void Is(boolean z, int i);

    public final long JB() {
        return bTR() + rJU();
    }

    public eyd3OXAZgV PLq() {
        return this.rJU;
    }

    public final boolean SSI() {
        Eq eq = this.rJU;
        return eq == null || eq.vDE();
    }

    public int Tf() {
        return this.Ayh;
    }

    public final long VH() {
        Eq eq = this.rJU;
        if (eq == null) {
            return 0;
        }
        return eq.YWK();
    }

    public boolean Xfp() {
        return this.YWK;
    }

    public final void aW() {
        this.by = true;
        sWS.Is is = new sWS.Is();
        is.vDE(rJU());
        is.EM(VH() / ((long) Tf()));
        is.Eq(bTR());
        com.bytedance.sdk.openadsdk.EM.eV.Is.Is.vDE(eAq(), is);
    }

    public final long bTR() {
        Eq eq = this.rJU;
        if (eq == null) {
            return 0;
        }
        return eq.Bm();
    }

    public final void by() {
        this.by = true;
        com.bytedance.sdk.openadsdk.EM.eV.Is.Is.Is(this.Da, (C3816HISPj7KHQ7) this.bTR, (com.bykv.vk.openvk.Is.Is.Is.Eq.Eq) this.Xfp);
    }

    public abstract /* synthetic */ void eV();

    public void eV(boolean z) {
        this.iEF = z;
    }

    /* renamed from: feP */
    public final eV eAq() {
        return this.bTR;
    }

    public final boolean hi() {
        Eq eq = this.rJU;
        return eq != null && eq.rJU();
    }

    public boolean iEF() {
        return this.uQ;
    }

    public final void jT() {
        EM.Is(com.bytedance.sdk.openadsdk.Xfp.Is.Is(this.Da.HZ(), true, this.Da), 5, this.Da.GVh());
    }

    public final int nO() {
        return C3818HISPj7KHQ7.HISPj7KHQ7(this.nO, this.Tf);
    }

    public long rJU() {
        return this.VH;
    }

    public boolean sWS() {
        return true;
    }

    public long uQ() {
        return this.vW;
    }

    public void vDE(long j) {
        this.VH = j;
        this.nO = Math.max(this.nO, j);
    }

    public final void vW() {
        this.by = true;
        sWS.Is is = new sWS.Is();
        is.vDE(rJU());
        is.EM(VH() / ((long) Tf()));
        is.Eq(bTR());
        is.Is(uQ());
        com.bytedance.sdk.openadsdk.EM.eV.Is.Is.Is((C3816HISPj7KHQ7) this.bTR, is);
    }

    public boolean vZ() {
        return this.Bm;
    }

    public void ySz() {
        this.Eq.postAtFrontOfQueue(new Runnable() {
            public void run() {
                Is is = Is.this;
                if (is.rJU != null) {
                    boolean z = is.vZ;
                    Is.this.rJU.nO();
                }
            }
        });
    }

    public final void zN() {
        if (feP.rJU(this.Da) && this.feP.compareAndSet(false, true)) {
            com.bytedance.sdk.openadsdk.uQ.Eq.vDE(new com.bytedance.sdk.openadsdk.uQ.EM() {
                public com.bytedance.sdk.openadsdk.uQ.vDE.Is generatorModel() {
                    com.bytedance.sdk.openadsdk.uQ.vDE.Is is = new com.bytedance.sdk.openadsdk.uQ.vDE.Is();
                    try {
                        is.vDE("video_player");
                        is.EM(sp.Is(Is.this.Da));
                        is.Is(BuildConfig.VERSION_NAME);
                    } catch (Throwable unused) {
                    }
                    return is;
                }
            });
        }
    }

    public final void EM(boolean z) {
        this.sp = z;
    }

    public void Eq(boolean z) {
        this.Dv = z;
    }

    public boolean Is(com.bykv.vk.openvk.Is.Is.Is.Eq.Eq eq) {
        if (!feP.rJU(this.Da)) {
            return false;
        }
        com.bytedance.sdk.openadsdk.uQ.Eq.Is((com.bytedance.sdk.openadsdk.uQ.EM) new com.bytedance.sdk.openadsdk.uQ.EM() {
            public com.bytedance.sdk.openadsdk.uQ.vDE.Is generatorModel() {
                com.bytedance.sdk.openadsdk.uQ.vDE.Is is = new com.bytedance.sdk.openadsdk.uQ.vDE.Is();
                try {
                    is.vDE("video_player");
                    is.EM(sp.Is(Is.this.Da));
                    is.Is(BuildConfig.VERSION_NAME);
                } catch (Throwable unused) {
                }
                return is;
            }
        });
        return false;
    }

    public final void eV(C3793cWbN6pumKk cwbn6pumkk, View view) {
        Is(cwbn6pumkk, view, false);
    }

    public final void EM(C3793cWbN6pumKk cwbn6pumkk, View view) {
        if (this.Dv) {
            Eq(false);
            eV eVVar = this.bTR;
            if (eVVar != null) {
                eVVar.vDE(this.SSI);
            }
            Is(1);
            return;
        }
        Is(true, 3);
    }

    public final void Eq(C3793cWbN6pumKk cwbn6pumkk, View view) {
        eV eVVar = this.bTR;
        if (eVVar != null) {
            eVVar.VH();
        }
        Is(true, 3);
    }

    public final void eV(long j) {
        this.VH = j;
        this.nO = Math.max(this.nO, j);
        eV eVVar = this.bTR;
        if (eVVar != null) {
            eVVar.Is();
        }
        Eq eq = this.rJU;
        if (eq != null) {
            eq.Is(true, this.VH, this.YWK);
        }
    }

    public void vDE(Runnable runnable) {
        this.eAq.add(runnable);
    }

    public void Is(Runnable runnable) {
        if (!this.bTR.HO() || !this.vZ) {
            vDE(runnable);
        } else {
            runnable.run();
        }
    }

    public void vDE(C3793cWbN6pumKk cwbn6pumkk, SurfaceHolder surfaceHolder) {
        this.vZ = false;
        this.EM = null;
        Eq eq = this.rJU;
        if (eq != null) {
            eq.Is(false);
        }
    }

    private boolean Eq(int i) {
        return this.bTR.vDE(i);
    }

    public void Is(C3793cWbN6pumKk cwbn6pumkk, SurfaceHolder surfaceHolder) {
        this.vZ = true;
        this.EM = surfaceHolder;
        Eq eq = this.rJU;
        if (eq != null) {
            eq.Is(surfaceHolder);
            Dv();
        }
    }

    public void vDE(C3793cWbN6pumKk cwbn6pumkk, SurfaceTexture surfaceTexture) {
        this.vZ = false;
        Eq eq = this.rJU;
        if (eq != null) {
            eq.Is(false);
        }
        this.eV = null;
        Dv();
    }

    public void Is(C3793cWbN6pumKk cwbn6pumkk, SurfaceTexture surfaceTexture) {
        this.vZ = true;
        this.eV = surfaceTexture;
        Eq eq = this.rJU;
        if (eq != null) {
            eq.Is(surfaceTexture);
            this.rJU.Is(this.vZ);
        }
        Dv();
    }

    public final void vDE(boolean z) {
        this.Bm = z;
    }

    public void vDE(com.bykv.vk.openvk.Is.Is.Is.Eq.Eq eq) {
        vDE vde = (vDE) eq;
        this.Xfp = vde;
        this.YWK = vde.PLq();
        eq.EM(String.valueOf(this.Da.aqf()));
    }

    public final void vDE(C3793cWbN6pumKk cwbn6pumkk, View view) {
        vDE(cwbn6pumkk, view, false, false);
    }

    public void Is(boolean z) {
        this.sWS = z;
        eV eVVar = this.bTR;
        if (eVVar != null) {
            eVVar.EM(z);
        }
    }

    public final void vDE(C3793cWbN6pumKk cwbn6pumkk, View view, boolean z, boolean z2) {
        Eq(!this.Dv);
        Context context = this.PLq;
        if (context != null && (context instanceof Activity)) {
            if (this.Dv) {
                Is(z ? 8 : 0);
                eV eVVar = this.bTR;
                if (eVVar != null) {
                    eVVar.Is(this.SSI);
                    this.bTR.Eq(false);
                }
            } else {
                Is(1);
                eV eVVar2 = this.bTR;
                if (eVVar2 != null) {
                    eVVar2.vDE(this.SSI);
                    this.bTR.Eq(false);
                }
            }
            WeakReference<C3789DxDJysLV5r> weakReference = this.hi;
            C3789DxDJysLV5r dxDJysLV5r = weakReference != null ? weakReference.get() : null;
            if (dxDJysLV5r != null) {
                dxDJysLV5r.Is(this.Dv);
            }
        }
    }

    public final void Is(final boolean z, String str) {
        this.YWK = z;
        Eq eq = this.rJU;
        if (eq != null) {
            eq.vDE(z);
            com.bytedance.sdk.openadsdk.EM.eV.Is.Is.Is((C3816HISPj7KHQ7) this.bTR, z, str);
        }
        if (this.aW == null) {
            return;
        }
        if (C6887OooO0oo.Wja3o2vx62()) {
            this.aW.Is(z);
        } else {
            this.Eq.post(new Runnable() {
                public void run() {
                    Is.this.aW.Is(z);
                }
            });
        }
    }

    public final void Is(C3789DxDJysLV5r dxDJysLV5r) {
        this.hi = new WeakReference<>(dxDJysLV5r);
    }

    public void Is(C3793cWbN6pumKk cwbn6pumkk, View view, boolean z) {
    }

    public final void Is(int i) {
        Context context = this.PLq;
        if (context != null) {
            boolean z = i == 0 || i == 8;
            if (context instanceof Activity) {
                Activity activity = (Activity) context;
                try {
                    activity.setRequestedOrientation(i);
                } catch (Throwable unused) {
                }
                if (!z) {
                    activity.getWindow().setFlags(1024, 1024);
                } else {
                    activity.getWindow().clearFlags(1024);
                }
            }
        }
    }

    public final void vDE(C3793cWbN6pumKk cwbn6pumkk, int i) {
        eV eVVar = this.bTR;
        if (eVVar != null) {
            eVVar.rJU();
        }
    }

    public final void vDE(bTR btr) {
        this.by = true;
        sWS.Is is = new sWS.Is();
        is.vDE(rJU());
        is.EM(VH() / ((long) Tf()));
        is.Eq(bTR());
        is.EM(Da());
        is.Is(uQ());
        com.bytedance.sdk.openadsdk.EM.eV.Is.Is.vDE(this.bTR, is, btr);
    }

    public final void Is(C3793cWbN6pumKk cwbn6pumkk, View view, boolean z, boolean z2) {
        if (this.sWS) {
            vDE();
        }
        if (z && !this.sWS && !SSI()) {
            this.bTR.vDE(!hi(), false);
            this.bTR.Is(z2, true, false);
        }
        Eq eq = this.rJU;
        if (eq == null || !eq.rJU()) {
            this.bTR.rJU();
            return;
        }
        this.bTR.rJU();
        this.bTR.eV();
    }

    public void vDE(int i) {
        this.Ayh = i;
    }

    public final void vDE() {
        Eq eq = this.rJU;
        if (eq != null) {
            eq.PLq();
        }
        if (!this.HO && this.ySz.get()) {
            vW();
        }
    }

    public final void Is(C3793cWbN6pumKk cwbn6pumkk, int i, boolean z) {
        if (this.PLq != null) {
            long j = this.Tf;
            long j2 = (long) ((((float) (((long) i) * j)) * 1.0f) / 100.0f);
            if (j > 0) {
                this.jT = (long) ((int) j2);
            } else {
                this.jT = 0;
            }
            eV eVVar = this.bTR;
            if (eVVar != null) {
                eVVar.Is(this.jT);
            }
        }
    }

    public final void Is(C3793cWbN6pumKk cwbn6pumkk, int i) {
        if (this.rJU != null) {
            Is(this.jT, Eq(i));
        }
    }

    private void Is(long j, boolean z) {
        if (this.rJU != null) {
            if (z) {
                Zgl();
            }
            this.rJU.Is(j);
        }
    }

    public final void Is(bTR btr) {
        if (this.ySz.compareAndSet(false, true)) {
            this.by = true;
            rJU rju = this.aW;
            if (rju != null) {
                rju.Is(VH(), Xfp());
            }
            sWS.Is is = new sWS.Is();
            is.Is(DaZ());
            is.EM(VH());
            com.bytedance.sdk.openadsdk.EM.eV.Is.Is.Is(uQ.Is(), (C3816HISPj7KHQ7) this.bTR, is, btr);
        }
    }

    public final void Is(HISPj7KHQ7 hISPj7KHQ7) {
        this.by = true;
        sWS.Is is = new sWS.Is();
        is.Eq(bTR());
        is.EM(VH() / ((long) Tf()));
        is.vDE(rJU());
        is.Is(hISPj7KHQ7);
        com.bytedance.sdk.openadsdk.EM.eV.Is.Is.Eq(eAq(), is);
    }

    public final void Is(C3794eyd3OXAZgV eyd3oxazgv) {
        this.zN = eyd3oxazgv;
    }

    public final void Is(Dv.Is is, String str) {
        int i = AnonymousClass6.Is[is.ordinal()];
        if (i == 1) {
            vDE();
        } else if (i == 2) {
            EM();
        } else if (i == 3) {
            Eq();
            this.uQ = false;
            this.ID = true;
        }
    }

    public void Is(C3790HISPj7KHQ7 hISPj7KHQ7) {
    }

    public void Is(long j) {
        this.vW = j;
    }

    public boolean Is(float f) {
        Eq eq = this.rJU;
        if (eq != null) {
            return eq.Is(f);
        }
        return false;
    }

    public void Is(long j, long j2) {
        if (!this.Vf.get() && com.bytedance.sdk.openadsdk.rJU.Is.Is().Eq() && (((double) j) * 1.0d) / ((double) j2) > 0.3d) {
            this.Vf.set(true);
            if (this.Da != null) {
                vDE.Is().Is("videoPercent30", this.Da);
            }
        }
    }
}
