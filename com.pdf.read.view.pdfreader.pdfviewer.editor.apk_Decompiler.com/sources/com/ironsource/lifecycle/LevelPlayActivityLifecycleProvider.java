package com.ironsource.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import com.facebook.share.internal.ShareConstants;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.logger.IronLog;
import java.lang.ref.WeakReference;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class LevelPlayActivityLifecycleProvider extends ContentProvider {
    @NotNull
    public static final a Companion = new a((C8263OyIbF7L6XB) null);
    /* access modifiers changed from: private */
    @NotNull
    public static WeakReference<Activity> a = new WeakReference<>((Object) null);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    public static final class b implements Application.ActivityLifecycleCallbacks {
        public void onActivityCreated(@NotNull Activity activity, @Nullable Bundle bundle) {
            C8255OooO0o0.OooOOO0(activity, "activity");
            a aVar = LevelPlayActivityLifecycleProvider.Companion;
            LevelPlayActivityLifecycleProvider.a = new WeakReference(activity);
            ContextProvider.getInstance().updateActivity(activity);
        }

        public void onActivityDestroyed(@NotNull Activity activity) {
            C8255OooO0o0.OooOOO0(activity, "activity");
        }

        public void onActivityPaused(@NotNull Activity activity) {
            C8255OooO0o0.OooOOO0(activity, "activity");
        }

        public void onActivityResumed(@NotNull Activity activity) {
            C8255OooO0o0.OooOOO0(activity, "activity");
            a aVar = LevelPlayActivityLifecycleProvider.Companion;
            LevelPlayActivityLifecycleProvider.a = new WeakReference(activity);
            ContextProvider.getInstance().updateActivity(activity);
        }

        public void onActivitySaveInstanceState(@NotNull Activity activity, @NotNull Bundle bundle) {
            C8255OooO0o0.OooOOO0(activity, "activity");
            C8255OooO0o0.OooOOO0(bundle, "outState");
        }

        public void onActivityStarted(@NotNull Activity activity) {
            C8255OooO0o0.OooOOO0(activity, "activity");
            a aVar = LevelPlayActivityLifecycleProvider.Companion;
            LevelPlayActivityLifecycleProvider.a = new WeakReference(activity);
            ContextProvider.getInstance().updateActivity(activity);
        }

        public void onActivityStopped(@NotNull Activity activity) {
            C8255OooO0o0.OooOOO0(activity, "activity");
        }
    }

    private final void a(Application application) {
        application.registerActivityLifecycleCallbacks(new b());
    }

    public int delete(@NotNull Uri uri, @Nullable String str, @Nullable String[] strArr) {
        C8255OooO0o0.OooOOO0(uri, ShareConstants.MEDIA_URI);
        return 0;
    }

    @Nullable
    public String getType(@NotNull Uri uri) {
        C8255OooO0o0.OooOOO0(uri, ShareConstants.MEDIA_URI);
        return null;
    }

    @Nullable
    public Uri insert(@NotNull Uri uri, @Nullable ContentValues contentValues) {
        C8255OooO0o0.OooOOO0(uri, ShareConstants.MEDIA_URI);
        return null;
    }

    public boolean onCreate() {
        if (getContext() == null) {
            IronLog.INTERNAL.verbose("context is null");
            return true;
        } else if (!(getContext() instanceof Application)) {
            IronLog.INTERNAL.verbose("context is not application");
            return true;
        } else {
            Context context = getContext();
            C8255OooO0o0.OooOO0O(context, "null cannot be cast to non-null type android.app.Application");
            a((Application) context);
            return true;
        }
    }

    @Nullable
    public Cursor query(@NotNull Uri uri, @Nullable String[] strArr, @Nullable String str, @Nullable String[] strArr2, @Nullable String str2) {
        C8255OooO0o0.OooOOO0(uri, ShareConstants.MEDIA_URI);
        return null;
    }

    public int update(@NotNull Uri uri, @Nullable ContentValues contentValues, @Nullable String str, @Nullable String[] strArr) {
        C8255OooO0o0.OooOOO0(uri, ShareConstants.MEDIA_URI);
        return 0;
    }
}
