package oOOO0O0O.oO0OO00O;

import android.content.Context;
import android.content.Intent;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.lang.ref.WeakReference;
import oOOO0O0O.oO00oOo0.R7N8DF4OVS;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class HISPj7KHQ7 {
    private HISPj7KHQ7() {
    }

    public static /* synthetic */ void getInstance$vungle_ads_release$annotations() {
    }

    public final void addLifecycleListener(@NotNull Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        getInstance$vungle_ads_release().addListener(wja3o2vx62);
    }

    public final void deInit$vungle_ads_release(@NotNull Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        getInstance$vungle_ads_release().deInit(context);
    }

    @NotNull
    public final DxDJysLV5r getInstance$vungle_ads_release() {
        return DxDJysLV5r.instance;
    }

    public final void init(@NotNull Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        getInstance$vungle_ads_release().init(context);
    }

    public final boolean isForeground() {
        return getInstance$vungle_ads_release().isAppInForeground();
    }

    public final void removeLifecycleListener(@NotNull Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        getInstance$vungle_ads_release().removeListener(wja3o2vx62);
    }

    public final boolean startWhenForeground(@NotNull Context context, @Nullable Intent intent, @Nullable Intent intent2, @Nullable R7N8DF4OVS r7n8df4ovs) {
        C8255OooO0o0.OooOOO0(context, "context");
        if (isForeground()) {
            return getInstance$vungle_ads_release().startActivitySafely(context, intent, intent2, r7n8df4ovs);
        }
        getInstance$vungle_ads_release().targetActivityInfo = new eyd3OXAZgV(new WeakReference(context), intent, intent2, r7n8df4ovs);
        return false;
    }

    public /* synthetic */ HISPj7KHQ7(C8263OyIbF7L6XB oyIbF7L6XB) {
        this();
    }
}
