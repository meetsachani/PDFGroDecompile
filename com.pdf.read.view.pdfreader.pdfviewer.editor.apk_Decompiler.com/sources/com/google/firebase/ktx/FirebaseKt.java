package com.google.firebase.ktx;

import android.content.Context;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import com.google.firebase.components.Component;
import java.lang.annotation.Annotation;
import kotlinx.coroutines.eyd3OXAZgV;
import oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class FirebaseKt {
    @NotNull
    public static final FirebaseApp app(@NotNull Firebase firebase, @NotNull String str) {
        C8255OooO0o0.OooOOO0(firebase, "<this>");
        C8255OooO0o0.OooOOO0(str, "name");
        FirebaseApp instance = FirebaseApp.getInstance(str);
        C8255OooO0o0.OooOO0o(instance, "getInstance(name)");
        return instance;
    }

    private static final <T extends Annotation> Component<eyd3OXAZgV> coroutineDispatcher() {
        C8255OooO0o0.OoooOoo();
        throw null;
    }

    @NotNull
    public static final FirebaseApp getApp(@NotNull Firebase firebase) {
        C8255OooO0o0.OooOOO0(firebase, "<this>");
        FirebaseApp instance = FirebaseApp.getInstance();
        C8255OooO0o0.OooOO0o(instance, "getInstance()");
        return instance;
    }

    @NotNull
    public static final FirebaseOptions getOptions(@NotNull Firebase firebase) {
        C8255OooO0o0.OooOOO0(firebase, "<this>");
        FirebaseOptions options = getApp(Firebase.INSTANCE).getOptions();
        C8255OooO0o0.OooOO0o(options, "Firebase.app.options");
        return options;
    }

    @C8197BsUTWEAMAI
    @Nullable
    public static final FirebaseApp initialize(@NotNull Firebase firebase, @NotNull Context context) {
        C8255OooO0o0.OooOOO0(firebase, "<this>");
        C8255OooO0o0.OooOOO0(context, "context");
        return FirebaseApp.initializeApp(context);
    }

    @C8197BsUTWEAMAI
    @NotNull
    public static final FirebaseApp initialize(@NotNull Firebase firebase, @NotNull Context context, @NotNull FirebaseOptions firebaseOptions) {
        C8255OooO0o0.OooOOO0(firebase, "<this>");
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(firebaseOptions, SDKConstants.PARAM_GAME_REQUESTS_OPTIONS);
        FirebaseApp initializeApp = FirebaseApp.initializeApp(context, firebaseOptions);
        C8255OooO0o0.OooOO0o(initializeApp, "initializeApp(context, options)");
        return initializeApp;
    }

    @C8197BsUTWEAMAI
    @NotNull
    public static final FirebaseApp initialize(@NotNull Firebase firebase, @NotNull Context context, @NotNull FirebaseOptions firebaseOptions, @NotNull String str) {
        C8255OooO0o0.OooOOO0(firebase, "<this>");
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(firebaseOptions, SDKConstants.PARAM_GAME_REQUESTS_OPTIONS);
        C8255OooO0o0.OooOOO0(str, "name");
        FirebaseApp initializeApp = FirebaseApp.initializeApp(context, firebaseOptions, str);
        C8255OooO0o0.OooOO0o(initializeApp, "initializeApp(context, options, name)");
        return initializeApp;
    }
}
