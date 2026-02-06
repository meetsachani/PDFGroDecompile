package com.google.firebase.inappmessaging.ktx;

import com.google.firebase.inappmessaging.FirebaseInAppMessaging;
import com.google.firebase.ktx.Firebase;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class InAppMessagingKt {
    @NotNull
    public static final FirebaseInAppMessaging getInAppMessaging(@NotNull Firebase firebase) {
        C8255OooO0o0.OooOOO0(firebase, "<this>");
        FirebaseInAppMessaging instance = FirebaseInAppMessaging.getInstance();
        C8255OooO0o0.OooOO0o(instance, "getInstance()");
        return instance;
    }
}
