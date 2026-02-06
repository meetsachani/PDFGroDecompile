package oOOO0O0O.oO0OO00O;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import oOOO0O0O.oO00oOo0.R7N8DF4OVS;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class DxDJysLV5r implements Application.ActivityLifecycleCallbacks {
    @NotNull
    public static final HISPj7KHQ7 Companion = new HISPj7KHQ7((C8263OyIbF7L6XB) null);
    @NotNull
    private static final String TAG = "ActivityManager";
    /* access modifiers changed from: private */
    @NotNull
    public static final DxDJysLV5r instance = new DxDJysLV5r();
    @NotNull
    private final CopyOnWriteArraySet<Wja3o2vx62> callbacks = new CopyOnWriteArraySet<>();
    private volatile int foregroundActivityCount;
    private volatile boolean isAppInForeground;
    @NotNull
    private final AtomicBoolean isInitialized = new AtomicBoolean(false);
    /* access modifiers changed from: private */
    @Nullable
    public volatile eyd3OXAZgV targetActivityInfo;

    private DxDJysLV5r() {
    }

    /* access modifiers changed from: private */
    public final void addListener(Wja3o2vx62 wja3o2vx62) {
        this.callbacks.add(wja3o2vx62);
    }

    /* access modifiers changed from: private */
    public final void deInit(Context context) {
        Context applicationContext = context.getApplicationContext();
        C8255OooO0o0.OooOO0O(applicationContext, "null cannot be cast to non-null type android.app.Application");
        ((Application) applicationContext).unregisterActivityLifecycleCallbacks(this);
        this.isInitialized.set(false);
        this.targetActivityInfo = null;
        this.foregroundActivityCount = 0;
        this.isAppInForeground = false;
        this.callbacks.clear();
    }

    /* access modifiers changed from: private */
    public final void init(Context context) {
        Object obj;
        if (!this.isInitialized.getAndSet(true)) {
            try {
                Context applicationContext = context.getApplicationContext();
                C8255OooO0o0.OooOO0O(applicationContext, "null cannot be cast to non-null type android.app.Application");
                ((Application) applicationContext).registerActivityLifecycleCallbacks(this);
                obj = Result.m4391constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                obj = Result.m4391constructorimpl(Wja3o2vx62.HISPj7KHQ7(th));
            }
            Throwable r4 = Result.m4394exceptionOrNullimpl(obj);
            if (r4 != null) {
                OooO.Companion.e(TAG, "Error initializing ActivityManager", r4);
                this.isInitialized.set(false);
            }
        }
    }

    /* access modifiers changed from: private */
    public final boolean isAppInForeground() {
        return !this.isInitialized.get() || this.isAppInForeground;
    }

    /* access modifiers changed from: private */
    public final boolean startActivitySafely(Context context, Intent intent, Intent intent2, R7N8DF4OVS r7n8df4ovs) {
        if (intent != null) {
            try {
                context.startActivity(intent);
                if (r7n8df4ovs != null) {
                    r7n8df4ovs.onDeeplinkClick(true);
                }
            } catch (Exception e) {
                C7754OooO0oo oooO0oo = OooO.Companion;
                oooO0oo.e(TAG, "Failed to start activity: " + e);
                if (!(intent == null || r7n8df4ovs == null)) {
                    try {
                        r7n8df4ovs.onDeeplinkClick(false);
                    } catch (Exception unused) {
                    }
                }
                if (intent != null) {
                    if (intent2 != null) {
                        context.startActivity(intent2);
                        return true;
                    }
                }
            }
        } else {
            if (intent2 != null) {
                context.startActivity(intent2);
            }
            return false;
        }
        return true;
    }

    public void onActivityCreated(@NotNull Activity activity, @Nullable Bundle bundle) {
        C8255OooO0o0.OooOOO0(activity, "activity");
    }

    public void onActivityDestroyed(@NotNull Activity activity) {
        C8255OooO0o0.OooOOO0(activity, "activity");
    }

    public void onActivityPaused(@NotNull Activity activity) {
        C8255OooO0o0.OooOOO0(activity, "activity");
    }

    public void onActivityResumed(@NotNull Activity activity) {
        C8255OooO0o0.OooOOO0(activity, "activity");
    }

    public void onActivitySaveInstanceState(@NotNull Activity activity, @NotNull Bundle bundle) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        C8255OooO0o0.OooOOO0(bundle, "outState");
    }

    public void onActivityStarted(@NotNull Activity activity) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        this.foregroundActivityCount++;
        if (!this.isAppInForeground && this.foregroundActivityCount == 1) {
            this.isAppInForeground = true;
            eyd3OXAZgV eyd3oxazgv = this.targetActivityInfo;
            if (eyd3oxazgv != null) {
                Context context = eyd3oxazgv.getContext().get();
                if (context != null) {
                    Companion.startWhenForeground(context, eyd3oxazgv.getDeepLinkOverrideIntent(), eyd3oxazgv.getDefaultIntent(), eyd3oxazgv.getAdOpenCallback());
                }
                this.targetActivityInfo = null;
            }
            for (Wja3o2vx62 onForeground : this.callbacks) {
                onForeground.onForeground();
            }
        }
    }

    public void onActivityStopped(@NotNull Activity activity) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        this.foregroundActivityCount--;
        if (this.isAppInForeground && this.foregroundActivityCount == 0) {
            this.isAppInForeground = false;
            for (Wja3o2vx62 onBackground : this.callbacks) {
                onBackground.onBackground();
            }
        }
    }

    public final void removeListener(@NotNull Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "callback");
        this.callbacks.remove(wja3o2vx62);
    }
}
