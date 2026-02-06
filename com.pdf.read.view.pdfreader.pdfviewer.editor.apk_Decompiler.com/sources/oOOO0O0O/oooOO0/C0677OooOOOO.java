package oOOO0O0O.OoooO0;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;

/* renamed from: oOOO0O0O.OoooO0.OooOOOO  reason: case insensitive filesystem */
public final class C0677OooOOOO {
    private static final boolean DEBUG = false;
    /* access modifiers changed from: private */
    public static final PorterDuff.Mode DEFAULT_MODE = PorterDuff.Mode.SRC_IN;
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static C0677OooOOOO INSTANCE = null;
    private static final String TAG = "AppCompatDrawableManag";
    private o0O0O00 mResourceManager;

    public static synchronized PorterDuffColorFilter BsUTWEAMAI(int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter cWbN6pumKk;
        synchronized (C0677OooOOOO.class) {
            cWbN6pumKk = o0O0O00.cWbN6pumKk(i, mode);
        }
        return cWbN6pumKk;
    }

    /* JADX WARNING: type inference failed for: r1v2, types: [java.lang.Object, oOOO0O0O.OoooO0.OooOOOO] */
    public static synchronized void SJowARcXwM() {
        synchronized (C0677OooOOOO.class) {
            if (INSTANCE == null) {
                ? obj = new Object();
                INSTANCE = obj;
                obj.mResourceManager = o0O0O00.eyd3OXAZgV();
                INSTANCE.mResourceManager.OooO0O0(new C0675OooOOO());
            }
        }
    }

    public static synchronized C0677OooOOOO Wja3o2vx62() {
        C0677OooOOOO oooOOOO;
        synchronized (C0677OooOOOO.class) {
            try {
                if (INSTANCE == null) {
                    SJowARcXwM();
                }
                oooOOOO = INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
        return oooOOOO;
    }

    public final synchronized Drawable DxDJysLV5r(int i, Context context) {
        return this.mResourceManager.R7N8DF4OVS(context, i, true);
    }

    public final synchronized ColorStateList R7N8DF4OVS(int i, Context context) {
        return this.mResourceManager.SJowARcXwM(i, context);
    }

    public final synchronized void cWbN6pumKk(Context context) {
        this.mResourceManager.OooO00o(context);
    }

    public final synchronized Drawable eyd3OXAZgV(Context context, int i) {
        return this.mResourceManager.BsUTWEAMAI(context, i);
    }
}
