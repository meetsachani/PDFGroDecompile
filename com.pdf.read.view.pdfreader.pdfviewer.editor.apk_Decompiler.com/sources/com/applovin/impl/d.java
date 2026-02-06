package com.applovin.impl;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import com.applovin.adview.AppLovinFullscreenActivity;
import java.lang.ref.WeakReference;
import java.util.List;

public abstract class d {

    public class a extends b {
        private WeakReference a = new WeakReference((Object) null);

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Class f3293b;
        final /* synthetic */ b c;
        final /* synthetic */ c d;

        public a(Class cls, b bVar, c cVar) {
            this.f3293b = cls;
            this.c = bVar;
            this.d = cVar;
        }

        public void onActivityCreated(Activity activity, Bundle bundle) {
            if (this.f3293b.isInstance(activity) && this.a.get() == null) {
                this.a = new WeakReference(activity);
                this.c.a(activity);
            }
        }

        public void onActivityDestroyed(Activity activity) {
            if (this.f3293b.isInstance(activity) && !activity.isChangingConfigurations() && this.a.get() == activity) {
                this.d.b(this);
            }
        }
    }

    public interface b {
        void a(Activity activity);
    }

    public static void a(Context context, Class cls, c cVar, b bVar) {
        cVar.a(new a(cls, bVar, cVar));
        a(context, cls);
    }

    public static String b(AppLovinFullscreenActivity appLovinFullscreenActivity) {
        try {
            return appLovinFullscreenActivity.getPackageManager().getActivityInfo(new ComponentName(appLovinFullscreenActivity, appLovinFullscreenActivity.getClass()), 0).taskAffinity;
        } catch (Exception unused) {
            return null;
        }
    }

    public static void a(Context context, Class cls) {
        Intent intent = new Intent(context, cls);
        if (!(context instanceof Activity)) {
            intent.setFlags(268435456);
        }
        context.startActivity(intent);
    }

    public static void a(boolean z, Activity activity) {
        if (!z || !k0.b()) {
            activity.getWindow().getDecorView().setSystemUiVisibility(5894);
            return;
        }
        WindowInsetsController OooO00o = activity.getWindow().getInsetsController();
        if (OooO00o != null) {
            OooO00o.setSystemBarsBehavior(2);
            OooO00o.hide(WindowInsets.Type.systemBars());
            return;
        }
        activity.getWindow().getDecorView().setSystemUiVisibility(5894);
    }

    public static boolean a(Activity activity) {
        return activity == null || activity.isFinishing() || activity.isChangingConfigurations() || activity.isDestroyed();
    }

    public static Activity a(View view) {
        if (view == null) {
            return null;
        }
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
        }
        return null;
    }

    public static String a(AppLovinFullscreenActivity appLovinFullscreenActivity) {
        ComponentName OooOOOo;
        if (!k0.i()) {
            return null;
        }
        try {
            List<ActivityManager.AppTask> appTasks = ((ActivityManager) appLovinFullscreenActivity.getSystemService("activity")).getAppTasks();
            if (appTasks != null) {
                if (!appTasks.isEmpty()) {
                    for (ActivityManager.AppTask taskInfo : appTasks) {
                        ActivityManager.RecentTaskInfo taskInfo2 = taskInfo.getTaskInfo();
                        ComponentName Wja3o2vx62 = taskInfo2.topActivity;
                        String name = appLovinFullscreenActivity.getClass().getName();
                        if (Wja3o2vx62 != null && Wja3o2vx62.getClassName().equals(name) && (OooOOOo = taskInfo2.baseActivity) != null) {
                            return appLovinFullscreenActivity.getPackageManager().getActivityInfo(OooOOOo, 0).taskAffinity;
                        }
                    }
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }
}
