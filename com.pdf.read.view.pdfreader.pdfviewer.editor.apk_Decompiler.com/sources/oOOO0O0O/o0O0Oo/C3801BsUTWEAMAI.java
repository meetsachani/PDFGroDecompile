package oOOO0O0O.o0O0Oo;

import android.graphics.SurfaceTexture;
import android.media.PlaybackParams;
import android.os.SystemClock;
import android.util.SparseIntArray;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.bykv.vk.openvk.Is.Is.Is.Eq.Eq;
import com.bytedance.sdk.component.Da.Is.Is;
import com.bytedance.sdk.component.Da.VH;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.component.utils.zN;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.io.File;
import java.io.FileInputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.OooOO0o.R7N8DF4OVS;
import oOOO0O0O.o0O0OOO0.HISPj7KHQ7;
import oOOO0O0O.o0O0OOO0.Wja3o2vx62;
import oOOO0O0O.o0O0OOO0.eyd3OXAZgV;
import org.json.JSONObject;

/* renamed from: oOOO0O0O.o0O0Oo.BsUTWEAMAI  reason: case insensitive filesystem */
public abstract class C3801BsUTWEAMAI implements eyd3OXAZgV, C3811R7N8DF4OVS, C3814cWbN6pumKk, C3812SJowARcXwM, C3810OyIbF7L6XB, C3804OooO00o, C3805OooO0O0, C3806OooO0OO, zN.Is {
    private static final SparseIntArray Is = new SparseIntArray();
    private boolean Ayh;
    /* access modifiers changed from: private */
    public volatile int Bm;
    private int Da;
    private int DaZ;
    /* access modifiers changed from: private */
    public long Dv;
    private final C3802DxDJysLV5r EM;
    /* access modifiers changed from: private */
    public final List<WeakReference<Wja3o2vx62>> Eq = new CopyOnWriteArrayList();
    private long HO;
    /* access modifiers changed from: private */
    public long ID;
    private Surface JB;
    /* access modifiers changed from: private */
    public boolean PLq;
    /* access modifiers changed from: private */
    public String SSI;
    private AtomicBoolean Tf;
    private boolean VH;
    private final Runnable Vf;
    private ArrayList<Runnable> Xfp;
    /* access modifiers changed from: private */
    public zN YWK;
    private long Zgl;
    /* access modifiers changed from: private */
    public boolean aW;
    /* access modifiers changed from: private */
    public int bTR;
    /* access modifiers changed from: private */
    public volatile int by;
    private boolean eAq;
    private SurfaceTexture eV;
    private long feP;
    private boolean hi;
    private boolean iEF;
    /* access modifiers changed from: private */
    public volatile boolean jT;
    /* access modifiers changed from: private */
    public volatile C3807OooO0Oo nO;
    private SurfaceHolder rJU;
    /* access modifiers changed from: private */
    public long sWS;
    private long sp;
    /* access modifiers changed from: private */
    public boolean uQ;
    private final boolean vDE = false;
    private CountDownLatch vW;
    private boolean vZ;
    /* access modifiers changed from: private */
    public long ySz;
    private Eq zN;

    public C3801BsUTWEAMAI() {
        com.bytedance.sdk.openadsdk.core.eAq.EM.Eq eq = (com.bytedance.sdk.openadsdk.core.eAq.EM.Eq) this;
        this.EM = new C3802DxDJysLV5r(eq);
        this.bTR = 0;
        this.Da = 3;
        this.VH = false;
        this.nO = null;
        this.PLq = false;
        this.Bm = 201;
        this.sWS = -1;
        this.uQ = false;
        this.ID = 0;
        this.Dv = Long.MIN_VALUE;
        this.ySz = 0;
        this.feP = 0;
        this.HO = 0;
        this.DaZ = 0;
        this.SSI = "0";
        this.zN = null;
        this.aW = false;
        this.vW = new CountDownLatch(1);
        this.by = 200;
        this.Tf = new AtomicBoolean(false);
        this.JB = null;
        this.Zgl = 0;
        this.sp = 0;
        this.Ayh = false;
        this.Vf = new C3803HISPj7KHQ7(eq, 5);
        this.DaZ = 0;
        zN Is2 = Is.Is().Is((zN.Is) this, VH.THREAD_NAME_PRE.concat("SSMediaPlayerWrapper"));
        this.YWK = Is2;
        this.Ayh = true;
        if (Is2 != null) {
            Is2.post(new C3803HISPj7KHQ7(this, 0));
        }
    }

    public static void nO(C3801BsUTWEAMAI bsUTWEAMAI) {
        zN zNVar = bsUTWEAMAI.YWK;
        if (zNVar != null) {
            zNVar.post(new C3803HISPj7KHQ7(bsUTWEAMAI, 0));
        }
    }

    public long Bm() {
        if (this.uQ) {
            long j = this.ySz;
            if (j > 0) {
                return this.ID + j;
            }
        }
        return this.ID;
    }

    public final void BsUTWEAMAI() {
        zN zNVar = this.YWK;
        if (zNVar != null && zNVar.getLooper() != null) {
            try {
                this.YWK.post(new C3803HISPj7KHQ7(this, 6));
            } catch (Throwable unused) {
            }
        }
    }

    public SurfaceTexture Dv() {
        return this.eV;
    }

    public final void DxDJysLV5r() {
        this.VH = true;
        long elapsedRealtime = SystemClock.elapsedRealtime() - this.HO;
        for (WeakReference next : this.Eq) {
            if (!(next == null || next.get() == null)) {
                ((Wja3o2vx62) next.get()).Is((eyd3OXAZgV) this, elapsedRealtime);
            }
        }
    }

