package com.ironsource;

import android.content.Context;
import android.content.SharedPreferences;
import com.ironsource.vc;
import java.util.Map;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ba implements ea {
    private final SharedPreferences a;

    /* renamed from: b  reason: collision with root package name */
    private final SharedPreferences.Editor f4645b;

    public ba(@NotNull Context context, @NotNull String str) {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(str, vc.c.f5292b);
        SharedPreferences sharedPreferences = context.getSharedPreferences(str, 0);
        this.a = sharedPreferences;
        this.f4645b = sharedPreferences.edit();
    }

    public void a(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "key");
        this.f4645b.remove(str).apply();
    }

    @NotNull
    public Map<String, ?> allData() {
        Map<String, ?> all = this.a.getAll();
        C8255OooO0o0.OooOO0o(all, "sharedPreferences.all");
        return all;
    }

    @Nullable
    public String getString(@NotNull String str, @Nullable String str2) {
        C8255OooO0o0.OooOOO0(str, "key");
        try {
            return this.a.getString(str, str2);
        } catch (Exception unused) {
            return null;
        }
    }

    public void a(@NotNull String str, @NotNull String str2) {
        C8255OooO0o0.OooOOO0(str, "key");
        C8255OooO0o0.OooOOO0(str2, "value");
        this.f4645b.putString(str, str2).apply();
    }
}
