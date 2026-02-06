package com.moloco.sdk.internal;

import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import androidx.savedstate.HISPj7KHQ7;
import kotlin.Result;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import oOOO0O0O.o00Ooo00.R7N8DF4OVS;
import oOOO0O0O.o00Ooo00.SJowARcXwM;

public final class cWbN6pumKk implements DxDJysLV5r, LifecycleOwner, SJowARcXwM {
    public final oOOO0O0O.o00Ooo00.cWbN6pumKk o0000OO = new oOOO0O0O.o00Ooo00.cWbN6pumKk(this);
    public final LifecycleRegistry o0000OO0 = new LifecycleRegistry(this);

    public static final void HISPj7KHQ7(View view, cWbN6pumKk cwbn6pumkk) {
        cwbn6pumkk.getClass();
        View rootView = view.getRootView();
        if (rootView == null) {
            MolocoLogger.warn$default(MolocoLogger.INSTANCE, "ViewLifecycleOwner", "RootView is absent, skipping", (Throwable) null, false, 12, (Object) null);
            return;
        }
        if (HISPj7KHQ7.HISPj7KHQ7(rootView) == null) {
            HISPj7KHQ7.Wja3o2vx62(rootView, cwbn6pumkk);
            try {
                cwbn6pumkk.o0000OO.eyd3OXAZgV((Bundle) null);
                Result.m4391constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.m4391constructorimpl(Wja3o2vx62.HISPj7KHQ7(th));
            }
            MolocoLogger.info$default(MolocoLogger.INSTANCE, "ViewLifecycleOwner", "ViewTreeSavedStateRegistryOwner is absent, setting custom one", (Throwable) null, false, 12, (Object) null);
        }
        if (ViewTreeLifecycleOwner.get(rootView) == null) {
            ViewTreeLifecycleOwner.set(rootView, cwbn6pumkk);
            Lifecycle.Event event = Lifecycle.Event.ON_CREATE;
            LifecycleRegistry lifecycleRegistry = cwbn6pumkk.o0000OO0;
            lifecycleRegistry.handleLifecycleEvent(event);
            lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_START);
            lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_RESUME);
            MolocoLogger.info$default(MolocoLogger.INSTANCE, "ViewLifecycleOwner", "ViewTreeLifecycleOwner is absent, setting custom one", (Throwable) null, false, 12, (Object) null);
        }
    }

    public final Lifecycle getLifecycle() {
        return this.o0000OO0;
    }

    public final R7N8DF4OVS getSavedStateRegistry() {
        return this.o0000OO.HISPj7KHQ7();
    }
}
