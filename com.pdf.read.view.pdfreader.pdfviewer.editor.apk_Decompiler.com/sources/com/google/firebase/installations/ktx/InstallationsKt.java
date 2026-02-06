package com.google.firebase.installations.ktx;

import com.google.firebase.FirebaseApp;
import com.google.firebase.installations.FirebaseInstallations;
import com.google.firebase.ktx.Firebase;
import com.mbridge.msdk.MBridgeConstans;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class InstallationsKt {
    @NotNull
    public static final FirebaseInstallations getInstallations(@NotNull Firebase firebase) {
        C8255OooO0o0.OooOOO0(firebase, "<this>");
        FirebaseInstallations instance = FirebaseInstallations.getInstance();
        C8255OooO0o0.OooOO0o(instance, "getInstance()");
        return instance;
    }

    @NotNull
    public static final FirebaseInstallations installations(@NotNull Firebase firebase, @NotNull FirebaseApp firebaseApp) {
        C8255OooO0o0.OooOOO0(firebase, "<this>");
        C8255OooO0o0.OooOOO0(firebaseApp, MBridgeConstans.DYNAMIC_VIEW_WX_APP);
        FirebaseInstallations instance = FirebaseInstallations.getInstance(firebaseApp);
        C8255OooO0o0.OooOO0o(instance, "getInstance(app)");
        return instance;
    }
}
