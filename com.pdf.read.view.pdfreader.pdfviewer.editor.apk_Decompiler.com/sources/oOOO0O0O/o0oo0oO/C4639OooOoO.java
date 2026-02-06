package oOOO0O0O.o0Oo0Oo;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import com.facebook.R7N8DF4OVS;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import oOOO0O0O.o0OOoooO.C4504eyd3OXAZgV;
import oOOO0O0O.o0Oo0Oo0.OooO;

/* renamed from: oOOO0O0O.o0Oo0Oo.OooOoO  reason: case insensitive filesystem */
public final class C4639OooOoO {
    @Nullable
    private static C4639OooOoO staticInstance;
    private final CopyOnWriteArrayList<WeakReference<OooO>> listeners = new CopyOnWriteArrayList<>();
    private final Handler mainHandler = new Handler(Looper.getMainLooper());
    private int networkType = 0;
    private final Object networkTypeLock = new Object();

    public C4639OooOoO(Context context) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        C4650Oooo0o0.OooOo(context, new R7N8DF4OVS(this, 9), intentFilter);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x000e, code lost:
        r0 = r3.listeners.iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0018, code lost:
        if (r0.hasNext() == false) goto L_0x0034;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x001a, code lost:
        r1 = r0.next();
        r2 = (oOOO0O0O.o0Oo0Oo0.OooO) r1.get();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0026, code lost:
        if (r2 == null) goto L_0x002e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0028, code lost:
        oOOO0O0O.o0Oo0Oo0.OooOO0O.HISPj7KHQ7(r2.HISPj7KHQ7, r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x002e, code lost:
        r3.listeners.remove(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void HISPj7KHQ7(oOOO0O0O.o0Oo0Oo.C4639OooOoO r3, int r4) {
        /*
            java.lang.Object r0 = r3.networkTypeLock
            monitor-enter(r0)
            int r1 = r3.networkType     // Catch:{ all -> 0x0009 }
            if (r1 != r4) goto L_0x000b
            monitor-exit(r0)     // Catch:{ all -> 0x0009 }
            goto L_0x0034
        L_0x0009:
            r3 = move-exception
            goto L_0x0035
        L_0x000b:
            r3.networkType = r4     // Catch:{ all -> 0x0009 }
            monitor-exit(r0)     // Catch:{ all -> 0x0009 }
            java.util.concurrent.CopyOnWriteArrayList<java.lang.ref.WeakReference<oOOO0O0O.o0Oo0Oo0.OooO>> r0 = r3.listeners
            java.util.Iterator r0 = r0.iterator()
        L_0x0014:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x0034
            java.lang.Object r1 = r0.next()
            java.lang.ref.WeakReference r1 = (java.lang.ref.WeakReference) r1
            java.lang.Object r2 = r1.get()
            oOOO0O0O.o0Oo0Oo0.OooO r2 = (oOOO0O0O.o0Oo0Oo0.OooO) r2
            if (r2 == 0) goto L_0x002e
            oOOO0O0O.o0Oo0Oo0.OooOO0O r1 = r2.HISPj7KHQ7
            oOOO0O0O.o0Oo0Oo0.OooOO0O.HISPj7KHQ7(r1, r4)
            goto L_0x0014
        L_0x002e:
            java.util.concurrent.CopyOnWriteArrayList<java.lang.ref.WeakReference<oOOO0O0O.o0Oo0Oo0.OooO>> r2 = r3.listeners
            r2.remove(r1)
            goto L_0x0014
        L_0x0034:
            return
        L_0x0035:
            monitor-exit(r0)     // Catch:{ all -> 0x0009 }
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0Oo0Oo.C4639OooOoO.HISPj7KHQ7(oOOO0O0O.o0Oo0Oo.OooOoO, int):void");
    }

    public static synchronized C4639OooOoO Wja3o2vx62(Context context) {
        C4639OooOoO oooOoO;
        synchronized (C4639OooOoO.class) {
            try {
                if (staticInstance == null) {
                    staticInstance = new C4639OooOoO(context);
                }
                oooOoO = staticInstance;
            } catch (Throwable th) {
                throw th;
            }
        }
        return oooOoO;
    }

    public final void DxDJysLV5r(OooO oooO) {
        Iterator<WeakReference<OooO>> it2 = this.listeners.iterator();
        while (it2.hasNext()) {
            WeakReference next = it2.next();
            if (next.get() == null) {
                this.listeners.remove(next);
            }
        }
        this.listeners.add(new WeakReference(oooO));
        this.mainHandler.post(new C4504eyd3OXAZgV(2, this, oooO));
    }

    public final int eyd3OXAZgV() {
        int i;
        synchronized (this.networkTypeLock) {
            i = this.networkType;
        }
        return i;
    }
}
