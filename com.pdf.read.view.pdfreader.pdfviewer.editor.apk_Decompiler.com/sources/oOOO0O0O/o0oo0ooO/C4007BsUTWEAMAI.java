package oOOO0O0O.o0OO0ooo;

import android.os.Handler;
import com.five_corp.ad.internal.n;
import com.moloco.sdk.acm.eventprocessing.Wja3o2vx62;
import com.moloco.sdk.internal.publisher.R7N8DF4OVS;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import oOOO0O0O.o0OO.SJowARcXwM;
import oOOO0O0O.o0OO0o00.cWbN6pumKk;
import oOOO0O0O.o0OOO0O0.BsUTWEAMAI;
import oOOO0O0O.o0OOOO.C4019HISPj7KHQ7;
import oOOO0O0O.o0OOOOOo.C4023Wja3o2vx62;

/* renamed from: oOOO0O0O.o0OO0ooo.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C4007BsUTWEAMAI {
    public boolean BsUTWEAMAI;
    public boolean DxDJysLV5r;
    public final Object HISPj7KHQ7 = new Object();
    public ArrayList R7N8DF4OVS;
    public WeakReference SJowARcXwM;
    public final Handler Wja3o2vx62;
    public C4014eyd3OXAZgV cWbN6pumKk;
    public final R7N8DF4OVS eyd3OXAZgV;

    public C4007BsUTWEAMAI(Handler handler, R7N8DF4OVS r7n8df4ovs) {
        this.Wja3o2vx62 = handler;
        this.eyd3OXAZgV = r7n8df4ovs;
        this.DxDJysLV5r = false;
        this.BsUTWEAMAI = false;
        this.R7N8DF4OVS = new ArrayList();
        this.cWbN6pumKk = null;
        this.SJowARcXwM = null;
    }

    public final C4023Wja3o2vx62 HISPj7KHQ7(int i, BsUTWEAMAI bsUTWEAMAI) {
        R7N8DF4OVS r7n8df4ovs = this.eyd3OXAZgV;
        int i2 = i;
        C4019HISPj7KHQ7 hISPj7KHQ7 = new C4019HISPj7KHQ7(i2, (String) r7n8df4ovs.o0000OOO, (Wja3o2vx62) r7n8df4ovs.o0000OO, this.Wja3o2vx62, bsUTWEAMAI, (SJowARcXwM) r7n8df4ovs.o0000OOo);
        synchronized (this.HISPj7KHQ7) {
            try {
                if (this.BsUTWEAMAI) {
                    C4023Wja3o2vx62 wja3o2vx62 = new C4023Wja3o2vx62(false, new cWbN6pumKk(n.LOCAL_CACHE_FILE_OPEN_FIVE_FILE_WRITER_ALREADY_DELETED, (String) null, (Throwable) null), (Object) null);
                    return wja3o2vx62;
                }
                this.SJowARcXwM = new WeakReference(hISPj7KHQ7);
                return new C4023Wja3o2vx62(true, (cWbN6pumKk) null, hISPj7KHQ7);
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0015, code lost:
        r2.Wja3o2vx62.post(new oOOO0O0O.o0OO0ooo.C4008DxDJysLV5r(r2, 1));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0020, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void Wja3o2vx62(com.five_corp.ad.internal.cache.m r3) {
        /*
            r2 = this;
            java.lang.Object r0 = r2.HISPj7KHQ7
            monitor-enter(r0)
            java.util.ArrayList r1 = r2.R7N8DF4OVS     // Catch:{ all -> 0x0012 }
            r1.add(r3)     // Catch:{ all -> 0x0012 }
            boolean r3 = r2.DxDJysLV5r     // Catch:{ all -> 0x0012 }
            if (r3 != 0) goto L_0x0014
            boolean r3 = r2.BsUTWEAMAI     // Catch:{ all -> 0x0012 }
            if (r3 != 0) goto L_0x0014
            monitor-exit(r0)     // Catch:{ all -> 0x0012 }
            return
        L_0x0012:
            r3 = move-exception
            goto L_0x0021
        L_0x0014:
            monitor-exit(r0)     // Catch:{ all -> 0x0012 }
            android.os.Handler r3 = r2.Wja3o2vx62
            oOOO0O0O.o0OO0ooo.DxDJysLV5r r0 = new oOOO0O0O.o0OO0ooo.DxDJysLV5r
            r1 = 1
            r0.<init>(r2, r1)
            r3.post(r0)
            return
        L_0x0021:
            monitor-exit(r0)     // Catch:{ all -> 0x0012 }
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OO0ooo.C4007BsUTWEAMAI.Wja3o2vx62(com.five_corp.ad.internal.cache.m):void");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C4007BsUTWEAMAI.class != obj.getClass()) {
            return false;
        }
        return ((String) ((C4007BsUTWEAMAI) obj).eyd3OXAZgV.o0000OOO).equals((String) this.eyd3OXAZgV.o0000OOO);
    }

    public final int hashCode() {
        return ((String) this.eyd3OXAZgV.o0000OOO).hashCode();
    }
}