    public final void HISPj7KHQ7(Eq eq, File file) {
        if (eq.Is()) {
            try {
                String Wja3o2vx62 = oOOO0O0O.oOOO0OO0.Wja3o2vx62.Wja3o2vx62(file);
                if (eq.uQ().equals(Wja3o2vx62)) {
                    Wja3o2vx62(file);
                    return;
                }
                JSONObject Eq2 = eq.Eq();
                boolean vDE2 = eq.vDE();
                if (Eq2 != null) {
                    Eq2.put("file_hash", eq.uQ());
                    Eq2.put("file_real_hash", Wja3o2vx62);
                    Eq2.put("is_change_play_type", vDE2 ? 1 : 0);
                    Eq2.put("error_real_code", Sdk$SDKError.Reason.ASSET_FAILED_TO_DELETE_VALUE);
                    Eq2.put("error_real_msg", "md5_not_match");
                }
                if (vDE2) {
                    boolean delete = file.delete();
                    if (Eq2 != null) {
                        Eq2.put("delete_cache_file", delete ? 1 : 0);
                    }
                    if (delete) {
                        eq.YWK();
                        ((C3809OooO0oO) this.nO).OooOOOO(eq);
                        eq.YWK();
                        return;
                    }
                }
                Wja3o2vx62(file);
            } catch (Throwable unused) {
            }
        } else {
            Wja3o2vx62(file);
        }
    }

    public SurfaceHolder ID() {
        return this.rJU;
    }

    public final void OooO00o(Runnable runnable) {
        if (runnable != null && !Da()) {
            if (!this.vZ) {
                runnable.run();
            } else {
                eyd3OXAZgV(runnable);
            }
        }
    }

    public final void OyIbF7L6XB(long j) {
        this.EM.Wja3o2vx62(j);
        if (this.hi) {
            OooO00o(this.EM);
            return;
        }
        Eq eq = this.zN;
        if (eq == null || !eq.bTR()) {
            eyd3OXAZgV(this.EM);
        } else {
            OooO00o(this.EM);
        }
    }

    public final void R7N8DF4OVS() {
        ArrayList<Runnable> arrayList = this.Xfp;
        if (arrayList != null && !arrayList.isEmpty() && !this.eAq) {
            this.eAq = true;
            Iterator it2 = new ArrayList(this.Xfp).iterator();
            while (it2.hasNext()) {
                ((Runnable) it2.next()).run();
            }
            this.Xfp.clear();
            this.eAq = false;
        }
    }

    public final void SJowARcXwM(int i) {
        if (i == 701) {
            this.Zgl = SystemClock.elapsedRealtime();
            this.bTR++;
            for (WeakReference next : this.Eq) {
                if (!(next == null || next.get() == null)) {
                    ((Wja3o2vx62) next.get()).Is(this, Integer.MAX_VALUE, 0, 0);
                }
            }
        } else if (i == 702) {
            if (this.Zgl > 0) {
                this.sp = (SystemClock.elapsedRealtime() - this.Zgl) + this.sp;
                this.Zgl = 0;
            }
            for (WeakReference next2 : this.Eq) {
                if (!(next2 == null || next2.get() == null)) {
                    ((Wja3o2vx62) next2.get()).Is((eyd3OXAZgV) this, Integer.MAX_VALUE);
                }
            }
        } else if (this.Ayh && i == 3) {
            R7N8DF4OVS();
            DxDJysLV5r();
            vDE(this.aW);
        }
    }

    public final void Wja3o2vx62(File file) {
        file.getAbsolutePath();
        try {
            if (HISPj7KHQ7.Wja3o2vx62()) {
                FileInputStream fileInputStream = new FileInputStream(file.getAbsolutePath());
                ((C3809OooO0oO) this.nO).OooOOOo(fileInputStream.getFD());
                fileInputStream.close();
                return;
            }
            ((C3809OooO0oO) this.nO).OooOOo0(file.getAbsolutePath());
        } catch (Throwable unused) {
        }
    }

    public long YWK() {
        long j = this.feP;
        if (j != 0) {
            return j;
        }
        if (this.Bm == 206 || this.Bm == 207) {
            try {
                this.feP = ((C3809OooO0oO) this.nO).OooOOoo();
            } catch (Throwable unused) {
            }
        }
        return this.feP;
    }

    public final void cWbN6pumKk() {
        if (this.nO != null) {
            try {
                ((C3809OooO0oO) this.nO).OooOoo();
            } catch (Throwable unused) {
            }
            ((C3808OooO0o0) this.nO).OooO0O0((C3806OooO0OO) null);
            ((C3808OooO0o0) this.nO).SJowARcXwM((C3810OyIbF7L6XB) null);
            ((C3808OooO0o0) this.nO).cWbN6pumKk((C3812SJowARcXwM) null);
            ((C3808OooO0o0) this.nO).BsUTWEAMAI((C3811R7N8DF4OVS) null);
            ((C3808OooO0o0) this.nO).R7N8DF4OVS((C3814cWbN6pumKk) null);
            ((C3808OooO0o0) this.nO).OyIbF7L6XB((C3804OooO00o) null);
            ((C3808OooO0o0) this.nO).OooO00o((C3805OooO0O0) null);
            try {
                ((C3809OooO0oO) this.nO).OooOo0O();
            } catch (Throwable unused2) {
            }
        }
    }

