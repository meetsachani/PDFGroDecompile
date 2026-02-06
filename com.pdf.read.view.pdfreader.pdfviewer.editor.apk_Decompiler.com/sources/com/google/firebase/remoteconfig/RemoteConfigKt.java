package com.google.firebase.remoteconfig;

import com.google.firebase.Firebase;
import com.google.firebase.FirebaseApp;
import com.google.firebase.remoteconfig.CustomSignals;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigSettings;
import com.ironsource.d9;
import com.mbridge.msdk.MBridgeConstans;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoo0.C8507R7N8DF4OVS;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;

public final class RemoteConfigKt {
    @NotNull
    public static final CustomSignals customSignals(@NotNull Function1<? super CustomSignals.Builder, Unit> function1) {
        C8255OooO0o0.OooOOO0(function1, "builder");
        CustomSignals.Builder builder = new CustomSignals.Builder();
        function1.invoke(builder);
        CustomSignals build = builder.build();
        C8255OooO0o0.OooOO0o(build, "Builder().apply(builder).build()");
        return build;
    }

    @NotNull
    public static final FirebaseRemoteConfigValue get(@NotNull FirebaseRemoteConfig firebaseRemoteConfig, @NotNull String str) {
        C8255OooO0o0.OooOOO0(firebaseRemoteConfig, "<this>");
        C8255OooO0o0.OooOOO0(str, "key");
        FirebaseRemoteConfigValue value = firebaseRemoteConfig.getValue(str);
        C8255OooO0o0.OooOO0o(value, "this.getValue(key)");
        return value;
    }

    @NotNull
    public static final C8507R7N8DF4OVS getConfigUpdates(@NotNull FirebaseRemoteConfig firebaseRemoteConfig) {
        C8255OooO0o0.OooOOO0(firebaseRemoteConfig, "<this>");
        return BsUTWEAMAI.BsUTWEAMAI(new RemoteConfigKt$configUpdates$1(firebaseRemoteConfig, (C9872eyd3OXAZgV<? super RemoteConfigKt$configUpdates$1>) null));
    }

    @NotNull
    public static final FirebaseRemoteConfig getRemoteConfig(@NotNull Firebase firebase) {
        C8255OooO0o0.OooOOO0(firebase, "<this>");
        FirebaseRemoteConfig instance = FirebaseRemoteConfig.getInstance();
        C8255OooO0o0.OooOO0o(instance, "getInstance()");
        return instance;
    }

    @NotNull
    public static final FirebaseRemoteConfig remoteConfig(@NotNull Firebase firebase, @NotNull FirebaseApp firebaseApp) {
        C8255OooO0o0.OooOOO0(firebase, "<this>");
        C8255OooO0o0.OooOOO0(firebaseApp, MBridgeConstans.DYNAMIC_VIEW_WX_APP);
        FirebaseRemoteConfig instance = FirebaseRemoteConfig.getInstance(firebaseApp);
        C8255OooO0o0.OooOO0o(instance, "getInstance(app)");
        return instance;
    }

    @NotNull
    public static final FirebaseRemoteConfigSettings remoteConfigSettings(@NotNull Function1<? super FirebaseRemoteConfigSettings.Builder, Unit> function1) {
        C8255OooO0o0.OooOOO0(function1, d9.a.f);
        FirebaseRemoteConfigSettings.Builder builder = new FirebaseRemoteConfigSettings.Builder();
        function1.invoke(builder);
        FirebaseRemoteConfigSettings build = builder.build();
        C8255OooO0o0.OooOO0o(build, "builder.build()");
        return build;
    }
}
