package com.vungle.ads.internal.task;

import android.content.Context;
import android.os.Bundle;
import com.vungle.ads.ServiceLocator$Companion;
import kotlin.HISPj7KHQ7;
import kotlin.LazyThreadSafetyMode;
import oOOO0O0O.oO0OO00O.OooOO0O;
import oOOO0O0O.oO0OOOo0.C7846OoooO0O;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oOo00oO0.C9894OooO0O0;
import oOOO0O0O.oOo00oO0.C9903SJowARcXwM;
import oOOO0O0O.oOo00oO0.C9904Wja3o2vx62;
import org.jetbrains.annotations.NotNull;

public final class ResendTpatJob implements C9904Wja3o2vx62 {
    @NotNull
    public static final C9894OooO0O0 Companion = new C9894OooO0O0((C8263OyIbF7L6XB) null);
    @NotNull
    public static final String TAG = "ResendTpatJob";
    @NotNull
    private final Context context;
    @NotNull
    private final OooOO0O pathProvider;

    public ResendTpatJob(@NotNull Context context2, @NotNull OooOO0O oooOO0O) {
        C8255OooO0o0.OooOOO0(context2, "context");
        C8255OooO0o0.OooOOO0(oooOO0O, "pathProvider");
        this.context = context2;
        this.pathProvider = oooOO0O;
    }

    /* renamed from: onRunJob$lambda-0  reason: not valid java name */
    private static final oOOO0O0O.oO0OoooO.OooOO0O m4383onRunJob$lambda0(C8218SJowARcXwM sJowARcXwM) {
        return (oOOO0O0O.oO0OoooO.OooOO0O) sJowARcXwM.getValue();
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @NotNull
    public final OooOO0O getPathProvider() {
        return this.pathProvider;
    }

    public int onRunJob(@NotNull Bundle bundle, @NotNull C9903SJowARcXwM sJowARcXwM) {
        C8255OooO0o0.OooOOO0(bundle, "bundle");
        C8255OooO0o0.OooOOO0(sJowARcXwM, "jobRunner");
        ServiceLocator$Companion serviceLocator$Companion = C7846OoooO0O.Companion;
        m4383onRunJob$lambda0(HISPj7KHQ7.HISPj7KHQ7(LazyThreadSafetyMode.SYNCHRONIZED, new ResendTpatJob$onRunJob$$inlined$inject$1(this.context))).resendStoredTpats$vungle_ads_release();
        return 0;
    }
}
