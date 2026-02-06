package com.google.firebase.crashlytics;

import com.google.firebase.crashlytics.CustomKeysAndValues;
import kotlin.Unit;
import oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class KeyValueBuilder {
    @NotNull
    private final CustomKeysAndValues.Builder builder;
    @Nullable
    private final FirebaseCrashlytics crashlytics;

    private KeyValueBuilder(FirebaseCrashlytics firebaseCrashlytics, CustomKeysAndValues.Builder builder2) {
        this.crashlytics = firebaseCrashlytics;
        this.builder = builder2;
    }

    @NotNull
    public final CustomKeysAndValues build$com_google_firebase_firebase_crashlytics() {
        CustomKeysAndValues build = this.builder.build();
        C8255OooO0o0.OooOO0o(build, "builder.build()");
        return build;
    }

    public final void key(@NotNull String str, boolean z) {
        C8255OooO0o0.OooOOO0(str, "key");
        FirebaseCrashlytics firebaseCrashlytics = this.crashlytics;
        if (firebaseCrashlytics != null) {
            firebaseCrashlytics.setCustomKey(str, z);
            Unit unit = Unit.INSTANCE;
            return;
        }
        C8255OooO0o0.OooOO0o(this.builder.putBoolean(str, z), "builder.putBoolean(key, value)");
    }

    public final void key(@NotNull String str, double d) {
        C8255OooO0o0.OooOOO0(str, "key");
        FirebaseCrashlytics firebaseCrashlytics = this.crashlytics;
        if (firebaseCrashlytics != null) {
            firebaseCrashlytics.setCustomKey(str, d);
            Unit unit = Unit.INSTANCE;
            return;
        }
        C8255OooO0o0.OooOO0o(this.builder.putDouble(str, d), "builder.putDouble(key, value)");
    }

    public final void key(@NotNull String str, float f) {
        C8255OooO0o0.OooOOO0(str, "key");
        FirebaseCrashlytics firebaseCrashlytics = this.crashlytics;
        if (firebaseCrashlytics != null) {
            firebaseCrashlytics.setCustomKey(str, f);
            Unit unit = Unit.INSTANCE;
            return;
        }
        C8255OooO0o0.OooOO0o(this.builder.putFloat(str, f), "builder.putFloat(key, value)");
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @C8197BsUTWEAMAI
    public KeyValueBuilder(@NotNull FirebaseCrashlytics firebaseCrashlytics) {
        this(firebaseCrashlytics, new CustomKeysAndValues.Builder());
        C8255OooO0o0.OooOOO0(firebaseCrashlytics, "crashlytics");
    }

    public final void key(@NotNull String str, int i) {
        C8255OooO0o0.OooOOO0(str, "key");
        FirebaseCrashlytics firebaseCrashlytics = this.crashlytics;
        if (firebaseCrashlytics != null) {
            firebaseCrashlytics.setCustomKey(str, i);
            Unit unit = Unit.INSTANCE;
            return;
        }
        C8255OooO0o0.OooOO0o(this.builder.putInt(str, i), "builder.putInt(key, value)");
    }

    public KeyValueBuilder() {
        this((FirebaseCrashlytics) null, new CustomKeysAndValues.Builder());
    }

    public final void key(@NotNull String str, long j) {
        C8255OooO0o0.OooOOO0(str, "key");
        FirebaseCrashlytics firebaseCrashlytics = this.crashlytics;
        if (firebaseCrashlytics != null) {
            firebaseCrashlytics.setCustomKey(str, j);
            Unit unit = Unit.INSTANCE;
            return;
        }
        C8255OooO0o0.OooOO0o(this.builder.putLong(str, j), "builder.putLong(key, value)");
    }

    public final void key(@NotNull String str, @NotNull String str2) {
        C8255OooO0o0.OooOOO0(str, "key");
        C8255OooO0o0.OooOOO0(str2, "value");
        FirebaseCrashlytics firebaseCrashlytics = this.crashlytics;
        if (firebaseCrashlytics != null) {
            firebaseCrashlytics.setCustomKey(str, str2);
            Unit unit = Unit.INSTANCE;
            return;
        }
        C8255OooO0o0.OooOO0o(this.builder.putString(str, str2), "builder.putString(key, value)");
    }
}
