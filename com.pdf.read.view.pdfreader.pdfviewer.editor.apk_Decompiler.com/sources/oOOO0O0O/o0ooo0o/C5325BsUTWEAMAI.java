package oOOO0O0O.o0Ooo0O;

import android.content.Context;

/* renamed from: oOOO0O0O.o0Ooo0O.BsUTWEAMAI  reason: case insensitive filesystem */
public abstract class C5325BsUTWEAMAI {
    private static C5348eyd3OXAZgV zza;

    /* JADX WARNING: type inference failed for: r1v1, types: [oOOO0O0O.o0Ooo0O.DxDJysLV5r, java.lang.Object] */
    public static synchronized C5348eyd3OXAZgV HISPj7KHQ7(Context context) {
        C5348eyd3OXAZgV eyd3oxazgv;
        synchronized (C5325BsUTWEAMAI.class) {
            try {
                if (zza == null) {
                    ? obj = new Object();
                    Context applicationContext = context.getApplicationContext();
                    if (applicationContext != null) {
                        context = applicationContext;
                    }
                    obj.Wja3o2vx62(new C5329OooO00o(context));
                    zza = obj.HISPj7KHQ7();
                }
                eyd3oxazgv = zza;
            } catch (Throwable th) {
                throw th;
            }
        }
        return eyd3oxazgv;
    }
}
