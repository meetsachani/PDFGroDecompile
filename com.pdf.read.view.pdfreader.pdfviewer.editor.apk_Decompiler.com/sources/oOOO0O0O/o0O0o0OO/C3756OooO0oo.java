package oOOO0O0O.o0O0O0Oo;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.fragment.app.FragmentActivity;
import com.bumptech.glide.HISPj7KHQ7;
import oOOO0O0O.OoooOo0.C0787OooOOo;
import oOOO0O0O.OoooOo0.C0798eyd3OXAZgV;
import oOOO0O0O.o0O000oo.C3601OooO0o0;
import oOOO0O0O.o0O00Ooo.C3711cWbN6pumKk;
import oOOO0O0O.o0O00o0o.C3731OooOOOo;
import oOOO0O0O.o0O0OO0O.OooO0o;

/* renamed from: oOOO0O0O.o0O0O0Oo.OooO0oo  reason: case insensitive filesystem */
public final class C3756OooO0oo implements Handler.Callback {
    private static final C3755OooO0oO DEFAULT_FACTORY = new C3711cWbN6pumKk(18);
    private volatile C3601OooO0o0 applicationManager;
    private final C3755OooO0oO factory;
    private final SJowARcXwM frameWaiter;
    private final C3754OooO0o0 lifecycleRequestManagerRetriever;
    private final C0798eyd3OXAZgV tempViewToSupportFragment = new C0787OooOOo();

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.OoooOo0.OooOOo, oOOO0O0O.OoooOo0.eyd3OXAZgV] */
    public C3756OooO0oo(C3755OooO0oO oooO0oO) {
        oooO0oO = oooO0oO == null ? DEFAULT_FACTORY : oooO0oO;
        this.factory = oooO0oO;
        this.lifecycleRequestManagerRetriever = new C3754OooO0o0(oooO0oO);
        this.frameWaiter = (!C3731OooOOOo.Wja3o2vx62 || !C3731OooOOOo.HISPj7KHQ7) ? new C3711cWbN6pumKk(16) : new cWbN6pumKk();
    }

    public static Activity HISPj7KHQ7(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return HISPj7KHQ7(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    public final C3601OooO0o0 Wja3o2vx62(Context context) {
        if (context != null) {
            int i = OooO0o.HISPj7KHQ7;
            if (Looper.myLooper() == Looper.getMainLooper() && !(context instanceof Application)) {
                if (context instanceof FragmentActivity) {
                    FragmentActivity fragmentActivity = (FragmentActivity) context;
                    if (!(Looper.myLooper() == Looper.getMainLooper())) {
                        return Wja3o2vx62(fragmentActivity.getApplicationContext());
                    }
                    if (!fragmentActivity.isDestroyed()) {
                        this.frameWaiter.R7N8DF4OVS(fragmentActivity);
                        Activity HISPj7KHQ7 = HISPj7KHQ7(fragmentActivity);
                        return this.lifecycleRequestManagerRetriever.HISPj7KHQ7(fragmentActivity, HISPj7KHQ7.HISPj7KHQ7(fragmentActivity.getApplicationContext()), fragmentActivity.getLifecycle(), fragmentActivity.getSupportFragmentManager(), HISPj7KHQ7 == null || !HISPj7KHQ7.isFinishing());
                    }
                    throw new IllegalArgumentException("You cannot start a load for a destroyed activity");
                } else if (context instanceof ContextWrapper) {
                    ContextWrapper contextWrapper = (ContextWrapper) context;
                    if (contextWrapper.getBaseContext().getApplicationContext() != null) {
                        return Wja3o2vx62(contextWrapper.getBaseContext());
                    }
                }
            }
            if (this.applicationManager == null) {
                synchronized (this) {
                    try {
                        if (this.applicationManager == null) {
                            HISPj7KHQ7 HISPj7KHQ72 = HISPj7KHQ7.HISPj7KHQ7(context.getApplicationContext());
                            C3755OooO0oO oooO0oO = this.factory;
                            C3711cWbN6pumKk cwbn6pumkk = new C3711cWbN6pumKk(15);
                            C3711cWbN6pumKk cwbn6pumkk2 = new C3711cWbN6pumKk(17);
                            Context applicationContext = context.getApplicationContext();
                            ((C3711cWbN6pumKk) oooO0oO).getClass();
                            this.applicationManager = new C3601OooO0o0(HISPj7KHQ72, cwbn6pumkk, cwbn6pumkk2, applicationContext);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return this.applicationManager;
        }
        throw new IllegalArgumentException("You cannot start a load on a null Context");
    }

    public final boolean handleMessage(Message message) {
        return false;
    }
}
