package com.moloco.sdk.service_locator;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.moloco.sdk.internal.services.C6898OooO0Oo;
import com.moloco.sdk.internal.services.HISPj7KHQ7;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import org.jetbrains.annotations.NotNull;

public final class a$b$b extends Lambda implements Function0<C6898OooO0Oo> {
    public static final a$b$b a = new a$b$b();

    public a$b$b() {
        super(0);
    }

    @NotNull
    /* renamed from: a */
    public final C6898OooO0Oo invoke() {
        Lifecycle lifecycle = ProcessLifecycleOwner.Companion.get().getLifecycle();
        C8218SJowARcXwM sJowARcXwM = Wja3o2vx62.HISPj7KHQ7;
        return new C6898OooO0Oo(lifecycle, (HISPj7KHQ7) Wja3o2vx62.Wja3o2vx62.getValue());
    }
}
