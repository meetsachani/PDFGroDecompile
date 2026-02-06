package com.google.firebase.crashlytics.ktx;

import com.google.firebase.crashlytics.FirebaseCrashlytics;
import oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

@C8197BsUTWEAMAI
public final class KeyValueBuilder {
    @NotNull
    private final FirebaseCrashlytics crashlytics;

    public KeyValueBuilder(@NotNull FirebaseCrashlytics firebaseCrashlytics) {
        C8255OooO0o0.OooOOO0(firebaseCrashlytics, "crashlytics");
        this.crashlytics = firebaseCrashlytics;
    }

    @C8197BsUTWEAMAI
    public final void key(@NotNull String str, boolean z) {
        C8255OooO0o0.OooOOO0(str, "key");
        this.crashlytics.setCustomKey(str, z);
    }

    @C8197BsUTWEAMAI
    public final void key(@NotNull String str, double d) {
        C8255OooO0o0.OooOOO0(str, "key");
        this.crashlytics.setCustomKey(str, d);
    }

    @C8197BsUTWEAMAI
    public final void key(@NotNull String str, float f) {
        C8255OooO0o0.OooOOO0(str, "key");
        this.crashlytics.setCustomKey(str, f);
    }

    @C8197BsUTWEAMAI
    public final void key(@NotNull String str, int i) {
        C8255OooO0o0.OooOOO0(str, "key");
        this.crashlytics.setCustomKey(str, i);
    }

    @C8197BsUTWEAMAI
    public final void key(@NotNull String str, long j) {
        C8255OooO0o0.OooOOO0(str, "key");
        this.crashlytics.setCustomKey(str, j);
    }

    @C8197BsUTWEAMAI
    public final void key(@NotNull String str, @NotNull String str2) {
        C8255OooO0o0.OooOOO0(str, "key");
        C8255OooO0o0.OooOOO0(str2, "value");
        this.crashlytics.setCustomKey(str, str2);
    }
}
