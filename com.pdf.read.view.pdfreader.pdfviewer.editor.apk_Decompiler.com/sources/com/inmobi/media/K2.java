package com.inmobi.media;

import com.inmobi.commons.core.configs.Config;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.HISPj7KHQ7;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o0oo0OOO.C6520OooO00o;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class K2 {
    public static final LinkedHashMap a = new LinkedHashMap();

    /* renamed from: b  reason: collision with root package name */
    public static final C8218SJowARcXwM f4371b = HISPj7KHQ7.Wja3o2vx62(H2.a);
    public static final AtomicBoolean c = new AtomicBoolean(false);
    public static final AtomicBoolean d = new AtomicBoolean(true);
    public static final ConcurrentHashMap e = new ConcurrentHashMap();
    public static final C8218SJowARcXwM f = HISPj7KHQ7.Wja3o2vx62(G2.a);

    static {
        Kb.f().a(new int[]{2, 1}, (Function1) D2.a);
        Kb.a((Runnable) new C6520OooO00o(0));
    }

    @NotNull
    public static final Config a(@NotNull String str, @Nullable String str2, @Nullable J2 j2) {
        return I2.a(str, str2, j2);
    }

    public static final /* synthetic */ String b() {
        return "ConfigBootstrapHandler";
    }

    public static final /* synthetic */ String f() {
        return "K2";
    }

    public static final void g() {
        I2.a();
    }

    public static final void h() {
        if (c.getAndSet(false)) {
            C8255OooO0o0.OooOO0o(f(), "access$getTAG$cp(...)");
            ((E2) f4371b.getValue()).sendEmptyMessage(5);
        }
    }

    public static final void a() {
        I2.a();
    }
}
