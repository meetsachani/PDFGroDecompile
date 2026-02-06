package oOOO0O0O.o000OoOo;

import android.content.Context;
import android.graphics.Typeface;
import com.ironsource.e4;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import oOOO0O0O.OooOOoo.C0433Wja3o2vx62;
import oOOO0O0O.OoooOo0.C0772OooO00o;
import oOOO0O0O.OoooOo0.C0787OooOOo;

/* renamed from: oOOO0O0O.o000OoOo.OyIbF7L6XB  reason: case insensitive filesystem */
public abstract class C1475OyIbF7L6XB {
    private static final ExecutorService DEFAULT_EXECUTOR_SERVICE;
    public static final C0772OooO00o HISPj7KHQ7 = new C0772OooO00o(16);
    public static final Object Wja3o2vx62 = new Object();
    public static final C0787OooOOo eyd3OXAZgV = new C0787OooOOo(0);

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, (long) 10000, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new C1473OooO0o0());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        DEFAULT_EXECUTOR_SERVICE = threadPoolExecutor;
    }

    public static Typeface DxDJysLV5r(Context context, C1476R7N8DF4OVS r7n8df4ovs, C1478Wja3o2vx62 wja3o2vx62, int i, int i2) {
        ArrayList arrayList = new ArrayList(1);
        Object obj = new Object[]{r7n8df4ovs}[0];
        Objects.requireNonNull(obj);
        arrayList.add(obj);
        String HISPj7KHQ72 = HISPj7KHQ7(i, Collections.unmodifiableList(arrayList));
        Typeface typeface = (Typeface) HISPj7KHQ7.get(HISPj7KHQ72);
        if (typeface != null) {
            wja3o2vx62.HISPj7KHQ7(new C1477SJowARcXwM(typeface));
            return typeface;
        } else if (i2 == -1) {
            ArrayList arrayList2 = new ArrayList(1);
            Object obj2 = new Object[]{r7n8df4ovs}[0];
            Objects.requireNonNull(obj2);
            arrayList2.add(obj2);
            C1477SJowARcXwM Wja3o2vx622 = Wja3o2vx62(context, Collections.unmodifiableList(arrayList2), HISPj7KHQ72, i);
            wja3o2vx62.HISPj7KHQ7(Wja3o2vx622);
            return Wja3o2vx622.HISPj7KHQ7;
        } else {
            try {
                C1477SJowARcXwM sJowARcXwM = (C1477SJowARcXwM) DEFAULT_EXECUTOR_SERVICE.submit(new C0433Wja3o2vx62(HISPj7KHQ72, context, r7n8df4ovs, i, 1)).get((long) i2, TimeUnit.MILLISECONDS);
                wja3o2vx62.HISPj7KHQ7(sJowARcXwM);
                return sJowARcXwM.HISPj7KHQ7;
            } catch (ExecutionException e) {
                throw new RuntimeException(e);
            } catch (InterruptedException e2) {
                throw e2;
            } catch (TimeoutException unused) {
                throw new InterruptedException(e4.f);
            } catch (InterruptedException unused2) {
                wja3o2vx62.HISPj7KHQ7(new C1477SJowARcXwM(-3));
                return null;
            }
        }
    }

    public static String HISPj7KHQ7(int i, List list) {
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < list.size(); i2++) {
            sb.append(((C1476R7N8DF4OVS) list.get(i2)).eyd3OXAZgV());
            sb.append("-");
            sb.append(i);
            if (i2 < list.size() - 1) {
                sb.append(";");
            }
        }
        return sb.toString();
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(4:50|51|52|53) */
    /* JADX WARNING: Code restructure failed: missing block: B:51:?, code lost:
        r7 = new oOOO0O0O.o000OoOo.C1477SJowARcXwM(-1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x0096, code lost:
        android.os.Trace.endSection();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x0099, code lost:
        return r7;
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:50:0x0090 */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0053 A[Catch:{ all -> 0x0018 }] */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x005c A[SYNTHETIC, Splitter:B:35:0x005c] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static oOOO0O0O.o000OoOo.C1477SJowARcXwM Wja3o2vx62(android.content.Context r7, java.util.List r8, java.lang.String r9, int r10) {
        /*
            java.lang.String r0 = "getFontSync"
            oOOO0O0O.o00Ooooo.C2642HISPj7KHQ7.HISPj7KHQ7(r0)
            oOOO0O0O.OoooOo0.OooO00o r0 = HISPj7KHQ7
            java.lang.Object r1 = r0.get(r9)     // Catch:{ all -> 0x0018 }
            android.graphics.Typeface r1 = (android.graphics.Typeface) r1     // Catch:{ all -> 0x0018 }
            if (r1 == 0) goto L_0x001b
            oOOO0O0O.o000OoOo.SJowARcXwM r7 = new oOOO0O0O.o000OoOo.SJowARcXwM     // Catch:{ all -> 0x0018 }
            r7.<init>((android.graphics.Typeface) r1)     // Catch:{ all -> 0x0018 }
            android.os.Trace.endSection()
            return r7
        L_0x0018:
            r7 = move-exception
            goto L_0x009a
        L_0x001b:
            oOOO0O0O.o000OoOo.OooO00o r8 = oOOO0O0O.o000OoOo.C1465BsUTWEAMAI.HISPj7KHQ7(r7, r8)     // Catch:{ NameNotFoundException -> 0x0090 }
            int r1 = r8.eyd3OXAZgV()     // Catch:{ all -> 0x0018 }
            r2 = 1
            r3 = -3
            if (r1 == 0) goto L_0x0031
            int r1 = r8.eyd3OXAZgV()     // Catch:{ all -> 0x0018 }
            if (r1 == r2) goto L_0x002f
        L_0x002d:
            r2 = r3
            goto L_0x0051
        L_0x002f:
            r2 = -2
            goto L_0x0051
        L_0x0031:
            oOOO0O0O.o000OoOo.OooO0O0[] r1 = r8.HISPj7KHQ7()     // Catch:{ all -> 0x0018 }
            if (r1 == 0) goto L_0x0051
            int r4 = r1.length     // Catch:{ all -> 0x0018 }
            if (r4 != 0) goto L_0x003b
            goto L_0x0051
        L_0x003b:
            int r2 = r1.length     // Catch:{ all -> 0x0018 }
            r4 = 0
            r5 = r4
        L_0x003e:
            if (r5 >= r2) goto L_0x0050
            r6 = r1[r5]     // Catch:{ all -> 0x0018 }
            int r6 = r6.HISPj7KHQ7()     // Catch:{ all -> 0x0018 }
            if (r6 == 0) goto L_0x004d
            if (r6 >= 0) goto L_0x004b
            goto L_0x002d
        L_0x004b:
            r2 = r6
            goto L_0x0051
        L_0x004d:
            int r5 = r5 + 1
            goto L_0x003e
        L_0x0050:
            r2 = r4
        L_0x0051:
            if (r2 == 0) goto L_0x005c
            oOOO0O0O.o000OoOo.SJowARcXwM r7 = new oOOO0O0O.o000OoOo.SJowARcXwM     // Catch:{ all -> 0x0018 }
            r7.<init>((int) r2)     // Catch:{ all -> 0x0018 }
            android.os.Trace.endSection()
            return r7
        L_0x005c:
            boolean r1 = r8.DxDJysLV5r()     // Catch:{ all -> 0x0018 }
            if (r1 == 0) goto L_0x0071
            int r1 = android.os.Build.VERSION.SDK_INT     // Catch:{ all -> 0x0018 }
            r2 = 29
            if (r1 < r2) goto L_0x0071
            java.util.List r8 = r8.Wja3o2vx62()     // Catch:{ all -> 0x0018 }
            android.graphics.Typeface r7 = oOOO0O0O.o000Oo00.SJowARcXwM.Wja3o2vx62(r7, r8, r10)     // Catch:{ all -> 0x0018 }
            goto L_0x0079
        L_0x0071:
            oOOO0O0O.o000OoOo.OooO0O0[] r8 = r8.HISPj7KHQ7()     // Catch:{ all -> 0x0018 }
            android.graphics.Typeface r7 = oOOO0O0O.o000Oo00.SJowARcXwM.HISPj7KHQ7(r7, r8, r10)     // Catch:{ all -> 0x0018 }
        L_0x0079:
            if (r7 == 0) goto L_0x0087
            r0.put(r9, r7)     // Catch:{ all -> 0x0018 }
            oOOO0O0O.o000OoOo.SJowARcXwM r8 = new oOOO0O0O.o000OoOo.SJowARcXwM     // Catch:{ all -> 0x0018 }
            r8.<init>((android.graphics.Typeface) r7)     // Catch:{ all -> 0x0018 }
            android.os.Trace.endSection()
            return r8
        L_0x0087:
            oOOO0O0O.o000OoOo.SJowARcXwM r7 = new oOOO0O0O.o000OoOo.SJowARcXwM     // Catch:{ all -> 0x0018 }
            r7.<init>((int) r3)     // Catch:{ all -> 0x0018 }
            android.os.Trace.endSection()
            return r7
        L_0x0090:
            oOOO0O0O.o000OoOo.SJowARcXwM r7 = new oOOO0O0O.o000OoOo.SJowARcXwM     // Catch:{ all -> 0x0018 }
            r8 = -1
            r7.<init>((int) r8)     // Catch:{ all -> 0x0018 }
            android.os.Trace.endSection()
            return r7
        L_0x009a:
            android.os.Trace.endSection()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o000OoOo.C1475OyIbF7L6XB.Wja3o2vx62(android.content.Context, java.util.List, java.lang.String, int):oOOO0O0O.o000OoOo.SJowARcXwM");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x003e, code lost:
        r0 = new oOOO0O0O.OooOOoo.C0433Wja3o2vx62(r6, r8, r9, r10, 2);
        r8 = DEFAULT_EXECUTOR_SERVICE;
        r9 = new oOOO0O0O.o000OoOo.C1479cWbN6pumKk(r6, 1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0055, code lost:
        if (android.os.Looper.myLooper() != null) goto L_0x0061;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0057, code lost:
        r10 = new android.os.Handler(android.os.Looper.getMainLooper());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0061, code lost:
        r10 = new android.os.Handler();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0066, code lost:
        r8.execute(new oOOO0O0O.o000OoOo.C1474OooO0oO(r10, r0, r9));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x006e, code lost:
        return null;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static android.graphics.Typeface eyd3OXAZgV(android.content.Context r8, java.util.List r9, int r10, oOOO0O0O.o000OoOo.C1478Wja3o2vx62 r11) {
        /*
            java.lang.String r6 = HISPj7KHQ7(r10, r9)
            oOOO0O0O.OoooOo0.OooO00o r0 = HISPj7KHQ7
            java.lang.Object r0 = r0.get(r6)
            android.graphics.Typeface r0 = (android.graphics.Typeface) r0
            if (r0 == 0) goto L_0x0017
            oOOO0O0O.o000OoOo.SJowARcXwM r8 = new oOOO0O0O.o000OoOo.SJowARcXwM
            r8.<init>((android.graphics.Typeface) r0)
            r11.HISPj7KHQ7(r8)
            return r0
        L_0x0017:
            oOOO0O0O.o000OoOo.cWbN6pumKk r0 = new oOOO0O0O.o000OoOo.cWbN6pumKk
            r1 = 0
            r0.<init>(r11, r1)
            java.lang.Object r11 = Wja3o2vx62
            monitor-enter(r11)
            oOOO0O0O.OoooOo0.OooOOo r1 = eyd3OXAZgV     // Catch:{ all -> 0x0030 }
            java.lang.Object r2 = r1.get(r6)     // Catch:{ all -> 0x0030 }
            java.util.ArrayList r2 = (java.util.ArrayList) r2     // Catch:{ all -> 0x0030 }
            r7 = 0
            if (r2 == 0) goto L_0x0032
            r2.add(r0)     // Catch:{ all -> 0x0030 }
            monitor-exit(r11)     // Catch:{ all -> 0x0030 }
            return r7
        L_0x0030:
            r8 = move-exception
            goto L_0x006f
        L_0x0032:
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch:{ all -> 0x0030 }
            r2.<init>()     // Catch:{ all -> 0x0030 }
            r2.add(r0)     // Catch:{ all -> 0x0030 }
            r1.put(r6, r2)     // Catch:{ all -> 0x0030 }
            monitor-exit(r11)     // Catch:{ all -> 0x0030 }
            oOOO0O0O.OooOOoo.Wja3o2vx62 r11 = new oOOO0O0O.OooOOoo.Wja3o2vx62
            r5 = 2
            r0 = r11
            r1 = r6
            r2 = r8
            r3 = r9
            r4 = r10
            r0.<init>(r1, r2, r3, r4, r5)
            java.util.concurrent.ExecutorService r8 = DEFAULT_EXECUTOR_SERVICE
            oOOO0O0O.o000OoOo.cWbN6pumKk r9 = new oOOO0O0O.o000OoOo.cWbN6pumKk
            r10 = 1
            r9.<init>(r6, r10)
            android.os.Looper r10 = android.os.Looper.myLooper()
            if (r10 != 0) goto L_0x0061
            android.os.Handler r10 = new android.os.Handler
            android.os.Looper r0 = android.os.Looper.getMainLooper()
            r10.<init>(r0)
            goto L_0x0066
        L_0x0061:
            android.os.Handler r10 = new android.os.Handler
            r10.<init>()
        L_0x0066:
            oOOO0O0O.o000OoOo.OooO0oO r0 = new oOOO0O0O.o000OoOo.OooO0oO
            r0.<init>(r10, r11, r9)
            r8.execute(r0)
            return r7
        L_0x006f:
            monitor-exit(r11)     // Catch:{ all -> 0x0030 }
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o000OoOo.C1475OyIbF7L6XB.eyd3OXAZgV(android.content.Context, java.util.List, int, oOOO0O0O.o000OoOo.Wja3o2vx62):android.graphics.Typeface");
    }
}
