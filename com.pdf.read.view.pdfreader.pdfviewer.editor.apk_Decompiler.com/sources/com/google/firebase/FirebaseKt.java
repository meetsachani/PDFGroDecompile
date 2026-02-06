package com.google.firebase;

import android.content.Context;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.google.firebase.components.Component;
import java.lang.annotation.Annotation;
import kotlinx.coroutines.eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class FirebaseKt {
    public static final FirebaseApp app(Firebase firebase, String str) {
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

    public static final FirebaseApp getApp(Firebase firebase) {
        C8255OooO0o0.OooOOO0(firebase, "<this>");
        FirebaseApp instance = FirebaseApp.getInstance();
        C8255OooO0o0.OooOO0o(instance, "getInstance()");
        return instance;
    }

    public static final FirebaseOptions getOptions(Firebase firebase) {
        C8255OooO0o0.OooOOO0(firebase, "<this>");
        FirebaseOptions options = getApp(Firebase.INSTANCE).getOptions();
        C8255OooO0o0.OooOO0o(options, "Firebase.app.options");
        return options;
    }

    public static final FirebaseApp initialize(Firebase firebase, Context context) {
        C8255OooO0o0.OooOOO0(firebase, "<this>");
        C8255OooO0o0.OooOOO0(context, "context");
        return FirebaseApp.initializeApp(context);
    }

    public static final FirebaseApp initialize(Firebase firebase, Context context, FirebaseOptions firebaseOptions) {
        C8255OooO0o0.OooOOO0(firebase, "<this>");
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(firebaseOptions, SDKConstants.PARAM_GAME_REQUESTS_OPTIONS);
        FirebaseApp initializeApp = FirebaseApp.initializeApp(context, firebaseOptions);
        C8255OooO0o0.OooOO0o(initializeApp, "initializeApp(context, options)");
        return initializeApp;
    }

    public static final FirebaseApp initialize(Firebase firebase, Context context, FirebaseOptions firebaseOptions, String str) {
        C8255OooO0o0.OooOOO0(firebase, "<this>");
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(firebaseOptions, SDKConstants.PARAM_GAME_REQUESTS_OPTIONS);
        C8255OooO0o0.OooOOO0(str, "name");
        FirebaseApp initializeApp = FirebaseApp.initializeApp(context, firebaseOptions, str);
        C8255OooO0o0.OooOO0o(initializeApp, "initializeApp(context, options, name)");
        return initializeApp;
    }
}