    public void eAq() {
        if (!Da()) {
            this.vZ = true;
            ArrayList<Runnable> arrayList = this.Xfp;
            if (arrayList != null && !arrayList.isEmpty()) {
                this.Xfp.clear();
            }
            zN zNVar = this.YWK;
            if (zNVar != null) {
                try {
                    zNVar.removeCallbacksAndMessages((Object) null);
                    if (this.nO != null) {
                        this.YWK.sendEmptyMessage(103);
                    }
                    BsUTWEAMAI();
                } catch (Throwable unused) {
                    BsUTWEAMAI();
                }
            }
        }
    }

    public final void eyd3OXAZgV(Runnable runnable) {
        try {
            if (this.Xfp == null) {
                this.Xfp = new ArrayList<>();
            }
            this.Xfp.add(runnable);
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public int sWS() {
        return this.bTR;
    }

    public long uQ() {
        if (Da()) {
            return 0;
        }
        if (this.Bm == 206 || this.Bm == 207) {
            try {
                return ((C3809OooO0oO) this.nO).OooOo();
            } catch (Throwable unused) {
            }
        }
        return 0;
    }

    public boolean vZ() {
        return this.Bm == 205;
    }

    public boolean Da() {
        return this.vZ;
    }

    public void PLq() {
        zN zNVar;
        Eq eq;
        Eq eq2;
        if (!Da() && (zNVar = this.YWK) != null) {
            zNVar.removeMessages(100);
            this.jT = true;
            if (!this.Ayh) {
                if (this.iEF || ((eq2 = this.zN) != null && eq2.bTR())) {
                    zN zNVar2 = this.YWK;
                    if (zNVar2 != null) {
                        zNVar2.sendEmptyMessage(101);
                        return;
                    }
                    return;
                }
                eyd3OXAZgV(new C3803HISPj7KHQ7(this, 2));
            } else if (this.VH || ((eq = this.zN) != null && eq.bTR())) {
                zN zNVar3 = this.YWK;
                if (zNVar3 != null) {
                    zNVar3.sendEmptyMessage(101);
                }
            } else {
                eyd3OXAZgV(new C3803HISPj7KHQ7(this, 3));
            }
        }
    }

    public void VH() {
        if (!Da() && this.nO != null) {
            this.Tf.set(true);
            if (this.Bm != 206) {
                this.ID = 0;
                this.bTR = 0;
                this.ySz = 0;
                this.uQ = false;
                this.Dv = Long.MIN_VALUE;
                this.jT = false;
                this.EM.HISPj7KHQ7();
                OyIbF7L6XB(0);
                zN zNVar = this.YWK;
                if (zNVar != null) {
                    zNVar.removeCallbacks(this.Vf);
                    this.YWK.postDelayed(this.Vf, (long) this.by);
                }
            }
            this.vW.countDown();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:4:0x000a, code lost:
        r0 = r2.YWK;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean bTR() {
        /*
            r2 = this;
            int r0 = r2.Bm
            r1 = 207(0xcf, float:2.9E-43)
            if (r0 == r1) goto L_0x000a
            boolean r0 = r2.jT
            if (r0 == 0) goto L_0x0018
        L_0x000a:
            com.bytedance.sdk.component.utils.zN r0 = r2.YWK
            if (r0 == 0) goto L_0x0018
            r1 = 100
            boolean r0 = r0.hasMessages(r1)
            if (r0 != 0) goto L_0x0018
            r0 = 1
            return r0
        L_0x0018:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0O0Oo.C3801BsUTWEAMAI.bTR():boolean");
    }

    public int eV() {
        if (this.nO == null || Da()) {
            return 0;
        }
        return ((C3809OooO0oO) this.nO).OooOoO();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0006, code lost:
        r0 = r2.YWK;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean rJU() {
        /*
            r2 = this;
            int r0 = r2.Bm
            r1 = 206(0xce, float:2.89E-43)
            if (r0 == r1) goto L_0x0012
            com.bytedance.sdk.component.utils.zN r0 = r2.YWK
            if (r0 == 0) goto L_0x0018
            r1 = 100
            boolean r0 = r0.hasMessages(r1)
            if (r0 == 0) goto L_0x0018
        L_0x0012:
            boolean r0 = r2.jT
            if (r0 != 0) goto L_0x0018
            r0 = 1
            return r0
        L_0x0018:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0O0Oo.C3801BsUTWEAMAI.rJU():boolean");
    }

    public void nO() {
        if (!Da() && this.YWK != null) {
            this.Tf.set(true);
            this.YWK.post(new C3803HISPj7KHQ7(this, 1));
        }
    }

    public int EM() {
        if (this.nO == null || Da()) {
            return 0;
        }
        return ((C3809OooO0oO) this.nO).OooO0oO();
    }

    public boolean Eq() {
        return vZ() || rJU() || bTR();
    }

    public boolean vDE() {
        return this.Bm == 209;
    }

    public void Eq(C3807OooO0Oo oooO0Oo) {
        for (WeakReference next : this.Eq) {
            if (!(next == null || next.get() == null)) {
                ((Wja3o2vx62) next.get()).Is((eyd3OXAZgV) this, true);
            }
        }
    }

    public boolean vDE(C3807OooO0Oo oooO0Oo, int i, int i2) {
        if (this.nO != oooO0Oo) {
            return false;
        }
        if (i2 == -1004) {
            oOOO0O0O.o0O0OOOo.HISPj7KHQ7 hISPj7KHQ7 = new oOOO0O0O.o0O0OOOo.HISPj7KHQ7(i, i2);
            for (WeakReference next : this.Eq) {
                if (!(next == null || next.get() == null)) {
                    ((Wja3o2vx62) next.get()).Is((eyd3OXAZgV) this, hISPj7KHQ7);
                }
            }
        }
        SJowARcXwM(i);
        return false;
    }

    public static void Is(C3801BsUTWEAMAI bsUTWEAMAI, long j, long j2) {
        for (WeakReference next : bsUTWEAMAI.Eq) {
            if (!(next == null || next.get() == null)) {
                ((Wja3o2vx62) next.get()).Is((eyd3OXAZgV) bsUTWEAMAI, j, j2);
            }
        }
    }

    /* JADX WARNING: type inference failed for: r0v12, types: [oOOO0O0O.o0O0OOO0.DxDJysLV5r, java.lang.Object] */
    public void vDE(C3807OooO0Oo oooO0Oo) {
        if (!Da()) {
            this.Bm = 205;
            try {
                Eq eq = this.zN;
                if (eq != null) {
                    float sWS2 = eq.sWS();
                    if (sWS2 > 0.0f) {
                        ? obj = new Object();
                        obj.Wja3o2vx62(sWS2);
                        ((C3809OooO0oO) this.nO).OooOOo(obj);
                    }
                }
            } catch (Throwable unused) {
            }
            if (this.YWK != null) {
                if (this.jT) {
                    zN zNVar = this.YWK;
                    if (zNVar != null) {
                        zNVar.post(new C3803HISPj7KHQ7(this, 7));
                    }
                } else {
                    zN zNVar2 = this.YWK;
                    zNVar2.sendMessage(zNVar2.obtainMessage(100, -1, -1));
                }
            }
            Is.delete(this.DaZ);
            boolean z = this.Ayh;
            boolean z2 = this.iEF;
            if (!z && !z2) {
                DxDJysLV5r();
                this.iEF = true;
            }
            for (WeakReference next : this.Eq) {
                if (!(next == null || next.get() == null)) {
                    ((Wja3o2vx62) next.get()).vDE(this);
                }
            }
        }
    }

    public void Is(boolean z) {
        if (!Da()) {
            this.hi = z;
            if (this.nO != null) {
                ((C3808OooO0o0) this.nO).HISPj7KHQ7 = z;
                return;
            }
            zN zNVar = this.YWK;
            if (zNVar != null) {
                zNVar.post(new C3815eyd3OXAZgV(this, z, 1));
            }
        }
    }

    public void Is(boolean z, long j, boolean z2) {
        if (!Da()) {
            zN zNVar = this.YWK;
            if (zNVar != null) {
                zNVar.post(new C3803HISPj7KHQ7(this, 0));
            }
            this.aW = z2;
            this.Tf.set(true);
            this.jT = false;
            vDE(z2);
            if (z) {
                this.sWS = j;
                OooO00o(new C3803HISPj7KHQ7(this, 4));
            } else {
                OyIbF7L6XB(j);
            }
            zN zNVar2 = this.YWK;
            if (zNVar2 != null) {
                zNVar2.removeCallbacks(this.Vf);
                this.YWK.postDelayed(this.Vf, (long) this.by);
            }
            this.vW.countDown();
        }
    }

    public void vDE(boolean z) {
        zN zNVar;
        if (!Da() && (zNVar = this.YWK) != null) {
            zNVar.post(new C3815eyd3OXAZgV(this, z, 0));
        }
    }

    public void Is(long j) {
        if (!Da()) {
            if (this.Bm == 207 || this.Bm == 206 || this.Bm == 209) {
                OooO00o(new C3813Wja3o2vx62((Object) this, j, 0));
            }
        }
    }

    public void vDE(int i) {
        this.Da = i;
    }

    public boolean Is() {
        return this.VH;
    }

    public void Is(SurfaceTexture surfaceTexture) {
        if (!Da()) {
            this.eV = surfaceTexture;
            Is(true);
            OooO00o(new R7N8DF4OVS(this, 21, surfaceTexture, false));
        }
    }

    public void Is(SurfaceHolder surfaceHolder) {
        if (!Da()) {
            this.rJU = surfaceHolder;
            Is(true);
            OooO00o(new R7N8DF4OVS(this, 22, surfaceHolder, false));
        }
    }

    public void Is(Eq eq) {
        if (!Da()) {
            this.zN = eq;
            if (eq != null) {
                this.Ayh = this.Ayh && !eq.bTR();
            }
            OooO00o(new R7N8DF4OVS(this, 23, eq, false));
        }
    }

    /* JADX WARNING: Unknown top exception splitter block from list: {B:47:0x0121=Splitter:B:47:0x0121, B:72:0x0181=Splitter:B:72:0x0181, B:11:0x0079=Splitter:B:11:0x0079, B:41:0x010a=Splitter:B:41:0x010a, B:29:0x00db=Splitter:B:29:0x00db, B:98:0x020f=Splitter:B:98:0x020f} */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void Is(android.os.Message r17) {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            int r2 = r0.Bm
            int r3 = r1.what
            oOOO0O0O.o0O0Oo.OooO0Oo r4 = r0.nO
            if (r4 == 0) goto L_0x023e
            int r4 = r1.what
            r5 = -9223372036854775808
            r7 = 0
            r8 = 0
            r11 = 202(0xca, float:2.83E-43)
            r12 = 203(0xcb, float:2.84E-43)
            r13 = 201(0xc9, float:2.82E-43)
            r14 = 1
            r10 = 207(0xcf, float:2.9E-43)
            switch(r4) {
                case 100: goto L_0x01b0;
                case 101: goto L_0x0160;
                case 102: goto L_0x0155;
                case 103: goto L_0x012a;
                case 104: goto L_0x0117;
                case 105: goto L_0x00ee;
                case 106: goto L_0x00cb;
                case 107: goto L_0x0067;
                case 108: goto L_0x0020;
                case 109: goto L_0x0020;
                case 110: goto L_0x0049;
                case 111: goto L_0x0022;
                default: goto L_0x0020;
            }
        L_0x0020:
            goto L_0x023e
        L_0x0022:
            java.lang.Object r1 = r1.obj     // Catch:{ all -> 0x023e }
            android.graphics.SurfaceTexture r1 = (android.graphics.SurfaceTexture) r1     // Catch:{ all -> 0x023e }
            android.view.Surface r2 = new android.view.Surface     // Catch:{ all -> 0x023e }
            r2.<init>(r1)     // Catch:{ all -> 0x023e }
            r0.JB = r2     // Catch:{ all -> 0x023e }
            oOOO0O0O.o0O0Oo.OooO0Oo r1 = r0.nO     // Catch:{ all -> 0x023e }
            android.view.Surface r2 = r0.JB     // Catch:{ all -> 0x023e }
            oOOO0O0O.o0O0Oo.OooO0oO r1 = (oOOO0O0O.o0O0Oo.C3809OooO0oO) r1     // Catch:{ all -> 0x023e }
            r1.OooOOO0(r2)     // Catch:{ all -> 0x023e }
            oOOO0O0O.o0O0Oo.OooO0Oo r1 = r0.nO     // Catch:{ all -> 0x023e }
            oOOO0O0O.o0O0Oo.OooO0oO r1 = (oOOO0O0O.o0O0Oo.C3809OooO0oO) r1     // Catch:{ all -> 0x023e }
            r1.OooOoo0()     // Catch:{ all -> 0x023e }
            java.util.concurrent.CountDownLatch r1 = r0.vW     // Catch:{ all -> 0x023e }
            java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.SECONDS     // Catch:{ all -> 0x023e }
            r1.await(r14, r2)     // Catch:{ all -> 0x023e }
            r16.R7N8DF4OVS()     // Catch:{ all -> 0x023e }
            goto L_0x023e
        L_0x0049:
            java.lang.Object r1 = r1.obj     // Catch:{ all -> 0x023e }
            android.view.SurfaceHolder r1 = (android.view.SurfaceHolder) r1     // Catch:{ all -> 0x023e }
            oOOO0O0O.o0O0Oo.OooO0Oo r2 = r0.nO     // Catch:{ all -> 0x023e }
            oOOO0O0O.o0O0Oo.OooO0oO r2 = (oOOO0O0O.o0O0Oo.C3809OooO0oO) r2     // Catch:{ all -> 0x023e }
            r2.OooOOO(r1)     // Catch:{ all -> 0x023e }
            oOOO0O0O.o0O0Oo.OooO0Oo r1 = r0.nO     // Catch:{ all -> 0x023e }
            oOOO0O0O.o0O0Oo.OooO0oO r1 = (oOOO0O0O.o0O0Oo.C3809OooO0oO) r1     // Catch:{ all -> 0x023e }
            r1.OooOoo0()     // Catch:{ all -> 0x023e }
            java.util.concurrent.CountDownLatch r1 = r0.vW     // Catch:{ all -> 0x023e }
            java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.SECONDS     // Catch:{ all -> 0x023e }
            r1.await(r14, r2)     // Catch:{ all -> 0x023e }
            r16.R7N8DF4OVS()     // Catch:{ all -> 0x023e }
            goto L_0x023e
        L_0x0067:
            r0.ID = r8
            r0.bTR = r7
            r0.ySz = r8
            r0.uQ = r7
            r0.Dv = r5
            int r4 = r0.Bm
            if (r4 == r13) goto L_0x0079
            int r4 = r0.Bm
            if (r4 != r12) goto L_0x01c1
        L_0x0079:
            java.lang.Object r1 = r1.obj     // Catch:{ all -> 0x023e }
            com.bykv.vk.openvk.Is.Is.Is.Eq.Eq r1 = (com.bykv.vk.openvk.Is.Is.Is.Eq.Eq) r1     // Catch:{ all -> 0x023e }
            java.lang.String r2 = r1.eV()     // Catch:{ all -> 0x023e }
            boolean r2 = android.text.TextUtils.isEmpty(r2)     // Catch:{ all -> 0x023e }
            if (r2 == 0) goto L_0x008e
            java.lang.String r2 = oOOO0O0O.o0O0OOO0.HISPj7KHQ7.OyIbF7L6XB()     // Catch:{ all -> 0x023e }
            r1.Is((java.lang.String) r2)     // Catch:{ all -> 0x023e }
        L_0x008e:
            boolean r2 = r1.DaZ()     // Catch:{ all -> 0x023e }
            if (r2 == 0) goto L_0x00a3
            oOOO0O0O.o0O0Oo.OooO0Oo r2 = r0.nO     // Catch:{ all -> 0x023e }
            java.lang.String r3 = r1.YWK()     // Catch:{ all -> 0x023e }
            oOOO0O0O.o0O0Oo.OooO0oO r2 = (oOOO0O0O.o0O0Oo.C3809OooO0oO) r2     // Catch:{ all -> 0x023e }
            r2.OooOOo0(r3)     // Catch:{ all -> 0x023e }
            r1.YWK()     // Catch:{ all -> 0x023e }
            goto L_0x00c7
        L_0x00a3:
            java.io.File r2 = new java.io.File     // Catch:{ all -> 0x023e }
            java.lang.String r3 = r1.eV()     // Catch:{ all -> 0x023e }
            java.lang.String r4 = r1.uQ()     // Catch:{ all -> 0x023e }
            r2.<init>(r3, r4)     // Catch:{ all -> 0x023e }
            boolean r3 = r2.exists()     // Catch:{ all -> 0x023e }
            if (r3 == 0) goto L_0x00ba
            r0.HISPj7KHQ7(r1, r2)     // Catch:{ all -> 0x023e }
            goto L_0x00c7
        L_0x00ba:
            r1.YWK()     // Catch:{ all -> 0x023e }
            oOOO0O0O.o0O0Oo.OooO0Oo r2 = r0.nO     // Catch:{ all -> 0x023e }
            oOOO0O0O.o0O0Oo.OooO0oO r2 = (oOOO0O0O.o0O0Oo.C3809OooO0oO) r2     // Catch:{ all -> 0x023e }
            r2.OooOOOO(r1)     // Catch:{ all -> 0x023e }
            r1.YWK()     // Catch:{ all -> 0x023e }
        L_0x00c7:
            r0.Bm = r11     // Catch:{ all -> 0x023e }
            goto L_0x023e
        L_0x00cb:
            int r4 = r0.Bm
            r5 = 206(0xce, float:2.89E-43)
            if (r4 == r5) goto L_0x00db
            int r4 = r0.Bm
            if (r4 == r10) goto L_0x00db
            int r4 = r0.Bm
            r5 = 209(0xd1, float:2.93E-43)
            if (r4 != r5) goto L_0x01c1
        L_0x00db:
            oOOO0O0O.o0O0Oo.OooO0Oo r2 = r0.nO     // Catch:{ all -> 0x023e }
            java.lang.Object r1 = r1.obj     // Catch:{ all -> 0x023e }
            java.lang.Long r1 = (java.lang.Long) r1     // Catch:{ all -> 0x023e }
            long r3 = r1.longValue()     // Catch:{ all -> 0x023e }
            int r1 = r0.Da     // Catch:{ all -> 0x023e }
            oOOO0O0O.o0O0Oo.OooO0oO r2 = (oOOO0O0O.o0O0Oo.C3809OooO0oO) r2     // Catch:{ all -> 0x023e }
            r2.OooOO0o(r3, r1)     // Catch:{ all -> 0x023e }
            goto L_0x023e
        L_0x00ee:
            int r1 = r0.Bm
            r4 = 205(0xcd, float:2.87E-43)
            if (r1 == r4) goto L_0x010a
            int r1 = r0.Bm
            r4 = 206(0xce, float:2.89E-43)
            if (r1 == r4) goto L_0x010a
            int r1 = r0.Bm
            r4 = 208(0xd0, float:2.91E-43)
            if (r1 == r4) goto L_0x010a
            int r1 = r0.Bm
            if (r1 == r10) goto L_0x010a
            int r1 = r0.Bm
            r4 = 209(0xd1, float:2.93E-43)
            if (r1 != r4) goto L_0x01c1
        L_0x010a:
            oOOO0O0O.o0O0Oo.OooO0Oo r1 = r0.nO     // Catch:{ all -> 0x023e }
            oOOO0O0O.o0O0Oo.OooO0oO r1 = (oOOO0O0O.o0O0Oo.C3809OooO0oO) r1     // Catch:{ all -> 0x023e }
            r1.OooOo0()     // Catch:{ all -> 0x023e }
            r1 = 208(0xd0, float:2.91E-43)
            r0.Bm = r1     // Catch:{ all -> 0x023e }
            goto L_0x023e
        L_0x0117:
            int r1 = r0.Bm
            if (r1 == r11) goto L_0x0121
            int r1 = r0.Bm
            r4 = 208(0xd0, float:2.91E-43)
            if (r1 != r4) goto L_0x01c1
        L_0x0121:
            oOOO0O0O.o0O0Oo.OooO0Oo r1 = r0.nO     // Catch:{ all -> 0x023e }
            oOOO0O0O.o0O0Oo.OooO0oO r1 = (oOOO0O0O.o0O0Oo.C3809OooO0oO) r1     // Catch:{ all -> 0x023e }
            r1.OooOo00()     // Catch:{ all -> 0x023e }
            goto L_0x023e
        L_0x012a:
            r16.cWbN6pumKk()     // Catch:{ all -> 0x012d }
        L_0x012d:
            java.util.List<java.lang.ref.WeakReference<oOOO0O0O.o0O0OOO0.Wja3o2vx62>> r1 = r0.Eq
            java.util.Iterator r1 = r1.iterator()
        L_0x0133:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L_0x0151
            java.lang.Object r2 = r1.next()
            java.lang.ref.WeakReference r2 = (java.lang.ref.WeakReference) r2
            if (r2 == 0) goto L_0x0133
            java.lang.Object r3 = r2.get()
            if (r3 == 0) goto L_0x0133
            java.lang.Object r2 = r2.get()
            oOOO0O0O.o0O0OOO0.Wja3o2vx62 r2 = (oOOO0O0O.o0O0OOO0.Wja3o2vx62) r2
            r2.Eq(r0)
            goto L_0x0133
        L_0x0151:
            r0.Bm = r12
            goto L_0x023e
        L_0x0155:
            oOOO0O0O.o0O0Oo.OooO0Oo r1 = r0.nO     // Catch:{ all -> 0x023e }
            oOOO0O0O.o0O0Oo.OooO0oO r1 = (oOOO0O0O.o0O0Oo.C3809OooO0oO) r1     // Catch:{ all -> 0x023e }
            r1.OooOoo()     // Catch:{ all -> 0x023e }
            r0.Bm = r13     // Catch:{ all -> 0x023e }
            goto L_0x023e
        L_0x0160:
            boolean r1 = r0.uQ
            if (r1 == 0) goto L_0x016b
            long r11 = r0.ID
            long r13 = r0.ySz
            long r11 = r11 + r13
            r0.ID = r11
        L_0x016b:
            r0.uQ = r7
            r0.ySz = r8
            r0.Dv = r5
            int r1 = r0.Bm
            r4 = 206(0xce, float:2.89E-43)
            if (r1 == r4) goto L_0x0181
            int r1 = r0.Bm
            if (r1 == r10) goto L_0x0181
            int r1 = r0.Bm
            r4 = 209(0xd1, float:2.93E-43)
            if (r1 != r4) goto L_0x01c1
        L_0x0181:
            oOOO0O0O.o0O0Oo.OooO0Oo r1 = r0.nO     // Catch:{ all -> 0x023e }
            oOOO0O0O.o0O0Oo.OooO0oO r1 = (oOOO0O0O.o0O0Oo.C3809OooO0oO) r1     // Catch:{ all -> 0x023e }
            r1.OooO0oo()     // Catch:{ all -> 0x023e }
            r0.Bm = r10     // Catch:{ all -> 0x023e }
            r0.jT = r7     // Catch:{ all -> 0x023e }
            java.util.List<java.lang.ref.WeakReference<oOOO0O0O.o0O0OOO0.Wja3o2vx62>> r1 = r0.Eq     // Catch:{ all -> 0x023e }
            java.util.Iterator r1 = r1.iterator()     // Catch:{ all -> 0x023e }
        L_0x0192:
            boolean r2 = r1.hasNext()     // Catch:{ all -> 0x023e }
            if (r2 == 0) goto L_0x023e
            java.lang.Object r2 = r1.next()     // Catch:{ all -> 0x023e }
            java.lang.ref.WeakReference r2 = (java.lang.ref.WeakReference) r2     // Catch:{ all -> 0x023e }
            if (r2 == 0) goto L_0x0192
            java.lang.Object r3 = r2.get()     // Catch:{ all -> 0x023e }
            if (r3 == 0) goto L_0x0192
            java.lang.Object r2 = r2.get()     // Catch:{ all -> 0x023e }
            oOOO0O0O.o0O0OOO0.Wja3o2vx62 r2 = (oOOO0O0O.o0O0OOO0.Wja3o2vx62) r2     // Catch:{ all -> 0x023e }
            r2.EM(r0)     // Catch:{ all -> 0x023e }
            goto L_0x0192
        L_0x01b0:
            int r1 = r0.Bm
            r4 = 205(0xcd, float:2.87E-43)
            if (r1 == r4) goto L_0x020f
            int r1 = r0.Bm
            if (r1 == r10) goto L_0x020f
            int r1 = r0.Bm
            r4 = 209(0xd1, float:2.93E-43)
            if (r1 != r4) goto L_0x01c1
            goto L_0x020f
        L_0x01c1:
            r1 = 200(0xc8, float:2.8E-43)
            r0.Bm = r1
            boolean r1 = r0.PLq
            if (r1 != 0) goto L_0x023e
            oOOO0O0O.o0O0OOOo.HISPj7KHQ7 r1 = new oOOO0O0O.o0O0OOOo.HISPj7KHQ7
            r4 = 308(0x134, float:4.32E-43)
            r1.<init>(r4, r3)
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r2)
            java.lang.String r2 = ","
            r4.append(r2)
            r4.append(r3)
            java.lang.String r2 = r4.toString()
            r1.eyd3OXAZgV(r2)
            java.util.List<java.lang.ref.WeakReference<oOOO0O0O.o0O0OOO0.Wja3o2vx62>> r2 = r0.Eq
            java.util.Iterator r2 = r2.iterator()
        L_0x01ed:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x020b
            java.lang.Object r3 = r2.next()
            java.lang.ref.WeakReference r3 = (java.lang.ref.WeakReference) r3
            if (r3 == 0) goto L_0x01ed
            java.lang.Object r4 = r3.get()
            if (r4 == 0) goto L_0x01ed
            java.lang.Object r3 = r3.get()
            oOOO0O0O.o0O0OOO0.Wja3o2vx62 r3 = (oOOO0O0O.o0O0OOO0.Wja3o2vx62) r3
            r3.Is((oOOO0O0O.o0O0OOO0.eyd3OXAZgV) r0, (oOOO0O0O.o0O0OOOo.HISPj7KHQ7) r1)
            goto L_0x01ed
        L_0x020b:
            r1 = 1
            r0.PLq = r1
            goto L_0x023e
        L_0x020f:
            oOOO0O0O.o0O0Oo.OooO0Oo r1 = r0.nO     // Catch:{ all -> 0x023e }
            oOOO0O0O.o0O0Oo.OooO0oO r1 = (oOOO0O0O.o0O0Oo.C3809OooO0oO) r1     // Catch:{ all -> 0x023e }
            r1.OooOoO0()     // Catch:{ all -> 0x023e }
            long r1 = android.os.SystemClock.elapsedRealtime()     // Catch:{ all -> 0x023e }
            r0.HO = r1     // Catch:{ all -> 0x023e }
            r1 = 206(0xce, float:2.89E-43)
            r0.Bm = r1     // Catch:{ all -> 0x023e }
            long r1 = r0.sWS     // Catch:{ all -> 0x023e }
            int r1 = (r1 > r8 ? 1 : (r1 == r8 ? 0 : -1))
            if (r1 <= 0) goto L_0x0235
            oOOO0O0O.o0O0Oo.OooO0Oo r1 = r0.nO     // Catch:{ all -> 0x023e }
            long r2 = r0.sWS     // Catch:{ all -> 0x023e }
            int r4 = r0.Da     // Catch:{ all -> 0x023e }
            oOOO0O0O.o0O0Oo.OooO0oO r1 = (oOOO0O0O.o0O0Oo.C3809OooO0oO) r1     // Catch:{ all -> 0x023e }
            r1.OooOO0o(r2, r4)     // Catch:{ all -> 0x023e }
            r1 = -1
            r0.sWS = r1     // Catch:{ all -> 0x023e }
        L_0x0235:
            com.bykv.vk.openvk.Is.Is.Is.Eq.Eq r1 = r0.zN     // Catch:{ all -> 0x023e }
            if (r1 == 0) goto L_0x023e
            boolean r1 = r0.aW     // Catch:{ all -> 0x023e }
            r0.vDE((boolean) r1)     // Catch:{ all -> 0x023e }
        L_0x023e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0O0Oo.C3801BsUTWEAMAI.Is(android.os.Message):void");
    }

    public void Is(C3807OooO0Oo oooO0Oo, int i) {
        if (this.nO == oooO0Oo) {
            for (WeakReference next : this.Eq) {
                if (!(next == null || next.get() == null)) {
                    ((Wja3o2vx62) next.get()).vDE(this, i);
                }
            }
        }
    }

    public boolean Is(C3807OooO0Oo oooO0Oo, int i, int i2) {
        SparseIntArray sparseIntArray = Is;
        sparseIntArray.put(this.DaZ, sparseIntArray.get(this.DaZ) + 1);
        this.Bm = 200;
        zN zNVar = this.YWK;
        if (zNVar != null) {
            zNVar.removeCallbacks(this.Vf);
        }
        boolean z = i == -1010 || i == -1007 || i == -1004 || i == -110 || i == 100 || i == 200;
        if (i2 == 1 || i2 == 700 || i2 == 800) {
            z = true;
        }
        if (z) {
            BsUTWEAMAI();
        }
        if (!this.Tf.get()) {
            return true;
        }
        this.Tf.set(false);
        oOOO0O0O.o0O0OOOo.HISPj7KHQ7 hISPj7KHQ7 = new oOOO0O0O.o0O0OOOo.HISPj7KHQ7(i, i2);
        for (WeakReference next : this.Eq) {
            if (!(next == null || next.get() == null)) {
                ((Wja3o2vx62) next.get()).Is((eyd3OXAZgV) this, hISPj7KHQ7);
            }
        }
        return true;
    }

    public void Is(C3807OooO0Oo oooO0Oo) {
        this.Bm = Sdk$SDKError.Reason.INVALID_JSON_BID_PAYLOAD_VALUE;
        Is.delete(this.DaZ);
        zN zNVar = this.YWK;
        if (zNVar != null) {
            zNVar.removeCallbacks(this.Vf);
        }
        for (WeakReference next : this.Eq) {
            if (!(next == null || next.get() == null)) {
                ((Wja3o2vx62) next.get()).Is(this);
            }
        }
    }

    public void Is(C3807OooO0Oo oooO0Oo, int i, int i2, int i3, int i4) {
        for (WeakReference next : this.Eq) {
            if (!(next == null || next.get() == null)) {
                ((Wja3o2vx62) next.get()).Is((eyd3OXAZgV) this, i, i2);
            }
        }
    }

    public void Is(Wja3o2vx62 wja3o2vx62) {
        if (wja3o2vx62 != null) {
            for (WeakReference next : this.Eq) {
                if (next != null && next.get() == wja3o2vx62) {
                    return;
                }
            }
            this.Eq.add(new WeakReference(wja3o2vx62));
        }
    }

    public void Is(int i) {
        if (!Da()) {
            this.by = i;
        }
    }

    /* JADX WARNING: type inference failed for: r1v4, types: [oOOO0O0O.o0O0OOO0.DxDJysLV5r, java.lang.Object] */
    public boolean Is(float f) {
        PlaybackParams playbackParams;
        float f2 = 0.0f;
        if (f <= 0.0f) {
            return false;
        }
        try {
            if (this.nO == null || !Eq()) {
                return false;
            }
            playbackParams = ((C3809OooO0oO) this.nO).OooOo0o();
            if (playbackParams != null) {
                f2 = playbackParams.getSpeed();
            }
            if (f2 == f) {
                return true;
            }
            ? obj = new Object();
            obj.Wja3o2vx62(f);
            ((C3809OooO0oO) this.nO).OooOOo(obj);
            return true;
        } catch (Throwable th) {
            ySz.Is("CSJ_VIDEO_MEDIA", "setPlaySpeedRatio error: ", th);
            return false;
        }
    }
}
