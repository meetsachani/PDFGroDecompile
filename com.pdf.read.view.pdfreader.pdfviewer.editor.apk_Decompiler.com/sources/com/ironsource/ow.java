package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import kotlin.HISPj7KHQ7;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ow implements mw {
    @NotNull
    public static final ow a = new ow();
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private static final C8218SJowARcXwM f5049b = HISPj7KHQ7.Wja3o2vx62(a.a);

    public static final class a extends Lambda implements Function0<String> {
        public static final a a = new a();

        public a() {
            super(0);
        }

        @Nullable
        /* renamed from: a */
        public final String invoke() {
            try {
                Object invoke = Class.forName(nw.a).getMethod(nw.f5031b, (Class[]) null).invoke((Object) null, (Object[]) null);
                if (invoke instanceof String) {
                    return (String) invoke;
                }
                return null;
            } catch (Throwable th) {
                q9.d().a(th);
                IronLog.INTERNAL.warning(th.getMessage());
                return null;
            }
        }
    }

    private ow() {
    }

    @Nullable
    public String a() {
        return (String) f5049b.getValue();
    }
}
