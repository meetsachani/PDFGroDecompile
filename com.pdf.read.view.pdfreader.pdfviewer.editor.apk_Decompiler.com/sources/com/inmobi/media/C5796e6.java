package com.inmobi.media;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.concurrent.ConcurrentHashMap;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: com.inmobi.media.e6  reason: case insensitive filesystem */
public final class C5796e6 {

    /* renamed from: b  reason: collision with root package name */
    public static final ConcurrentHashMap f4488b = new ConcurrentHashMap();
    public final SharedPreferences a;

    public C5796e6(Context context, String str) {
        this.a = context.getSharedPreferences(str, 0);
    }

    @NotNull
    public static final C5796e6 a(@NotNull Context context, @NotNull String str) {
        return C5781d6.a(context, str);
    }

    public final void b() {
        SharedPreferences.Editor edit = this.a.edit();
        edit.clear();
        edit.apply();
    }

    public final boolean a(String str) {
        C8255OooO0o0.OooOOO0(str, "key");
        if (!this.a.contains(str)) {
            return false;
        }
        SharedPreferences.Editor edit = this.a.edit();
        edit.remove(str);
        edit.apply();
        return true;
    }

    public static void a(C5796e6 e6Var, String str, String str2, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        e6Var.getClass();
        C8255OooO0o0.OooOOO0(str, "key");
        SharedPreferences.Editor edit = e6Var.a.edit();
        edit.putString(str, str2);
        if (z) {
            edit.commit();
        } else {
            edit.apply();
        }
    }

    public static /* synthetic */ void a(C5796e6 e6Var, String str, int i, boolean z, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z = false;
        }
        e6Var.a(str, i, z);
    }

    public final void a(String str, int i, boolean z) {
        C8255OooO0o0.OooOOO0(str, "key");
        SharedPreferences.Editor edit = this.a.edit();
        edit.putInt(str, i);
        if (z) {
            edit.commit();
        } else {
            edit.apply();
        }
    }

    public static /* synthetic */ void a(C5796e6 e6Var, String str, long j, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        e6Var.a(str, j, z);
    }

    public final void a(String str, long j, boolean z) {
        C8255OooO0o0.OooOOO0(str, "key");
        SharedPreferences.Editor edit = this.a.edit();
        edit.putLong(str, j);
        if (z) {
            edit.commit();
        } else {
            edit.apply();
        }
    }

    public static void a(C5796e6 e6Var, String str, boolean z, boolean z2, int i, Object obj) {
        if ((i & 4) != 0) {
            z2 = false;
        }
        e6Var.getClass();
        C8255OooO0o0.OooOOO0(str, "key");
        SharedPreferences.Editor edit = e6Var.a.edit();
        edit.putBoolean(str, z);
        if (z2) {
            edit.commit();
        } else {
            edit.apply();
        }
    }
}
