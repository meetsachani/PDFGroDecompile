package com.inmobi.media;

import android.content.Context;
import android.text.TextUtils;
import java.util.concurrent.ConcurrentHashMap;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class Lb {
    public static final Lb a = new Lb();

    /* renamed from: b  reason: collision with root package name */
    public static String f4379b = null;
    public static String c = "dir";

    public static final void a(@Nullable String str) {
        if (!TextUtils.isEmpty(str)) {
            c = str;
        }
    }

    public static /* synthetic */ void b() {
    }

    @NotNull
    public static final String c() {
        return "10.8.3";
    }

    @Nullable
    public static final String d() {
        return c;
    }

    public static /* synthetic */ void e() {
    }

    @Nullable
    public static final String f() {
        return f4379b;
    }

    public static /* synthetic */ void g() {
    }

    public static final void b(@Nullable String str) {
        if (!TextUtils.isEmpty(str)) {
            f4379b = str;
        }
    }

    @NotNull
    public static final String a() {
        if (!TextUtils.isEmpty("")) {
            return "pr-SAND-10.8.3-20250505-";
        }
        return "pr-SAND-10.8.3-20250505";
    }

    public final boolean b(@NotNull Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        ConcurrentHashMap concurrentHashMap = C5796e6.f4488b;
        return C5781d6.a(context, "sdk_version_store").a.getBoolean("db_deletion_failed", false);
    }

    @Nullable
    public final String a(@NotNull Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        ConcurrentHashMap concurrentHashMap = C5796e6.f4488b;
        return C5781d6.a(context, "sdk_version_store").a.getString("sdk_version", (String) null);
    }

    public final void a(@NotNull Context context, @Nullable String str) {
        C8255OooO0o0.OooOOO0(context, "context");
        ConcurrentHashMap concurrentHashMap = C5796e6.f4488b;
        C5796e6.a(C5781d6.a(context, "sdk_version_store"), "sdk_version", str, false, 4, (Object) null);
    }

    public final void a(@NotNull Context context, boolean z) {
        C8255OooO0o0.OooOOO0(context, "context");
        ConcurrentHashMap concurrentHashMap = C5796e6.f4488b;
        C5796e6.a(C5781d6.a(context, "sdk_version_store"), "db_deletion_failed", z, false, 4, (Object) null);
    }
}
