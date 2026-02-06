package com.inmobi.media;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: com.inmobi.media.i1  reason: case insensitive filesystem */
public final class C5851i1 {
    public static final C5851i1 a = new C5851i1();

    /* renamed from: b  reason: collision with root package name */
    public static LinkedHashSet f4510b;
    public static boolean c;

    public static final boolean a(C5851i1 i1Var, Context context) {
        i1Var.getClass();
        try {
            Object systemService = context.getSystemService("activity");
            C8255OooO0o0.OooOO0O(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) systemService).getRunningAppProcesses();
            if (runningAppProcesses != null) {
                if (!runningAppProcesses.isEmpty()) {
                    String packageName = context.getPackageName();
                    Iterator<ActivityManager.RunningAppProcessInfo> it2 = runningAppProcesses.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        ActivityManager.RunningAppProcessInfo next = it2.next();
                        if (packageName.equals(next.processName)) {
                            if (next.importance == 100) {
                                return true;
                            }
                        }
                    }
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public static final /* synthetic */ String b() {
        return "i1";
    }

    public final void c() {
        c = true;
    }

    public final void d() {
        c = false;
    }

    public static final void a(C5851i1 i1Var, boolean z) {
        LinkedHashSet<C5821g1> linkedHashSet;
        i1Var.getClass();
        if (Kb.d() != null && (linkedHashSet = f4510b) != null) {
            for (C5821g1 g1Var : linkedHashSet) {
                try {
                    ((Sc) g1Var).a(z);
                } catch (Exception unused) {
                }
            }
        }
    }

    public final void a(@NotNull Context context, @NotNull C5821g1 g1Var) {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(g1Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        if (f4510b == null) {
            f4510b = new LinkedHashSet();
            Context applicationContext = context.getApplicationContext();
            Application application = applicationContext instanceof Application ? (Application) applicationContext : null;
            if (application != null) {
                try {
                    application.registerActivityLifecycleCallbacks(new C5836h1(context));
                } catch (Throwable unused) {
                }
            }
        }
        LinkedHashSet linkedHashSet = f4510b;
        if (linkedHashSet != null) {
            linkedHashSet.add(g1Var);
        }
    }
}
