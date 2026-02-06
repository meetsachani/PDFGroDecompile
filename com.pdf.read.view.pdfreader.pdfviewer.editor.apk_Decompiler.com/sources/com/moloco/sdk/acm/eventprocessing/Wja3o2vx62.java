package com.moloco.sdk.acm.eventprocessing;

import android.animation.Animator;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.animation.Animation;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.lifecycle.Lifecycle;
import androidx.work.BackoffPolicy;
import androidx.work.NetworkType;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.five_corp.ad.internal.layouter.i;
import com.five_corp.ad.internal.layouter.k;
import com.five_corp.ad.internal.n;
import com.ironsource.ne;
import com.moloco.sdk.internal.C6860OooO0oo;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.publisher.C6894OooOo0O;
import com.moloco.sdk.internal.publisher.C6895OooOo0o;
import com.moloco.sdk.internal.publisher.m$d;
import com.moloco.sdk.internal.publisher.m$e;
import com.moloco.sdk.internal.publisher.u$g;
import com.moloco.sdk.internal.services.C6898OooO0Oo;
import com.moloco.sdk.internal.services.OooO0o;
import com.moloco.sdk.publisher.AdFormatType;
import com.moloco.sdk.publisher.AdShowListener;
import com.moloco.sdk.publisher.BannerAdShowListener;
import com.moloco.sdk.publisher.MolocoAd;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.OooO0O0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.eyd3OXAZgV;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooO00o;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.HISPj7KHQ7;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.a;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.b$c;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.C6961OooO0oo;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.C6962OooOO0o;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.OooO;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.OooOO0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.OooOO0O;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.d$a;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.cWbN6pumKk;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.c$e;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.c$f;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.OyIbF7L6XB;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.flow.BsUTWEAMAI;
import kotlinx.coroutines.flow.C7031OooOo0o;
import oOOO0O0O.OooOO0.C0404OooO0Oo;
import oOOO0O0O.OooOO0o.R7N8DF4OVS;
import oOOO0O0O.OooOooo.C0524OooOoO;
import oOOO0O0O.OoooO0.C0694Oooo;
import oOOO0O0O.o000OOo.C1439BsUTWEAMAI;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00o0Oo.OooOOO0;
import oOOO0O0O.o00o0Oo0.C2819BsUTWEAMAI;
import oOOO0O0O.o00o0Oo0.C2822OooO;
import oOOO0O0O.o00o0Oo0.C2844R7N8DF4OVS;
import oOOO0O0O.o00o0Oo0.C2847cWbN6pumKk;
import oOOO0O0O.o00o0Oo0.C2848eyd3OXAZgV;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0O00O0o.DxDJysLV5r;
import oOOO0O0O.o0O00OO.C3631Oooo00O;
import oOOO0O0O.o0O00Ooo.C3679OooOoo;
import oOOO0O0O.o0O00Ooo.C3711cWbN6pumKk;
import oOOO0O0O.o0OO.SJowARcXwM;
import oOOO0O0O.o0OO0o0.C3979cWbN6pumKk;
import oOOO0O0O.o0OO0ooO.C4002DxDJysLV5r;
import oOOO0O0O.o0OO0ooO.C4003HISPj7KHQ7;
import oOOO0O0O.o0OO0ooO.C4004R7N8DF4OVS;
import oOOO0O0O.o0OO0ooO.C4005Wja3o2vx62;
import oOOO0O0O.o0OO0ooo.C4009HISPj7KHQ7;
import oOOO0O0O.o0OO0ooo.C4010R7N8DF4OVS;
import oOOO0O0O.o0OO0ooo.C4012Wja3o2vx62;
import oOOO0O0O.o0OOO0oO.C4018HISPj7KHQ7;
import oOOO0O0O.o0OOOOOo.C4023Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoo0.C8462OooOOo0;
import oOOO0O0O.oO0oOoo0.C8499OooooO0;
import oOOO0O0O.oO0oOoo0.C8501OooooOo;
import oOOO0O0O.oO0oOoo0.C8503Oooooo0;
import oOOO0O0O.oO0oo00O.C8577R7N8DF4OVS;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public class Wja3o2vx62 implements C6894OooOo0O, eyd3OXAZgV, cWbN6pumKk, OooO0O0, C0694Oooo, C1439BsUTWEAMAI, DxDJysLV5r {
    public Object o0000OO;
    public final /* synthetic */ int o0000OO0;
    public Object o0000OOO;

    public Wja3o2vx62(int i) {
        this.o0000OO0 = i;
        switch (i) {
            case 23:
                this.o0000OO = null;
                this.o0000OOO = null;
                return;
            case 27:
                this.o0000OO = new Handler(Looper.getMainLooper());
                this.o0000OOO = null;
                return;
            default:
                this.o0000OO = new Object();
                this.o0000OOO = null;
                return;
        }
    }

    public void DxDJysLV5r(Exception exc) {
        C3631Oooo00O oooo00O = (C3631Oooo00O) this.o0000OOO;
        C3679OooOoo oooOoo = (C3679OooOoo) this.o0000OO;
        if (oooo00O.R7N8DF4OVS(oooOoo)) {
            oooo00O.SJowARcXwM(oooOoo, exc);
        }
    }

    public void HISPj7KHQ7(HISPj7KHQ7 hISPj7KHQ7) {
        switch (this.o0000OO0) {
            case 6:
                C8255OooO0o0.OooOOO0(hISPj7KHQ7, "internalError");
                eyd3OXAZgV eyd3oxazgv = (eyd3OXAZgV) this.o0000OO;
                if (eyd3oxazgv != null) {
                    eyd3oxazgv.HISPj7KHQ7(hISPj7KHQ7);
                    return;
                }
                return;
            case 7:
                C8255OooO0o0.OooOOO0(hISPj7KHQ7, "internalError");
                eyd3OXAZgV eyd3oxazgv2 = (eyd3OXAZgV) this.o0000OO;
                if (eyd3oxazgv2 != null) {
                    eyd3oxazgv2.HISPj7KHQ7(hISPj7KHQ7);
                    return;
                }
                return;
            default:
                C8255OooO0o0.OooOOO0(hISPj7KHQ7, "internalError");
                eyd3OXAZgV eyd3oxazgv3 = (eyd3OXAZgV) this.o0000OOO;
                if (eyd3oxazgv3 != null) {
                    eyd3oxazgv3.HISPj7KHQ7(hISPj7KHQ7);
                    return;
                }
                return;
        }
    }

    public void OooO(Typeface typeface) {
        new Handler(Looper.getMainLooper()).post(new R7N8DF4OVS(0, (Object) this, (Object) typeface));
    }

    public void OooO00o(int i) {
        Wja3o2vx62.super.setFirstBaselineToTopHeight(i);
    }

    public C4012Wja3o2vx62 OooO0O0(Context context, C3979cWbN6pumKk cwbn6pumkk) {
        C4012Wja3o2vx62 wja3o2vx62 = new C4012Wja3o2vx62(context, this, cwbn6pumkk);
        wja3o2vx62.o0000OO0.OooO0Oo(wja3o2vx62.o0000OO, new C4009HISPj7KHQ7(0, wja3o2vx62));
        return wja3o2vx62;
    }

    /* JADX WARNING: type inference failed for: r8v2, types: [oOOO0O0O.o0OOOOOo.eyd3OXAZgV, oOOO0O0O.o0OOOOOo.Wja3o2vx62] */
    /* JADX WARNING: type inference failed for: r8v4, types: [oOOO0O0O.o0OOOOOo.eyd3OXAZgV, oOOO0O0O.o0OOOOOo.Wja3o2vx62] */
    /* JADX WARNING: type inference failed for: r2v4, types: [oOOO0O0O.o0OOOOOo.eyd3OXAZgV, oOOO0O0O.o0OOOOOo.Wja3o2vx62] */
    /* JADX WARNING: type inference failed for: r8v6, types: [oOOO0O0O.o0OOOOOo.eyd3OXAZgV, oOOO0O0O.o0OOOOOo.Wja3o2vx62] */
    /* JADX WARNING: type inference failed for: r8v7, types: [oOOO0O0O.o0OOOOOo.eyd3OXAZgV, oOOO0O0O.o0OOOOOo.Wja3o2vx62] */
    public oOOO0O0O.o0OOOOOo.eyd3OXAZgV OooO0OO(String str) {
        C4023Wja3o2vx62 OooO0oO = OooO0oO(str);
        if (!OooO0oO.o0000OO0) {
            return new C4023Wja3o2vx62(false, (oOOO0O0O.o0OO0o00.cWbN6pumKk) OooO0oO.o0000OO, (Object) null);
        }
        if (!((Boolean) OooO0oO.o0000OOO).booleanValue()) {
            return new C4023Wja3o2vx62(true, (oOOO0O0O.o0OO0o00.cWbN6pumKk) null, (Object) null);
        }
        File file = new File((File) this.o0000OO, str);
        try {
            if (file.delete()) {
                return new C4023Wja3o2vx62(true, (oOOO0O0O.o0OO0o00.cWbN6pumKk) null, (Object) null);
            }
            n nVar = n.FIVE_DIRECTORY_FILE_DELETE_FAILED;
            return new C4023Wja3o2vx62(false, new oOOO0O0O.o0OO0o00.cWbN6pumKk(nVar, "File path: " + file.getAbsolutePath(), (Throwable) null), (Object) null);
        } catch (SecurityException e) {
            n nVar2 = n.FIVE_DIRECTORY_FILE_DELETE_EXCEPTION;
            return new C4023Wja3o2vx62(false, new oOOO0O0O.o0OO0o00.cWbN6pumKk(nVar2, "File path: " + file.getAbsolutePath(), e), (Object) null);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:38:0x009d, code lost:
        if (r1 == null) goto L_0x00ac;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x009f, code lost:
        r7.eyd3OXAZgV.post(new oOOO0O0O.OooOO0o.R7N8DF4OVS(26, (java.lang.Object) r8, (java.lang.Object) r1));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x00ac, code lost:
        r7.HISPj7KHQ7.Wja3o2vx62(r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void OooO0Oo(oOOO0O0O.o0OO0o0.C3979cWbN6pumKk r7, com.five_corp.ad.internal.cache.e r8) {
        /*
            r6 = this;
            java.lang.Object r0 = r6.o0000OO
            oOOO0O0O.o0OO0ooo.R7N8DF4OVS r0 = (oOOO0O0O.o0OO0ooo.C4010R7N8DF4OVS) r0
            java.util.HashMap r0 = r0.HISPj7KHQ7
            java.lang.Object r0 = r0.get(r7)
            oOOO0O0O.o0OO0ooo.BsUTWEAMAI r0 = (oOOO0O0O.o0OO0ooo.C4007BsUTWEAMAI) r0
            if (r0 != 0) goto L_0x001d
            java.lang.Object r7 = r6.o0000OOO
            android.os.Handler r7 = (android.os.Handler) r7
            oOOO0O0O.OooOO0.OooO0Oo r0 = new oOOO0O0O.OooOO0.OooO0Oo
            r1 = 29
            r0.<init>((java.lang.Object) r8, (int) r1)
            r7.post(r0)
            return
        L_0x001d:
            java.lang.String r7 = r7.HISPj7KHQ7
            java.lang.Object r1 = r6.o0000OOO
            android.os.Handler r1 = (android.os.Handler) r1
            java.lang.Object r2 = r0.HISPj7KHQ7
            monitor-enter(r2)
            boolean r3 = r0.BsUTWEAMAI     // Catch:{ all -> 0x003a }
            r4 = 1
            r5 = 0
            if (r3 == 0) goto L_0x003d
            oOOO0O0O.o0OO0o00.cWbN6pumKk r7 = new oOOO0O0O.o0OO0o00.cWbN6pumKk     // Catch:{ all -> 0x003a }
            com.five_corp.ad.internal.n r0 = com.five_corp.ad.internal.n.LOCAL_CACHE_FILE_GET_IMAGE_RESOURCE_CACHE_ALREADY_DELETED     // Catch:{ all -> 0x003a }
            r7.<init>(r0, r5, r5)     // Catch:{ all -> 0x003a }
            oOOO0O0O.o0OOOOOo.Wja3o2vx62 r0 = new oOOO0O0O.o0OOOOOo.Wja3o2vx62     // Catch:{ all -> 0x003a }
            r1 = 0
            r0.<init>(r1, r7, r5)     // Catch:{ all -> 0x003a }
            goto L_0x004f
        L_0x003a:
            r7 = move-exception
            goto L_0x00b4
        L_0x003d:
            oOOO0O0O.o0OO0ooo.eyd3OXAZgV r3 = r0.cWbN6pumKk     // Catch:{ all -> 0x003a }
            if (r3 != 0) goto L_0x0048
            oOOO0O0O.o0OO0ooo.eyd3OXAZgV r3 = new oOOO0O0O.o0OO0ooo.eyd3OXAZgV     // Catch:{ all -> 0x003a }
            r3.<init>(r0, r7, r1)     // Catch:{ all -> 0x003a }
            r0.cWbN6pumKk = r3     // Catch:{ all -> 0x003a }
        L_0x0048:
            oOOO0O0O.o0OO0ooo.eyd3OXAZgV r7 = r0.cWbN6pumKk     // Catch:{ all -> 0x003a }
            oOOO0O0O.o0OOOOOo.Wja3o2vx62 r0 = new oOOO0O0O.o0OOOOOo.Wja3o2vx62     // Catch:{ all -> 0x003a }
            r0.<init>(r4, r5, r7)     // Catch:{ all -> 0x003a }
        L_0x004f:
            monitor-exit(r2)     // Catch:{ all -> 0x003a }
            boolean r7 = r0.o0000OO0
            if (r7 != 0) goto L_0x0063
            java.lang.Object r7 = r6.o0000OOO
            android.os.Handler r7 = (android.os.Handler) r7
            oOOO0O0O.OooOO0o.R7N8DF4OVS r1 = new oOOO0O0O.OooOO0o.R7N8DF4OVS
            r2 = 24
            r1.<init>((int) r2, (java.lang.Object) r8, (java.lang.Object) r0)
            r7.post(r1)
            return
        L_0x0063:
            java.lang.Object r7 = r0.o0000OOO
            oOOO0O0O.o0OO0ooo.eyd3OXAZgV r7 = (oOOO0O0O.o0OO0ooo.C4014eyd3OXAZgV) r7
            java.lang.Object r0 = r7.DxDJysLV5r
            monitor-enter(r0)
            boolean r1 = r7.BsUTWEAMAI     // Catch:{ all -> 0x007c }
            if (r1 == 0) goto L_0x007e
            oOOO0O0O.o0OO0oo0.R7N8DF4OVS r7 = r7.cWbN6pumKk     // Catch:{ all -> 0x007c }
            java.util.ArrayList r7 = r7.HISPj7KHQ7     // Catch:{ all -> 0x007c }
            java.lang.ref.WeakReference r1 = new java.lang.ref.WeakReference     // Catch:{ all -> 0x007c }
            r1.<init>(r8)     // Catch:{ all -> 0x007c }
            r7.add(r1)     // Catch:{ all -> 0x007c }
            monitor-exit(r0)     // Catch:{ all -> 0x007c }
            goto L_0x00b1
        L_0x007c:
            r7 = move-exception
            goto L_0x00b2
        L_0x007e:
            java.lang.ref.WeakReference r1 = r7.R7N8DF4OVS     // Catch:{ all -> 0x007c }
            if (r1 == 0) goto L_0x0089
            java.lang.Object r1 = r1.get()     // Catch:{ all -> 0x007c }
            android.graphics.Bitmap r1 = (android.graphics.Bitmap) r1     // Catch:{ all -> 0x007c }
            goto L_0x008a
        L_0x0089:
            r1 = r5
        L_0x008a:
            if (r1 != 0) goto L_0x009c
            oOOO0O0O.o0OO0oo0.R7N8DF4OVS r2 = r7.cWbN6pumKk     // Catch:{ all -> 0x007c }
            java.util.ArrayList r2 = r2.HISPj7KHQ7     // Catch:{ all -> 0x007c }
            java.lang.ref.WeakReference r3 = new java.lang.ref.WeakReference     // Catch:{ all -> 0x007c }
            r3.<init>(r8)     // Catch:{ all -> 0x007c }
            r2.add(r3)     // Catch:{ all -> 0x007c }
            r7.R7N8DF4OVS = r5     // Catch:{ all -> 0x007c }
            r7.BsUTWEAMAI = r4     // Catch:{ all -> 0x007c }
        L_0x009c:
            monitor-exit(r0)     // Catch:{ all -> 0x007c }
            if (r1 == 0) goto L_0x00ac
            android.os.Handler r7 = r7.eyd3OXAZgV
            oOOO0O0O.OooOO0o.R7N8DF4OVS r0 = new oOOO0O0O.OooOO0o.R7N8DF4OVS
            r2 = 26
            r0.<init>((int) r2, (java.lang.Object) r8, (java.lang.Object) r1)
            r7.post(r0)
            goto L_0x00b1
        L_0x00ac:
            oOOO0O0O.o0OO0ooo.BsUTWEAMAI r8 = r7.HISPj7KHQ7
            r8.Wja3o2vx62(r7)
        L_0x00b1:
            return
        L_0x00b2:
            monitor-exit(r0)     // Catch:{ all -> 0x007c }
            throw r7
        L_0x00b4:
            monitor-exit(r2)     // Catch:{ all -> 0x003a }
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.acm.eventprocessing.Wja3o2vx62.OooO0Oo(oOOO0O0O.o0OO0o0.cWbN6pumKk, com.five_corp.ad.internal.cache.e):void");
    }

    public void OooO0o(oOOO0O0O.o0OOO0oO.DxDJysLV5r dxDJysLV5r) {
        if (!((oOOO0O0O.o0OOO0oO.DxDJysLV5r) this.o0000OOO).equals(dxDJysLV5r)) {
            this.o0000OOO = dxDJysLV5r;
            oOOO0O0O.o0OO0oo0.R7N8DF4OVS r7n8df4ovs = (oOOO0O0O.o0OO0oo0.R7N8DF4OVS) this.o0000OO;
            r7n8df4ovs.getClass();
            ArrayList arrayList = new ArrayList();
            r7n8df4ovs.Wja3o2vx62(arrayList);
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                oOOO0O0O.o0OOO0oO.Wja3o2vx62 wja3o2vx62 = (oOOO0O0O.o0OOO0oO.Wja3o2vx62) ((i) it2.next());
                wja3o2vx62.OooO0Oo = dxDJysLV5r;
                for (Map.Entry entry : wja3o2vx62.BsUTWEAMAI.entrySet()) {
                    if (entry.getValue() instanceof k) {
                        ((k) entry.getValue()).a(wja3o2vx62.OooO0Oo);
                    }
                }
                C4018HISPj7KHQ7 hISPj7KHQ7 = wja3o2vx62.HISPj7KHQ7;
                wja3o2vx62.eyd3OXAZgV(hISPj7KHQ7.getWidth(), hISPj7KHQ7.getHeight());
            }
        }
    }

    public void OooO0o0(C4004R7N8DF4OVS r7n8df4ovs) {
        com.moloco.sdk.internal.publisher.R7N8DF4OVS r7n8df4ovs2 = (com.moloco.sdk.internal.publisher.R7N8DF4OVS) this.o0000OO;
        r7n8df4ovs2.getClass();
        C4002DxDJysLV5r dxDJysLV5r = new C4002DxDJysLV5r(r7n8df4ovs, (SJowARcXwM) r7n8df4ovs2.o0000OOo);
        synchronized (r7n8df4ovs2.o0000OO) {
            ((ArrayList) r7n8df4ovs2.o0000OOO).add(dxDJysLV5r);
        }
        Iterator it2 = ((ArrayList) this.o0000OOO).iterator();
        while (it2.hasNext()) {
            C4005Wja3o2vx62 wja3o2vx62 = (C4005Wja3o2vx62) it2.next();
            wja3o2vx62.DxDJysLV5r.post(new C4003HISPj7KHQ7(wja3o2vx62, 0));
        }
    }

    public C4023Wja3o2vx62 OooO0oO(String str) {
        File file = new File((File) this.o0000OO, str);
        try {
            return new C4023Wja3o2vx62(true, (oOOO0O0O.o0OO0o00.cWbN6pumKk) null, Boolean.valueOf(file.exists()));
        } catch (SecurityException e) {
            n nVar = n.FIVE_DIRECTORY_FILE_EXISTS_EXCEPTION;
            return new C4023Wja3o2vx62(false, new oOOO0O0O.o0OO0o00.cWbN6pumKk(nVar, "File path: " + file.getAbsolutePath(), e), (Object) null);
        }
    }

    public void OooO0oo(int i) {
        new Handler(Looper.getMainLooper()).post(new C0404OooO0Oo(this, i));
    }

    public void OooOO0(Typeface typeface) {
        ((C0524OooOoO) this.o0000OO).BsUTWEAMAI((WeakReference) this.o0000OOO, typeface);
    }

    public void OyIbF7L6XB(Object obj) {
        C3631Oooo00O oooo00O = (C3631Oooo00O) this.o0000OOO;
        C3679OooOoo oooOoo = (C3679OooOoo) this.o0000OO;
        if (oooo00O.R7N8DF4OVS(oooOoo)) {
            oooo00O.cWbN6pumKk(oooOoo, obj);
        }
    }

    public void SJowARcXwM(C6860OooO0oo oooO0oo) {
        switch (this.o0000OO0) {
            case 4:
                C8255OooO0o0.OooOOO0(oooO0oo, "internalError");
                ((C6895OooOo0o) this.o0000OOO).SJowARcXwM(oooO0oo);
                return;
            default:
                C8255OooO0o0.OooOOO0(oooO0oo, "internalError");
                ((C6895OooOo0o) this.o0000OOO).SJowARcXwM(oooO0oo);
                return;
        }
    }

    public void Wja3o2vx62(a aVar) {
        switch (this.o0000OO0) {
            case 6:
                C8255OooO0o0.OooOOO0(aVar, "timeoutError");
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.SJowARcXwM sJowARcXwM = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.SJowARcXwM) this.o0000OOO;
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i creativeType = sJowARcXwM.getCreativeType();
                int i = creativeType == null ? -1 : com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.R7N8DF4OVS.HISPj7KHQ7[creativeType.ordinal()];
                if (i != -1) {
                    eyd3OXAZgV eyd3oxazgv = (eyd3OXAZgV) this.o0000OO;
                    if (i != 1) {
                        if (i != 2) {
                            if (i == 3 && eyd3oxazgv != null) {
                                eyd3oxazgv.Wja3o2vx62(a.STATIC_BANNER_AD_LOAD_INTERNAL_TIMEOUT_ERROR);
                                return;
                            }
                            return;
                        } else if (eyd3oxazgv != null) {
                            eyd3oxazgv.Wja3o2vx62(a.MRAID_BANNER_AD_LOAD_INTERNAL_TIMEOUT_ERROR);
                            return;
                        } else {
                            return;
                        }
                    } else if (eyd3oxazgv != null) {
                        eyd3oxazgv.Wja3o2vx62(a.VAST_BANNER_AD_LOAD_INTERNAL_TIMEOUT_ERROR);
                        return;
                    } else {
                        return;
                    }
                } else {
                    MolocoLogger.error$default(MolocoLogger.INSTANCE, sJowARcXwM.o0000ooO, "creativeType is null", new Throwable(), false, 8, (Object) null);
                    return;
                }
            case 7:
                C8255OooO0o0.OooOOO0(aVar, "timeoutError");
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.i iVar = ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooO0O0) this.o0000OOO).o0000Oo;
                int i2 = iVar == null ? -1 : OooO00o.HISPj7KHQ7[iVar.ordinal()];
                if (i2 != -1) {
                    eyd3OXAZgV eyd3oxazgv2 = (eyd3OXAZgV) this.o0000OO;
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 == 3 && eyd3oxazgv2 != null) {
                                eyd3oxazgv2.Wja3o2vx62(a.STATIC_FULLSCREEN_AD_LOAD_INTERNAL_TIMEOUT_ERROR);
                                return;
                            }
                            return;
                        } else if (eyd3oxazgv2 != null) {
                            eyd3oxazgv2.Wja3o2vx62(a.MRAID_FULLSCREEN_AD_LOAD_INTERNAL_TIMEOUT_ERROR);
                            return;
                        } else {
                            return;
                        }
                    } else if (eyd3oxazgv2 != null) {
                        eyd3oxazgv2.Wja3o2vx62(a.VAST_FULLSCREEN_AD_LOAD_INTERNAL_TIMEOUT_ERROR);
                        return;
                    } else {
                        return;
                    }
                } else {
                    MolocoLogger.error$default(MolocoLogger.INSTANCE, "AggregatedFullscreenAd", "creativeType is null", (Throwable) null, false, 12, (Object) null);
                    return;
                }
            default:
                C8255OooO0o0.OooOOO0(aVar, "timeoutError");
                eyd3OXAZgV eyd3oxazgv3 = (eyd3OXAZgV) this.o0000OOO;
                if (eyd3oxazgv3 != null) {
                    eyd3oxazgv3.Wja3o2vx62(aVar);
                    return;
                }
                return;
        }
    }

    public void a() {
        C2847cWbN6pumKk cwbn6pumkk;
        switch (this.o0000OO0) {
            case 0:
                C2848eyd3OXAZgV eyd3oxazgv = new C2848eyd3OXAZgV();
                eyd3oxazgv.Wja3o2vx62(NetworkType.CONNECTED);
                C2819BsUTWEAMAI HISPj7KHQ7 = eyd3oxazgv.HISPj7KHQ7();
                com.moloco.sdk.acm.OooO00o oooO00o = (com.moloco.sdk.acm.OooO00o) this.o0000OO;
                Pair pair = new Pair("url", oooO00o.Wja3o2vx62);
                Map map = oooO00o.DxDJysLV5r;
                Map SJowARcXwM = kotlin.collections.HISPj7KHQ7.SJowARcXwM(pair, new Pair("AppKey", map.get("AppKey")), new Pair("AppBundle", map.get("AppBundle")), new Pair("AppVersion", map.get("AppVersion")), new Pair("OS", map.get("OS")), new Pair(ne.F, map.get(ne.F)), new Pair("SdkVersion", map.get("SdkVersion")), new Pair("Mediator", map.get("Mediator")));
                try {
                    ArrayList arrayList = new ArrayList(SJowARcXwM.size());
                    for (Map.Entry entry : SJowARcXwM.entrySet()) {
                        arrayList.add(new Pair(entry.getKey(), entry.getValue()));
                    }
                    Pair[] pairArr = (Pair[]) arrayList.toArray(new Pair[0]);
                    Pair[] pairArr2 = (Pair[]) Arrays.copyOf(pairArr, pairArr.length);
                    C2844R7N8DF4OVS r7n8df4ovs = new C2844R7N8DF4OVS();
                    for (Pair pair2 : pairArr2) {
                        r7n8df4ovs.Wja3o2vx62(pair2.getSecond(), (String) pair2.getFirst());
                    }
                    cwbn6pumkk = r7n8df4ovs.HISPj7KHQ7();
                } catch (Exception e) {
                    Log.e("DBPeriodicRequest", e.getMessage() + ". Data: " + SJowARcXwM);
                    cwbn6pumkk = null;
                }
                if (cwbn6pumkk != null) {
                    OooOOO0.Ooooooo((Context) this.o0000OOO).OooOo(new C2822OooO(DBRequestWorker.class).BsUTWEAMAI(HISPj7KHQ7).R7N8DF4OVS(cwbn6pumkk).DxDJysLV5r(BackoffPolicy.EXPONENTIAL, TimeUnit.MILLISECONDS).Wja3o2vx62());
                    return;
                }
                return;
            case 6:
                eyd3OXAZgV eyd3oxazgv2 = (eyd3OXAZgV) this.o0000OO;
                if (eyd3oxazgv2 != null) {
                    eyd3oxazgv2.a();
                    return;
                }
                return;
            case 7:
                eyd3OXAZgV eyd3oxazgv3 = (eyd3OXAZgV) this.o0000OO;
                if (eyd3oxazgv3 != null) {
                    eyd3oxazgv3.a();
                    return;
                }
                return;
            case 8:
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.HISPj7KHQ7 hISPj7KHQ7 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.ad.HISPj7KHQ7) this.o0000OO;
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.DxDJysLV5r dxDJysLV5r = hISPj7KHQ7.o0000OOO;
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.creative.mraid.Wja3o2vx62 wja3o2vx62 = hISPj7KHQ7.o0000OO;
                dxDJysLV5r.getClass();
                C8255OooO0o0.OooOOO0(wja3o2vx62, "mraidCommunicationHub");
                kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(dxDJysLV5r.o0000OOO, (C9869SJowARcXwM) null, (CoroutineStart) null, new b$c(dxDJysLV5r, wja3o2vx62, (C9872eyd3OXAZgV<? super b$c>) null), 3);
                eyd3OXAZgV eyd3oxazgv4 = (eyd3OXAZgV) this.o0000OOO;
                if (eyd3oxazgv4 != null) {
                    eyd3oxazgv4.a();
                    return;
                }
                return;
            default:
                com.moloco.sdk.internal.publisher.R7N8DF4OVS r7n8df4ovs2 = (com.moloco.sdk.internal.publisher.R7N8DF4OVS) this.o0000OO;
                synchronized (r7n8df4ovs2.o0000OO) {
                    try {
                        Iterator it2 = ((ArrayList) r7n8df4ovs2.o0000OOO).iterator();
                        while (it2.hasNext()) {
                            ((C4002DxDJysLV5r) it2.next()).eyd3OXAZgV = 0;
                        }
                    } catch (Throwable th) {
                        while (true) {
                            throw th;
                            break;
                        }
                    }
                }
                Iterator it3 = ((ArrayList) this.o0000OOO).iterator();
                while (it3.hasNext()) {
                    C4005Wja3o2vx62 wja3o2vx622 = (C4005Wja3o2vx62) it3.next();
                    wja3o2vx622.DxDJysLV5r.post(new C4003HISPj7KHQ7(wja3o2vx622, 0));
                }
                return;
        }
    }

    public void cWbN6pumKk(int i, float f) {
    }

    public void destroy() {
        ((Lifecycle) this.o0000OO).removeObserver((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.Wja3o2vx62) this.o0000OOO);
    }

    public void eyd3OXAZgV(int i) {
        Wja3o2vx62.super.setLastBaselineToBottomHeight(i);
    }

    public C8501OooooOo m() {
        C6962OooOO0o oooOO0o = (C6962OooOO0o) ((C8501OooooOo) this.o0000OO).getValue();
        if (oooOO0o instanceof C6961OooO0oo) {
            return ((C6961OooO0oo) oooOO0o).HISPj7KHQ7.m();
        }
        if (oooOO0o instanceof OooO) {
            return ((OooO) oooOO0o).HISPj7KHQ7.m();
        }
        if (oooOO0o instanceof OooOO0) {
            return ((OooOO0) oooOO0o).HISPj7KHQ7.m();
        }
        if (oooOO0o instanceof OooOO0O) {
            return ((OooOO0O) oooOO0o).HISPj7KHQ7.m();
        }
        if (oooOO0o == null) {
            return (C7031OooOo0o) this.o0000OOO;
        }
        throw new NoWhenBranchMatchedException();
    }

    public void onAdClicked(MolocoAd molocoAd) {
        switch (this.o0000OO0) {
            case 4:
                C8255OooO0o0.OooOOO0(molocoAd, "molocoAd");
                ((C6895OooOo0o) this.o0000OOO).onAdClicked(molocoAd);
                return;
            default:
                C8255OooO0o0.OooOOO0(molocoAd, "molocoAd");
                ((C6895OooOo0o) this.o0000OOO).onAdClicked(molocoAd);
                return;
        }
    }

    public void onAdHidden(MolocoAd molocoAd) {
        switch (this.o0000OO0) {
            case 4:
                C8255OooO0o0.OooOOO0(molocoAd, "molocoAd");
                ((C6895OooOo0o) this.o0000OOO).onAdHidden(molocoAd);
                return;
            default:
                C8255OooO0o0.OooOOO0(molocoAd, "molocoAd");
                ((C6895OooOo0o) this.o0000OOO).onAdHidden(molocoAd);
                return;
        }
    }

    public void onAdShowSuccess(MolocoAd molocoAd) {
        switch (this.o0000OO0) {
            case 4:
                C8255OooO0o0.OooOOO0(molocoAd, "molocoAd");
                ((C6895OooOo0o) this.o0000OOO).onAdShowSuccess(molocoAd);
                return;
            default:
                C8255OooO0o0.OooOOO0(molocoAd, "molocoAd");
                ((C6895OooOo0o) this.o0000OOO).onAdShowSuccess(molocoAd);
                return;
        }
    }

    public String toString() {
        switch (this.o0000OO0) {
            case 14:
                String str = "[ ";
                if (((oOOO0O0O.o000O0.SJowARcXwM) this.o0000OO) != null) {
                    for (int i = 0; i < 9; i++) {
                        StringBuilder OooOO0O = C2371HISPj7KHQ7.OooOO0O(str);
                        OooOO0O.append(((oOOO0O0O.o000O0.SJowARcXwM) this.o0000OO).o0000o0[i]);
                        OooOO0O.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                        str = OooOO0O.toString();
                    }
                }
                StringBuilder OooOO0o = C2371HISPj7KHQ7.OooOO0o(str, "] ");
                OooOO0o.append((oOOO0O0O.o000O0.SJowARcXwM) this.o0000OO);
                return OooOO0o.toString();
            case 21:
                StringBuilder sb = new StringBuilder("CustomLayoutObjectCarousel{images=");
                sb.append((ArrayList) this.o0000OO);
                sb.append(",backgroundColor=");
                return C2371HISPj7KHQ7.OooO0oO(sb, (String) this.o0000OOO, "}");
            case 22:
                return "CustomLayoutObjectProgressBar{foregroundImage=" + ((C3979cWbN6pumKk) this.o0000OO) + ", backgroundImage=" + ((C3979cWbN6pumKk) this.o0000OOO) + "}";
            default:
                return super.toString();
        }
    }

    public /* synthetic */ Wja3o2vx62(int i, Object obj, Object obj2) {
        this.o0000OO0 = i;
        this.o0000OO = obj;
        this.o0000OOO = obj2;
    }

    public Wja3o2vx62(Animator animator) {
        this.o0000OO0 = 11;
        this.o0000OO = null;
        this.o0000OOO = animator;
    }

    public Wja3o2vx62(Animation animation) {
        this.o0000OO0 = 11;
        this.o0000OO = animation;
        this.o0000OOO = null;
    }

    public Wja3o2vx62(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.Wja3o2vx62 wja3o2vx62) {
        this.o0000OO0 = 26;
        this.o0000OO = wja3o2vx62;
        this.o0000OOO = new oOOO0O0O.o0OO0oo0.R7N8DF4OVS();
    }

    public Wja3o2vx62(File file, String str, SJowARcXwM sJowARcXwM) {
        this.o0000OO0 = 29;
        this.o0000OO = new File(new File(file, "com.five_corp"), str);
        this.o0000OOO = sJowARcXwM;
    }

    public Wja3o2vx62(C4010R7N8DF4OVS r7n8df4ovs) {
        this.o0000OO0 = 25;
        this.o0000OOO = new Handler(Looper.getMainLooper());
        this.o0000OO = r7n8df4ovs;
    }

    public Wja3o2vx62(oOOO0O0O.o0OOO0oO.DxDJysLV5r dxDJysLV5r) {
        this.o0000OO0 = 28;
        this.o0000OO = new oOOO0O0O.o0OO0oo0.R7N8DF4OVS();
        this.o0000OOO = dxDJysLV5r;
    }

    public Wja3o2vx62(int i, C3711cWbN6pumKk cwbn6pumkk, SJowARcXwM sJowARcXwM) {
        this.o0000OO0 = 24;
        this.o0000OO = new com.moloco.sdk.internal.publisher.R7N8DF4OVS(sJowARcXwM);
        this.o0000OOO = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            ((ArrayList) this.o0000OOO).add(new C4005Wja3o2vx62(i2, (com.moloco.sdk.internal.publisher.R7N8DF4OVS) this.o0000OO, cwbn6pumkk));
        }
    }

    public Wja3o2vx62(Lifecycle lifecycle, c$e c_e, c$f c_f) {
        this.o0000OO0 = 10;
        C8255OooO0o0.OooOOO0(lifecycle, "lifecycle");
        this.o0000OO = lifecycle;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.Wja3o2vx62 wja3o2vx62 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.Wja3o2vx62(c_e, c_f);
        this.o0000OOO = wja3o2vx62;
        lifecycle.addObserver(wja3o2vx62);
    }

    public Wja3o2vx62(com.moloco.sdk.acm.OooO00o oooO00o, Context context) {
        this.o0000OO0 = 0;
        C8255OooO0o0.OooOOO0(context, "context");
        this.o0000OO = oooO00o;
        this.o0000OOO = context;
    }

    public Wja3o2vx62(OooO0o oooO0o, com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.HISPj7KHQ7 hISPj7KHQ7) {
        this.o0000OO0 = 2;
        C8255OooO0o0.OooOOO0(oooO0o, "timeProviderService");
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "httpClient");
        this.o0000OO = oooO0o;
        this.o0000OOO = hISPj7KHQ7;
    }

    public Wja3o2vx62(AdShowListener adShowListener, C6898OooO0Oo oooO0Oo, OyIbF7L6XB oyIbF7L6XB, u$g.a aVar, u$g.b bVar, AdFormatType adFormatType) {
        this.o0000OO0 = 5;
        C8255OooO0o0.OooOOO0(adShowListener, "adShowListener");
        C8255OooO0o0.OooOOO0(oooO0Oo, "appLifecycleTrackerService");
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "customUserEventBuilderService");
        C8255OooO0o0.OooOOO0(adFormatType, "adFormatType");
        this.o0000OO = adShowListener;
        this.o0000OOO = C3595DxDJysLV5r.DxDJysLV5r(adShowListener, oooO0Oo, oyIbF7L6XB, aVar, bVar, adFormatType);
    }

    public Wja3o2vx62(BannerAdShowListener bannerAdShowListener, C6898OooO0Oo oooO0Oo, OyIbF7L6XB oyIbF7L6XB, m$d m_d, m$e m_e, AdFormatType adFormatType) {
        this.o0000OO0 = 4;
        C8255OooO0o0.OooOOO0(oooO0Oo, "appLifecycleTrackerService");
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "customUserEventBuilderService");
        C8255OooO0o0.OooOOO0(adFormatType, "adType");
        this.o0000OO = bannerAdShowListener;
        this.o0000OOO = C3595DxDJysLV5r.DxDJysLV5r(bannerAdShowListener, oooO0Oo, oyIbF7L6XB, m_d, m_e, adFormatType);
    }

    public Wja3o2vx62(C7031OooOo0o oooOo0o, C8577R7N8DF4OVS r7n8df4ovs) {
        this.o0000OO0 = 9;
        this.o0000OO = oooOo0o;
        BsUTWEAMAI.OooO0oo(new C8462OooOOo0(oooOo0o, new d$a((C9872eyd3OXAZgV<? super d$a>) null), 1), r7n8df4ovs, C8499OooooO0.Wja3o2vx62(), (Object) null);
        this.o0000OOO = C8503Oooooo0.HISPj7KHQ7(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.BsUTWEAMAI.HISPj7KHQ7);
    }

    public Wja3o2vx62(oOOO0O0O.o000O0.cWbN6pumKk cwbn6pumkk) {
        this.o0000OO0 = 14;
        this.o0000OOO = cwbn6pumkk;
    }

    public Wja3o2vx62(C3631Oooo00O oooo00O, C3679OooOoo oooOoo) {
        this.o0000OO0 = 18;
        this.o0000OOO = oooo00O;
        this.o0000OO = oooOoo;
    }

    public Wja3o2vx62(ArrayList arrayList, ArrayList arrayList2) {
        this.o0000OO0 = 16;
        int size = arrayList.size();
        this.o0000OO = new int[size];
        this.o0000OOO = new float[size];
        for (int i = 0; i < size; i++) {
            ((int[]) this.o0000OO)[i] = ((Integer) arrayList.get(i)).intValue();
            ((float[]) this.o0000OOO)[i] = ((Float) arrayList2.get(i)).floatValue();
        }
    }

    public Wja3o2vx62(int i, int i2) {
        this.o0000OO0 = 16;
        this.o0000OO = new int[]{i, i2};
        this.o0000OOO = new float[]{0.0f, 1.0f};
    }

    public Wja3o2vx62(int i, int i2, int i3) {
        this.o0000OO0 = 16;
        this.o0000OO = new int[]{i, i2, i3};
        this.o0000OOO = new float[]{0.0f, 0.5f, 1.0f};
    }

    public Wja3o2vx62(AppCompatTextView appCompatTextView) {
        this.o0000OO0 = 13;
        this.o0000OOO = appCompatTextView;
        this.o0000OO0 = 13;
        this.o0000OO = appCompatTextView;
    }
}
