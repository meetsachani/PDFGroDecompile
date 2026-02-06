package com.google.firebase.crashlytics;

import com.google.firebase.Firebase;
import com.ironsource.d9;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class FirebaseCrashlyticsKt {
    @NotNull
    public static final FirebaseCrashlytics getCrashlytics(@NotNull Firebase firebase) {
        C8255OooO0o0.OooOOO0(firebase, "<this>");
        FirebaseCrashlytics instance = FirebaseCrashlytics.getInstance();
        C8255OooO0o0.OooOO0o(instance, "getInstance()");
        return instance;
    }

    public static final void recordException(@NotNull FirebaseCrashlytics firebaseCrashlytics, @NotNull Throwable th, @NotNull Function1<? super KeyValueBuilder, Unit> function1) {
        C8255OooO0o0.OooOOO0(firebaseCrashlytics, "<this>");
        C8255OooO0o0.OooOOO0(th, "throwable");
        C8255OooO0o0.OooOOO0(function1, d9.a.f);
        KeyValueBuilder keyValueBuilder = new KeyValueBuilder();
        function1.invoke(keyValueBuilder);
        firebaseCrashlytics.recordException(th, keyValueBuilder.build$com_google_firebase_firebase_crashlytics());
    }

    public static final void setCustomKeys(@NotNull FirebaseCrashlytics firebaseCrashlytics, @NotNull Function1<? super KeyValueBuilder, Unit> function1) {
        C8255OooO0o0.OooOOO0(firebaseCrashlytics, "<this>");
        C8255OooO0o0.OooOOO0(function1, d9.a.f);
        KeyValueBuilder keyValueBuilder = new KeyValueBuilder();
        function1.invoke(keyValueBuilder);
        firebaseCrashlytics.setCustomKeys(keyValueBuilder.build$com_google_firebase_firebase_crashlytics());
    }
}
