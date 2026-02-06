package oOOO0O0O.o00o0Oo0;

import android.content.Context;
import androidx.work.WorkerParameters;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.o00o0Oo0.OooOo00  reason: case insensitive filesystem */
public abstract class C2842OooOo00 {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static final String TAG = C2830OooO0oo.OyIbF7L6XB("WorkerFactory");

    public final C2827OooO0o HISPj7KHQ7(Context context, String str, WorkerParameters workerParameters) {
        Class<? extends U> cls;
        C2827OooO0o oooO0o = null;
        try {
            cls = Class.forName(str).asSubclass(C2827OooO0o.class);
        } catch (Throwable th) {
            C2830OooO0oo BsUTWEAMAI = C2830OooO0oo.BsUTWEAMAI();
            String str2 = TAG;
            BsUTWEAMAI.DxDJysLV5r(str2, "Invalid class: " + str, th);
            cls = null;
        }
        if (cls != null) {
            try {
                oooO0o = (C2827OooO0o) cls.getDeclaredConstructor(new Class[]{Context.class, WorkerParameters.class}).newInstance(new Object[]{context, workerParameters});
            } catch (Throwable th2) {
                C2830OooO0oo BsUTWEAMAI2 = C2830OooO0oo.BsUTWEAMAI();
                String str3 = TAG;
                BsUTWEAMAI2.DxDJysLV5r(str3, "Could not instantiate " + str, th2);
            }
        }
        if (oooO0o == null || !oooO0o.isUsed()) {
            return oooO0o;
        }
        throw new IllegalStateException(C2371HISPj7KHQ7.OooO00o("WorkerFactory (", getClass().getName(), ") returned an instance of a ListenableWorker (", str, ") which has already been invoked. createWorker() must always return a new instance of a ListenableWorker."));
    }
}
