package oOOO0O0O.o0Ooooo0;

import com.google.common.util.concurrent.Wja3o2vx62;
import oOOO0O0O.o0Oo0ooO.C5006HISPj7KHQ7;
import sun.misc.Unsafe;

/* renamed from: oOOO0O0O.o0Ooooo0.OooO00o  reason: case insensitive filesystem */
public final class C5519OooO00o extends C5518HISPj7KHQ7 {
    public static final long BsUTWEAMAI;
    public static final long DxDJysLV5r;
    public static final Unsafe HISPj7KHQ7;
    public static final long R7N8DF4OVS;
    public static final long Wja3o2vx62;
    public static final long eyd3OXAZgV;

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x005a, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0066, code lost:
        throw new java.lang.RuntimeException("Could not initialize intrinsics", r0.getCause());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:4:?, code lost:
        r1 = (sun.misc.Unsafe) java.security.AccessController.doPrivileged(new oOOO0O0O.o0Ooooo0.C5544OyIbF7L6XB());
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0007 */
    static {
        /*
            java.lang.Class<oOOO0O0O.o0Ooooo0.OooO0O0> r0 = oOOO0O0O.o0Ooooo0.C5520OooO0O0.class
            sun.misc.Unsafe r1 = sun.misc.Unsafe.getUnsafe()     // Catch:{ SecurityException -> 0x0007 }
            goto L_0x0012
        L_0x0007:
            oOOO0O0O.o0Ooooo0.OyIbF7L6XB r1 = new oOOO0O0O.o0Ooooo0.OyIbF7L6XB     // Catch:{ PrivilegedActionException -> 0x005a }
            r1.<init>()     // Catch:{ PrivilegedActionException -> 0x005a }
            java.lang.Object r1 = java.security.AccessController.doPrivileged(r1)     // Catch:{ PrivilegedActionException -> 0x005a }
            sun.misc.Unsafe r1 = (sun.misc.Unsafe) r1     // Catch:{ PrivilegedActionException -> 0x005a }
        L_0x0012:
            java.lang.Class<com.google.common.util.concurrent.Wja3o2vx62> r2 = com.google.common.util.concurrent.Wja3o2vx62.class
            java.lang.String r3 = "waiters"
            java.lang.reflect.Field r3 = r2.getDeclaredField(r3)     // Catch:{ NoSuchFieldException -> 0x0053 }
            long r3 = r1.objectFieldOffset(r3)     // Catch:{ NoSuchFieldException -> 0x0053 }
            eyd3OXAZgV = r3     // Catch:{ NoSuchFieldException -> 0x0053 }
            java.lang.String r3 = "listeners"
            java.lang.reflect.Field r3 = r2.getDeclaredField(r3)     // Catch:{ NoSuchFieldException -> 0x0053 }
            long r3 = r1.objectFieldOffset(r3)     // Catch:{ NoSuchFieldException -> 0x0053 }
            Wja3o2vx62 = r3     // Catch:{ NoSuchFieldException -> 0x0053 }
            java.lang.String r3 = "value"
            java.lang.reflect.Field r2 = r2.getDeclaredField(r3)     // Catch:{ NoSuchFieldException -> 0x0053 }
            long r2 = r1.objectFieldOffset(r2)     // Catch:{ NoSuchFieldException -> 0x0053 }
            DxDJysLV5r = r2     // Catch:{ NoSuchFieldException -> 0x0053 }
            java.lang.String r2 = "HISPj7KHQ7"
            java.lang.reflect.Field r2 = r0.getDeclaredField(r2)     // Catch:{ NoSuchFieldException -> 0x0053 }
            long r2 = r1.objectFieldOffset(r2)     // Catch:{ NoSuchFieldException -> 0x0053 }
            BsUTWEAMAI = r2     // Catch:{ NoSuchFieldException -> 0x0053 }
            java.lang.String r2 = "Wja3o2vx62"
            java.lang.reflect.Field r0 = r0.getDeclaredField(r2)     // Catch:{ NoSuchFieldException -> 0x0053 }
            long r2 = r1.objectFieldOffset(r0)     // Catch:{ NoSuchFieldException -> 0x0053 }
            R7N8DF4OVS = r2     // Catch:{ NoSuchFieldException -> 0x0053 }
            HISPj7KHQ7 = r1     // Catch:{ NoSuchFieldException -> 0x0053 }
            return
        L_0x0053:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            r1.<init>(r0)
            throw r1
        L_0x005a:
            r0 = move-exception
            java.lang.RuntimeException r1 = new java.lang.RuntimeException
            java.lang.String r2 = "Could not initialize intrinsics"
            java.lang.Throwable r0 = r0.getCause()
            r1.<init>(r2, r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0Ooooo0.C5519OooO00o.<clinit>():void");
    }

    public final C5520OooO0O0 BsUTWEAMAI(Wja3o2vx62 wja3o2vx62) {
        C5520OooO0O0 SJowARcXwM;
        C5520OooO0O0 oooO0O0 = C5520OooO0O0.eyd3OXAZgV;
        do {
            SJowARcXwM = wja3o2vx62.waiters;
            if (oooO0O0 == SJowARcXwM || eyd3OXAZgV(wja3o2vx62, SJowARcXwM, oooO0O0)) {
                return SJowARcXwM;
            }
            SJowARcXwM = wja3o2vx62.waiters;
            return SJowARcXwM;
        } while (eyd3OXAZgV(wja3o2vx62, SJowARcXwM, oooO0O0));
        return SJowARcXwM;
    }

    public final C5549eyd3OXAZgV DxDJysLV5r(Wja3o2vx62 wja3o2vx62) {
        C5549eyd3OXAZgV R7N8DF4OVS2;
        C5549eyd3OXAZgV eyd3oxazgv = C5549eyd3OXAZgV.DxDJysLV5r;
        do {
            R7N8DF4OVS2 = wja3o2vx62.listeners;
            if (eyd3oxazgv == R7N8DF4OVS2 || HISPj7KHQ7(wja3o2vx62, R7N8DF4OVS2, eyd3oxazgv)) {
                return R7N8DF4OVS2;
            }
            R7N8DF4OVS2 = wja3o2vx62.listeners;
            return R7N8DF4OVS2;
        } while (HISPj7KHQ7(wja3o2vx62, R7N8DF4OVS2, eyd3oxazgv));
        return R7N8DF4OVS2;
    }

    public final boolean HISPj7KHQ7(Wja3o2vx62 wja3o2vx62, C5549eyd3OXAZgV eyd3oxazgv, C5549eyd3OXAZgV eyd3oxazgv2) {
        return C5006HISPj7KHQ7.HISPj7KHQ7(HISPj7KHQ7, wja3o2vx62, Wja3o2vx62, eyd3oxazgv, eyd3oxazgv2);
    }

    public final void R7N8DF4OVS(C5520OooO0O0 oooO0O0, C5520OooO0O0 oooO0O02) {
        HISPj7KHQ7.putObject(oooO0O0, R7N8DF4OVS, oooO0O02);
    }

    public final boolean Wja3o2vx62(Wja3o2vx62 wja3o2vx62, Object obj, Object obj2) {
        return C5006HISPj7KHQ7.HISPj7KHQ7(HISPj7KHQ7, wja3o2vx62, DxDJysLV5r, obj, obj2);
    }

    public final void cWbN6pumKk(C5520OooO0O0 oooO0O0, Thread thread) {
        HISPj7KHQ7.putObject(oooO0O0, BsUTWEAMAI, thread);
    }

    public final boolean eyd3OXAZgV(Wja3o2vx62 wja3o2vx62, C5520OooO0O0 oooO0O0, C5520OooO0O0 oooO0O02) {
        return C5006HISPj7KHQ7.HISPj7KHQ7(HISPj7KHQ7, wja3o2vx62, eyd3OXAZgV, oooO0O0, oooO0O02);
    }
}
