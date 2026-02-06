package com.ironsource;

import android.adservices.measurement.MeasurementManager;
import android.content.Context;
import android.os.Build;
import android.os.ext.SdkExtensions;
import oOOO0O0O.o.Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class i1 {
    @NotNull
    public static final i1 a = new i1();

    private i1() {
    }

    public static final int a() {
        if (Build.VERSION.SDK_INT < 30) {
            return 0;
        }
        try {
            return SdkExtensions.getExtensionVersion(1000000);
        } catch (Exception e) {
            q9.d().a((Throwable) e);
            return 0;
        }
    }

    public static /* synthetic */ void b() {
    }

    @Nullable
    public static final MeasurementManager a(@NotNull Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        if (Build.VERSION.SDK_INT < 30 || a() < 4) {
            return null;
        }
        try {
            return Wja3o2vx62.OooO0o(context.getSystemService(Wja3o2vx62.OooO0oo()));
        } catch (Exception unused) {
            return null;
        }
    }
}
