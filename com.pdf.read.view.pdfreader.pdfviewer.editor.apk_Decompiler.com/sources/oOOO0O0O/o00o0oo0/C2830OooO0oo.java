package oOOO0O0O.o00o0Oo0;

import java.util.concurrent.CancellationException;

/* renamed from: oOOO0O0O.o00o0Oo0.OooO0oo  reason: case insensitive filesystem */
public abstract class C2830OooO0oo {
    private static final int MAX_PREFIXED_TAG_LENGTH = 20;
    private static final int MAX_TAG_LENGTH = 23;
    private static final String TAG_PREFIX = "WM-";
    private static final Object sLock = new Object();
    private static volatile C2830OooO0oo sLogger;

    public static C2830OooO0oo BsUTWEAMAI() {
        C2830OooO0oo oooO0oo;
        synchronized (sLock) {
            try {
                if (sLogger == null) {
                    sLogger = new C2829OooO0oO(3);
                }
                oooO0oo = sLogger;
            } catch (Throwable th) {
                throw th;
            }
        }
        return oooO0oo;
    }

    public static String OyIbF7L6XB(String str) {
        int length = str.length();
        StringBuilder sb = new StringBuilder(23);
        sb.append(TAG_PREFIX);
        int i = MAX_PREFIXED_TAG_LENGTH;
        if (length >= i) {
            sb.append(str.substring(0, i));
        } else {
            sb.append(str);
        }
        return sb.toString();
    }

    public static void SJowARcXwM(C2829OooO0oO oooO0oO) {
        synchronized (sLock) {
            sLogger = oooO0oO;
        }
    }

    public abstract void DxDJysLV5r(String str, String str2, Throwable th);

    public abstract void HISPj7KHQ7(String str, String str2);

    public abstract void OooO00o(String str);

    public abstract void OooO0O0(String str, String str2);

    public abstract void OooO0OO(String str, String str2, RuntimeException runtimeException);

    public abstract void R7N8DF4OVS(String str, String str2);

    public abstract void Wja3o2vx62(String str, String str2, Throwable th);

    public abstract void cWbN6pumKk(String str, CancellationException cancellationException);

    public abstract void eyd3OXAZgV(String str, String str2);
}
